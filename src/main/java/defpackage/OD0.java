package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public enum OD0 {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(C1745Qu.class, C1745Qu.Q),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Object O;

    OD0(Class cls, Serializable serializable) {
    }
}
