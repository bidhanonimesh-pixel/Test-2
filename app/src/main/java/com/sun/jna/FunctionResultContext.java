package com.sun.jna;

/* JADX INFO: loaded from: classes.dex */
public class FunctionResultContext extends FromNativeContext {
    private Object[] args;
    private Function function;

    FunctionResultContext(Class<?> resultClass, Function function, Object[] args) {
        super(resultClass);
        this.function = function;
        this.args = args;
    }

    public Function getFunction() {
        return this.function;
    }

    public Object[] getArguments() {
        return this.args;
    }
}
