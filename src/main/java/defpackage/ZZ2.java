package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ZZ2 extends IZ2 {
    public static final ZZ2 S = new ZZ2(new Object[0], 0);
    public final transient Object[] Q;
    public final transient int R;

    public ZZ2(Object[] objArr, int i) {
        this.Q = objArr;
        this.R = i;
    }

    @Override // defpackage.IZ2, defpackage.AbstractC7946tZ2
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.Q;
        int i = this.R;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int e() {
        return this.R;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int f() {
        return 0;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final Object[] g() {
        return this.Q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC6379nh3.b(i, this.R);
        Object obj = this.Q[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
