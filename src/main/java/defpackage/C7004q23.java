package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: q23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7004q23 extends AbstractC8874x13 implements Serializable {
    public final Object O;
    public final Object P;

    public C7004q23(Object obj, Object obj2) {
        this.O = obj;
        this.P = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
