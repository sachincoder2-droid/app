package defpackage;

/* JADX INFO: renamed from: w23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8611w23 extends AbstractC9415z23 {
    public final transient int Q;
    public final transient int R;
    public final /* synthetic */ AbstractC9415z23 S;

    public C8611w23(AbstractC9415z23 abstractC9415z23, int i, int i2) {
        this.S = abstractC9415z23;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.AbstractC6200n23
    public final int e() {
        return this.S.f() + this.Q + this.R;
    }

    @Override // defpackage.AbstractC6200n23
    public final int f() {
        return this.S.f() + this.Q;
    }

    @Override // defpackage.AbstractC6200n23
    public final Object[] g() {
        return this.S.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        Zg3.e(i, this.R);
        return this.S.get(i + this.Q);
    }

    @Override // defpackage.AbstractC9415z23, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final AbstractC9415z23 subList(int i, int i2) {
        Zg3.f(i, i2, this.R);
        int i3 = this.Q;
        return this.S.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
