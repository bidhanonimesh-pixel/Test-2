package com.sun.jna;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class StructureWriteContext extends ToNativeContext {
    private Field field;
    private Structure struct;

    StructureWriteContext(Structure struct, Field field) {
        this.struct = struct;
        this.field = field;
    }

    public Structure getStructure() {
        return this.struct;
    }

    public Field getField() {
        return this.field;
    }
}
