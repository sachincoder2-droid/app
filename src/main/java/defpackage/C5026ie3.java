package defpackage;

/* JADX INFO: renamed from: ie3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5026ie3 extends Oe3 {
    public final transient int Q;
    public final transient int R;
    public final /* synthetic */ Oe3 S;

    public C5026ie3(Oe3 oe3, int i, int i2) {
        this.S = oe3;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.Lb3
    public final int e() {
        return this.S.f() + this.Q + this.R;
    }

    @Override // defpackage.Lb3
    public final int f() {
        return this.S.f() + this.Q;
    }

    @Override // defpackage.Lb3
    public final Object[] g() {
        return this.S.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC5040ih3.h(i, this.R);
        return this.S.get(i + this.Q);
    }

    @Override // defpackage.Oe3, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Oe3 subList(int i, int i2) {
        AbstractC5040ih3.i(i, i2, this.R);
        int i3 = this.Q;
        return this.S.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.R;
    }
}
