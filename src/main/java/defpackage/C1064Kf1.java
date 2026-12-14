package defpackage;

/* JADX INFO: renamed from: Kf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1064Kf1 implements GZ1 {
    public final AbstractC4580h0 a;
    public final WG2 b;
    public final S80 c;

    public C1064Kf1(WG2 wg2, S80 s80, AbstractC4580h0 abstractC4580h0) {
        this.b = wg2;
        s80.getClass();
        this.c = s80;
        this.a = abstractC4580h0;
    }

    @Override // defpackage.GZ1
    public final void a(Object obj, C1961Sw c1961Sw, R80 r80) {
        this.b.getClass();
        WG2.a(obj);
        this.c.getClass();
        AbstractC9355yo2.m(obj);
        throw null;
    }

    @Override // defpackage.GZ1
    public final void b(Object obj, C6666om0 c6666om0) {
        this.c.getClass();
        AbstractC9355yo2.m(obj);
        throw null;
    }

    @Override // defpackage.GZ1
    public final boolean equals(Object obj, Object obj2) {
        WG2 wg2 = this.b;
        wg2.getClass();
        VG2 vg2 = ((AbstractC0979Jk0) obj).unknownFields;
        wg2.getClass();
        return vg2.equals(((AbstractC0979Jk0) obj2).unknownFields);
    }

    @Override // defpackage.GZ1
    public final int getSerializedSize(Object obj) {
        this.b.getClass();
        VG2 vg2 = ((AbstractC0979Jk0) obj).unknownFields;
        int i = vg2.d;
        if (i != -1) {
            return i;
        }
        int iL = 0;
        for (int i2 = 0; i2 < vg2.a; i2++) {
            int i3 = vg2.b[i2] >>> 3;
            iL += C5748lM.l(3, (C1745Qu) vg2.c[i2]) + C5748lM.D(2, i3) + (C5748lM.C(1) * 2);
        }
        vg2.d = iL;
        return iL;
    }

    @Override // defpackage.GZ1
    public final int hashCode(Object obj) {
        this.b.getClass();
        return ((AbstractC0979Jk0) obj).unknownFields.hashCode();
    }

    @Override // defpackage.GZ1
    public final boolean isInitialized(Object obj) {
        this.c.getClass();
        AbstractC9355yo2.m(obj);
        throw null;
    }

    @Override // defpackage.GZ1
    public final void makeImmutable(Object obj) {
        this.b.getClass();
        WG2.b(obj);
        this.c.getClass();
        AbstractC9355yo2.m(obj);
        throw null;
    }

    @Override // defpackage.GZ1
    public final void mergeFrom(Object obj, Object obj2) {
        JZ1.B(this.b, obj, obj2);
    }

    @Override // defpackage.GZ1
    public final AbstractC0979Jk0 newInstance() {
        AbstractC4580h0 abstractC4580h0 = this.a;
        return abstractC4580h0 instanceof AbstractC0979Jk0 ? ((AbstractC0979Jk0) abstractC4580h0).l() : ((AbstractC0771Hk0) ((AbstractC0979Jk0) abstractC4580h0).f(5)).b();
    }
}
