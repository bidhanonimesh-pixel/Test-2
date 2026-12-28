package com.sun.jna;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class MethodParameterContext extends FunctionParameterContext {
    private Method method;

    MethodParameterContext(Function f, Object[] args, int index, Method m) {
        super(f, args, index);
        this.method = m;
    }

    public Method getMethod() {
        return this.method;
    }
}
