package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Ah3 extends Oe3 {
    public static final Ah3 S = new Ah3(new Object[0], 0);
    public final transient Object[] Q;
    public final transient int R;

    public Ah3(Object[] objArr, int i) {
        this.Q = objArr;
        this.R = i;
    }

    @Override // defpackage.Oe3, defpackage.Lb3
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.Q;
        int i = this.R;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.Lb3
    public final int e() {
        return this.R;
    }

    @Override // defpackage.Lb3
    public final int f() {
        return 0;
    }

    @Override // defpackage.Lb3
    public final Object[] g() {
        return this.Q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5040ih3.h(i, this.R);
        Object obj = this.Q[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
