package defpackage;

import java.util.Objects;

/* JADX INFO: renamed from: l03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5654l03 extends IZ2 {
    public final transient Object[] Q;
    public final transient int R;
    public final transient int S;

    public C5654l03(Object[] objArr, int i, int i2) {
        this.Q = objArr;
        this.R = i;
        this.S = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC6379nh3.b(i, this.S);
        Object obj = this.Q[i + i + this.R];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.S;
    }
}
