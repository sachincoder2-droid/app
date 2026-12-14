package defpackage;

import java.util.Objects;

/* JADX INFO: renamed from: f33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4063f33 extends AbstractC9415z23 {
    public static final C4063f33 S = new C4063f33(new Object[0], 0);
    public final transient Object[] Q;
    public final transient int R;

    public C4063f33(Object[] objArr, int i) {
        this.Q = objArr;
        this.R = i;
    }

    @Override // defpackage.AbstractC9415z23, defpackage.AbstractC6200n23
    public final int d(Object[] objArr, int i) {
        Object[] objArr2 = this.Q;
        int i2 = this.R;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.AbstractC6200n23
    public final int e() {
        return this.R;
    }

    @Override // defpackage.AbstractC6200n23
    public final int f() {
        return 0;
    }

    @Override // defpackage.AbstractC6200n23
    public final Object[] g() {
        return this.Q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Zg3.e(i, this.R);
        Object obj = this.Q[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
