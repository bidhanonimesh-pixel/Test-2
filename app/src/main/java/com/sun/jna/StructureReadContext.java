package com.sun.jna;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class StructureReadContext extends FromNativeContext {
    private Field field;
    private Structure structure;

    StructureReadContext(Structure struct, Field field) {
        super(field.getType());
        this.structure = struct;
        this.field = field;
    }

    public Structure getStructure() {
        return this.structure;
    }

    public Field getField() {
        return this.field;
    }
}
