package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DZ2 extends IZ2 {
    public final transient int Q;
    public final transient int R;
    public final /* synthetic */ IZ2 S;

    public DZ2(IZ2 iz2, int i, int i2) {
        this.S = iz2;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int e() {
        return this.S.f() + this.Q + this.R;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int f() {
        return this.S.f() + this.Q;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final Object[] g() {
        return this.S.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC6379nh3.b(i, this.R);
        return this.S.get(i + this.Q);
    }

    @Override // defpackage.IZ2, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final IZ2 subList(int i, int i2) {
        AbstractC6379nh3.d(i, i2, this.R);
        int i3 = this.Q;
        return this.S.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
