package com.sun.jna;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Function extends Pointer {
    public static final int ALT_CONVENTION = 63;
    public static final int C_CONVENTION = 0;
    private static final int MASK_CC = 63;
    public static final int MAX_NARGS = 256;
    static final String OPTION_INVOKING_METHOD = "invoking-method";
    public static final int THROW_LAST_ERROR = 64;
    public static final int USE_VARARGS = 384;
    final int callFlags;
    final String encoding;
    private final String functionName;
    private NativeLibrary library;
    final Map<String, ?> options;
    static final Integer INTEGER_TRUE = -1;
    static final Integer INTEGER_FALSE = 0;
    private static final VarArgsChecker IS_VARARGS = VarArgsChecker.create();

    public interface PostCallRead {
        void read();
    }

    public static Function getFunction(String libraryName, String functionName) {
        return NativeLibrary.getInstance(libraryName).getFunction(functionName);
    }

    public static Function getFunction(String libraryName, String functionName, int callFlags) {
        return NativeLibrary.getInstance(libraryName).getFunction(functionName, callFlags, null);
    }

    public static Function getFunction(String libraryName, String functionName, int callFlags, String encoding) {
        return NativeLibrary.getInstance(libraryName).getFunction(functionName, callFlags, encoding);
    }

    public static Function getFunction(Pointer p) {
        return getFunction(p, 0, (String) null);
    }

    public static Function getFunction(Pointer p, int callFlags) {
        return getFunction(p, callFlags, (String) null);
    }

    public static Function getFunction(Pointer p, int callFlags, String encoding) {
        return new Function(p, callFlags, encoding);
    }

    Function(NativeLibrary library, String functionName, int callFlags, String encoding) {
        checkCallingConvention(callFlags & 63);
        if (functionName == null) {
            throw new NullPointerException("Function name must not be null");
        }
        this.library = library;
        this.functionName = functionName;
        this.callFlags = callFlags;
        this.options = library.options;
        this.encoding = encoding != null ? encoding : Native.getDefaultStringEncoding();
        try {
            this.peer = library.getSymbolAddress(functionName);
        } catch (UnsatisfiedLinkError e) {
            throw new UnsatisfiedLinkError("Error looking up function '" + functionName + "': " + e.getMessage());
        }
    }

    Function(Pointer functionAddress, int callFlags, String encoding) {
        checkCallingConvention(callFlags & 63);
        if (functionAddress == null || functionAddress.peer == 0) {
            throw new NullPointerException("Function address may not be null");
        }
        this.functionName = functionAddress.toString();
        this.callFlags = callFlags;
        this.peer = functionAddress.peer;
        this.options = Collections.EMPTY_MAP;
        this.encoding = encoding != null ? encoding : Native.getDefaultStringEncoding();
    }

    private void checkCallingConvention(int convention) throws IllegalArgumentException {
        if ((convention & 63) != convention) {
            throw new IllegalArgumentException("Unrecognized calling convention: " + convention);
        }
    }

    public String getName() {
        return this.functionName;
    }

    public int getCallingConvention() {
        return this.callFlags & 63;
    }

    public Object invoke(Class<?> returnType, Object[] inArgs) {
        return invoke(returnType, inArgs, this.options);
    }

    public Object invoke(Class<?> returnType, Object[] inArgs, Map<String, ?> options) {
        Method invokingMethod = (Method) options.get(OPTION_INVOKING_METHOD);
        Class<?>[] paramTypes = invokingMethod != null ? invokingMethod.getParameterTypes() : null;
        return invoke(invokingMethod, paramTypes, returnType, inArgs, options);
    }

    Object invoke(Method invokingMethod, Class<?>[] paramTypes, Class<?> returnType, Object[] inArgs, Map<String, ?> options) {
        Object[] args;
        Class<?> nativeReturnType;
        FromNativeConverter resultConverter;
        Class<?> componentType;
        int iFixedArgs = 0;
        Object[] args2 = new Object[0];
        if (inArgs == null) {
            args = args2;
        } else {
            if (inArgs.length > 256) {
                throw new UnsupportedOperationException("Maximum argument count is 256");
            }
            Object[] args3 = new Object[inArgs.length];
            System.arraycopy(inArgs, 0, args3, 0, args3.length);
            args = args3;
        }
        TypeMapper mapper = (TypeMapper) options.get(Library.OPTION_TYPE_MAPPER);
        boolean allowObjects = Boolean.TRUE.equals(options.get(Library.OPTION_ALLOW_OBJECTS));
        boolean isVarArgs = (args.length <= 0 || invokingMethod == null) ? false : isVarArgs(invokingMethod);
        if (args.length > 0 && invokingMethod != null) {
            iFixedArgs = fixedArgs(invokingMethod);
        }
        int fixedArgs = iFixedArgs;
        int i = 0;
        while (i < args.length) {
            if (invokingMethod != null) {
                componentType = (!isVarArgs || i < paramTypes.length + (-1)) ? paramTypes[i] : paramTypes[paramTypes.length - 1].getComponentType();
            } else {
                componentType = null;
            }
            Class<?> paramType = componentType;
            int i2 = i;
            args[i2] = convertArgument(args, i, invokingMethod, mapper, allowObjects, paramType);
            i = i2 + 1;
            fixedArgs = fixedArgs;
        }
        int fixedArgs2 = fixedArgs;
        Class<?> nativeReturnType2 = returnType;
        FromNativeConverter resultConverter2 = null;
        if (NativeMapped.class.isAssignableFrom(returnType)) {
            NativeMappedConverter tc = NativeMappedConverter.getInstance(returnType);
            resultConverter2 = tc;
            nativeReturnType2 = tc.nativeType();
        } else if (mapper != null && (resultConverter2 = mapper.getFromNativeConverter(returnType)) != null) {
            nativeReturnType2 = resultConverter2.nativeType();
        }
        Object result = invoke(args, nativeReturnType2, allowObjects, fixedArgs2);
        if (resultConverter2 != null) {
            FromNativeContext context = invokingMethod != null ? new MethodResultContext(returnType, this, inArgs, invokingMethod) : new FunctionResultContext(returnType, this, inArgs);
            result = resultConverter2.fromNative(result, context);
        }
        if (inArgs != null) {
            int i3 = 0;
            while (i3 < inArgs.length) {
                Object inArg = inArgs[i3];
                if (inArg == null) {
                    nativeReturnType = nativeReturnType2;
                    resultConverter = resultConverter2;
                } else if (inArg instanceof Structure) {
                    if (inArg instanceof Structure.ByValue) {
                        nativeReturnType = nativeReturnType2;
                        resultConverter = resultConverter2;
                    } else {
                        ((Structure) inArg).autoRead();
                        nativeReturnType = nativeReturnType2;
                        resultConverter = resultConverter2;
                    }
                } else if (args[i3] instanceof PostCallRead) {
                    ((PostCallRead) args[i3]).read();
                    if (!(args[i3] instanceof PointerArray)) {
                        nativeReturnType = nativeReturnType2;
                        resultConverter = resultConverter2;
                    } else {
                        PointerArray array = (PointerArray) args[i3];
                        nativeReturnType = nativeReturnType2;
                        if (!Structure.ByReference[].class.isAssignableFrom(inArg.getClass())) {
                            resultConverter = resultConverter2;
                        } else {
                            Class<?> componentType2 = inArg.getClass().getComponentType();
                            Structure[] ss = (Structure[]) inArg;
                            resultConverter = resultConverter2;
                            for (int si = 0; si < ss.length; si++) {
                                Pointer p = array.getPointer(Native.POINTER_SIZE * si);
                                ss[si] = Structure.updateStructureByReference(componentType2, ss[si], p);
                            }
                        }
                    }
                } else {
                    nativeReturnType = nativeReturnType2;
                    resultConverter = resultConverter2;
                    if (Structure[].class.isAssignableFrom(inArg.getClass())) {
                        Structure.autoRead((Structure[]) inArg);
                    }
                }
                i3++;
                nativeReturnType2 = nativeReturnType;
                resultConverter2 = resultConverter;
            }
        }
        return result;
    }

    Object invoke(Object[] args, Class<?> returnType, boolean allowObjects) {
        return invoke(args, returnType, allowObjects, 0);
    }

    Object invoke(Object[] args, Class<?> returnType, boolean allowObjects, int fixedArgs) {
        int callFlags = this.callFlags | ((fixedArgs & 3) << 7);
        if (returnType == null || returnType == Void.TYPE || returnType == Void.class) {
            Native.invokeVoid(this, this.peer, callFlags, args);
            return null;
        }
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            Object result = valueOf(Native.invokeInt(this, this.peer, callFlags, args) != 0);
            return result;
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            Object result2 = Byte.valueOf((byte) Native.invokeInt(this, this.peer, callFlags, args));
            return result2;
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            Object result3 = Short.valueOf((short) Native.invokeInt(this, this.peer, callFlags, args));
            return result3;
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            Object result4 = Character.valueOf((char) Native.invokeInt(this, this.peer, callFlags, args));
            return result4;
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            Object result5 = Integer.valueOf(Native.invokeInt(this, this.peer, callFlags, args));
            return result5;
        }
        if (returnType == Long.TYPE || returnType == Long.class) {
            Object result6 = Long.valueOf(Native.invokeLong(this, this.peer, callFlags, args));
            return result6;
        }
        if (returnType == Float.TYPE || returnType == Float.class) {
            Object result7 = Float.valueOf(Native.invokeFloat(this, this.peer, callFlags, args));
            return result7;
        }
        if (returnType == Double.TYPE || returnType == Double.class) {
            Object result8 = Double.valueOf(Native.invokeDouble(this, this.peer, callFlags, args));
            return result8;
        }
        if (returnType == String.class) {
            Object result9 = invokeString(callFlags, args, false);
            return result9;
        }
        if (returnType == WString.class) {
            String s = invokeString(callFlags, args, true);
            if (s == null) {
                return null;
            }
            Object result10 = new WString(s);
            return result10;
        }
        if (Pointer.class.isAssignableFrom(returnType)) {
            return invokePointer(callFlags, args);
        }
        if (Structure.class.isAssignableFrom(returnType)) {
            if (Structure.ByValue.class.isAssignableFrom(returnType)) {
                Structure s2 = Native.invokeStructure(this, this.peer, callFlags, args, Structure.newInstance(returnType));
                s2.autoRead();
                return s2;
            }
            Object result11 = invokePointer(callFlags, args);
            if (result11 != null) {
                Structure s3 = Structure.newInstance((Class<Structure>) returnType, (Pointer) result11);
                s3.conditionalAutoRead();
                return s3;
            }
            return result11;
        }
        if (Callback.class.isAssignableFrom(returnType)) {
            Object result12 = invokePointer(callFlags, args);
            if (result12 != null) {
                return CallbackReference.getCallback(returnType, (Pointer) result12);
            }
            return result12;
        }
        if (returnType == String[].class) {
            Pointer p = invokePointer(callFlags, args);
            if (p == null) {
                return null;
            }
            Object result13 = p.getStringArray(0L, this.encoding);
            return result13;
        }
        if (returnType == WString[].class) {
            Pointer p2 = invokePointer(callFlags, args);
            if (p2 == null) {
                return null;
            }
            String[] arr = p2.getWideStringArray(0L);
            WString[] warr = new WString[arr.length];
            for (int i = 0; i < arr.length; i++) {
                warr[i] = new WString(arr[i]);
            }
            return warr;
        }
        if (returnType == Pointer[].class) {
            Pointer p3 = invokePointer(callFlags, args);
            if (p3 == null) {
                return null;
            }
            Object result14 = p3.getPointerArray(0L);
            return result14;
        }
        if (allowObjects) {
            Object result15 = Native.invokeObject(this, this.peer, callFlags, args);
            if (result15 != null && !returnType.isAssignableFrom(result15.getClass())) {
                throw new ClassCastException("Return type " + returnType + " does not match result " + result15.getClass());
            }
            return result15;
        }
        throw new IllegalArgumentException("Unsupported return type " + returnType + " in function " + getName());
    }

    private Pointer invokePointer(int callFlags, Object[] args) {
        long ptr = Native.invokePointer(this, this.peer, callFlags, args);
        if (ptr == 0) {
            return null;
        }
        return new Pointer(ptr);
    }

    private Object convertArgument(Object[] args, int index, Method invokingMethod, TypeMapper mapper, boolean allowObjects, Class<?> expectedType) {
        Object arg = args[index];
        if (arg != null) {
            Class<?> type = arg.getClass();
            ToNativeConverter converter = null;
            if (NativeMapped.class.isAssignableFrom(type)) {
                converter = NativeMappedConverter.getInstance(type);
            } else if (mapper != null) {
                converter = mapper.getToNativeConverter(type);
            }
            if (converter != null) {
                ToNativeContext context = invokingMethod != null ? new MethodParameterContext(this, args, index, invokingMethod) : new FunctionParameterContext(this, args, index);
                arg = converter.toNative(arg, context);
            }
        }
        if (arg == null || isPrimitiveArray(arg.getClass())) {
            return arg;
        }
        Class<?> argClass = arg.getClass();
        if (arg instanceof Structure) {
            Structure struct = (Structure) arg;
            struct.autoWrite();
            if (struct instanceof Structure.ByValue) {
                Class<?> ptype = struct.getClass();
                if (invokingMethod != null) {
                    Class<?>[] ptypes = invokingMethod.getParameterTypes();
                    if (!IS_VARARGS.isVarArgs(invokingMethod) || index < ptypes.length - 1) {
                        ptype = ptypes[index];
                    } else {
                        Class<?> etype = ptypes[ptypes.length - 1].getComponentType();
                        if (etype != Object.class) {
                            ptype = etype;
                        }
                    }
                }
                if (Structure.ByValue.class.isAssignableFrom(ptype)) {
                    return struct;
                }
            }
            return struct.getPointer();
        }
        if (arg instanceof Callback) {
            return CallbackReference.getFunctionPointer((Callback) arg);
        }
        if (arg instanceof String) {
            return new NativeString((String) arg, false).getPointer();
        }
        if (arg instanceof WString) {
            return new NativeString(arg.toString(), true).getPointer();
        }
        if (arg instanceof Boolean) {
            return Boolean.TRUE.equals(arg) ? INTEGER_TRUE : INTEGER_FALSE;
        }
        if (String[].class == argClass) {
            return new StringArray((String[]) arg, this.encoding);
        }
        if (WString[].class == argClass) {
            return new StringArray((WString[]) arg);
        }
        if (Pointer[].class == argClass) {
            return new PointerArray((Pointer[]) arg);
        }
        if (NativeMapped[].class.isAssignableFrom(argClass)) {
            return new NativeMappedArray((NativeMapped[]) arg);
        }
        if (Structure[].class.isAssignableFrom(argClass)) {
            Structure[] ss = (Structure[]) arg;
            Class<?> type2 = argClass.getComponentType();
            boolean byRef = Structure.ByReference.class.isAssignableFrom(type2);
            if (expectedType != null && !Structure.ByReference[].class.isAssignableFrom(expectedType)) {
                if (byRef) {
                    throw new IllegalArgumentException("Function " + getName() + " declared Structure[] at parameter " + index + " but array of " + type2 + " was passed");
                }
                for (int i = 0; i < ss.length; i++) {
                    if (ss[i] instanceof Structure.ByReference) {
                        throw new IllegalArgumentException("Function " + getName() + " declared Structure[] at parameter " + index + " but element " + i + " is of Structure.ByReference type");
                    }
                }
            }
            if (byRef) {
                Structure.autoWrite(ss);
                Pointer[] pointers = new Pointer[ss.length + 1];
                for (int i2 = 0; i2 < ss.length; i2++) {
                    pointers[i2] = ss[i2] != null ? ss[i2].getPointer() : null;
                }
                return new PointerArray(pointers);
            }
            if (ss.length == 0) {
                throw new IllegalArgumentException("Structure array must have non-zero length");
            }
            if (ss[0] == null) {
                Structure.newInstance(type2).toArray(ss);
                return ss[0].getPointer();
            }
            Structure.autoWrite(ss);
            return ss[0].getPointer();
        }
        if (argClass.isArray()) {
            throw new IllegalArgumentException("Unsupported array argument type: " + argClass.getComponentType());
        }
        if (!allowObjects && !Native.isSupportedNativeType(arg.getClass())) {
            throw new IllegalArgumentException("Unsupported argument type " + arg.getClass().getName() + " at parameter " + index + " of function " + getName());
        }
        return arg;
    }

    private boolean isPrimitiveArray(Class<?> argClass) {
        return argClass.isArray() && argClass.getComponentType().isPrimitive();
    }

    public void invoke(Object[] args) {
        invoke(Void.class, args);
    }

    private String invokeString(int callFlags, Object[] args, boolean wide) {
        Pointer ptr = invokePointer(callFlags, args);
        if (ptr == null) {
            return null;
        }
        if (!wide) {
            String s = ptr.getString(0L, this.encoding);
            return s;
        }
        String s2 = ptr.getWideString(0L);
        return s2;
    }

    @Override // com.sun.jna.Pointer
    public String toString() {
        if (this.library != null) {
            return "native function " + this.functionName + "(" + this.library.getName() + ")@0x" + Long.toHexString(this.peer);
        }
        return "native function@0x" + Long.toHexString(this.peer);
    }

    public Object invokeObject(Object[] args) {
        return invoke(Object.class, args);
    }

    public Pointer invokePointer(Object[] args) {
        return (Pointer) invoke(Pointer.class, args);
    }

    public String invokeString(Object[] args, boolean wide) {
        Object o = invoke(wide ? WString.class : String.class, args);
        if (o != null) {
            return o.toString();
        }
        return null;
    }

    public int invokeInt(Object[] args) {
        return ((Integer) invoke(Integer.class, args)).intValue();
    }

    public long invokeLong(Object[] args) {
        return ((Long) invoke(Long.class, args)).longValue();
    }

    public float invokeFloat(Object[] args) {
        return ((Float) invoke(Float.class, args)).floatValue();
    }

    public double invokeDouble(Object[] args) {
        return ((Double) invoke(Double.class, args)).doubleValue();
    }

    public void invokeVoid(Object[] args) {
        invoke(Void.class, args);
    }

    @Override // com.sun.jna.Pointer
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != getClass()) {
            return false;
        }
        Function other = (Function) o;
        if (other.callFlags == this.callFlags && other.options.equals(this.options) && other.peer == this.peer) {
            return true;
        }
        return false;
    }

    @Override // com.sun.jna.Pointer
    public int hashCode() {
        return this.callFlags + this.options.hashCode() + super.hashCode();
    }

    static Object[] concatenateVarArgs(Object[] inArgs) {
        if (inArgs != null && inArgs.length > 0) {
            Object lastArg = inArgs[inArgs.length - 1];
            Class<?> argType = lastArg != null ? lastArg.getClass() : null;
            if (argType != null && argType.isArray()) {
                Object[] varArgs = (Object[]) lastArg;
                for (int i = 0; i < varArgs.length; i++) {
                    if (varArgs[i] instanceof Float) {
                        varArgs[i] = Double.valueOf(((Float) varArgs[i]).floatValue());
                    }
                }
                int i2 = inArgs.length;
                Object[] fullArgs = new Object[i2 + varArgs.length];
                System.arraycopy(inArgs, 0, fullArgs, 0, inArgs.length - 1);
                System.arraycopy(varArgs, 0, fullArgs, inArgs.length - 1, varArgs.length);
                fullArgs[fullArgs.length - 1] = null;
                return fullArgs;
            }
            return inArgs;
        }
        return inArgs;
    }

    static boolean isVarArgs(Method m) {
        return IS_VARARGS.isVarArgs(m);
    }

    static int fixedArgs(Method m) {
        return IS_VARARGS.fixedArgs(m);
    }

    private static class NativeMappedArray extends Memory implements PostCallRead {
        private final NativeMapped[] original;

        public NativeMappedArray(NativeMapped[] arg) {
            super(Native.getNativeSize(arg.getClass(), arg));
            this.original = arg;
            setValue(0L, this.original, this.original.getClass());
        }

        @Override // com.sun.jna.Function.PostCallRead
        public void read() {
            getValue(0L, this.original.getClass(), this.original);
        }
    }

    private static class PointerArray extends Memory implements PostCallRead {
        private final Pointer[] original;

        public PointerArray(Pointer[] arg) {
            super(Native.POINTER_SIZE * (arg.length + 1));
            this.original = arg;
            for (int i = 0; i < arg.length; i++) {
                setPointer(Native.POINTER_SIZE * i, arg[i]);
            }
            int i2 = Native.POINTER_SIZE;
            setPointer(i2 * arg.length, null);
        }

        @Override // com.sun.jna.Function.PostCallRead
        public void read() {
            read(0L, this.original, 0, this.original.length);
        }
    }

    static Boolean valueOf(boolean b) {
        return b ? Boolean.TRUE : Boolean.FALSE;
    }
}
