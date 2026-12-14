package defpackage;

/* JADX INFO: renamed from: Uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2161Uu extends AbstractC2902ai1 implements InterfaceC0376Dp1, InterfaceC2949au, InterfaceC2722a30 {
    public final C2369Wu b0;
    public boolean c0;
    public InterfaceC0139Bi0 d0;

    public C2161Uu(C2369Wu c2369Wu, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b0 = c2369Wu;
        this.d0 = interfaceC0139Bi0;
        c2369Wu.O = this;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
    }

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        Q0();
    }

    public final void Q0() {
        this.c0 = false;
        this.b0.P = null;
        B53.a(this);
    }

    @Override // defpackage.InterfaceC2949au
    public final GY a() {
        return S03.h(this).f0;
    }

    @Override // defpackage.InterfaceC2949au
    public final long d() {
        return Mf3.d(S03.f(this, 128).Q);
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        boolean z = this.c0;
        C2369Wu c2369Wu = this.b0;
        if (!z) {
            c2369Wu.P = null;
            N73.c(this, new D1(14, this, c2369Wu));
            if (c2369Wu.P == null) {
                Cf3.e("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.c0 = true;
        }
        ((InterfaceC0139Bi0) c2369Wu.P.P).k(ji0);
    }

    @Override // defpackage.InterfaceC2949au
    public final EnumC8144uI0 getLayoutDirection() {
        return S03.h(this).g0;
    }

    @Override // defpackage.InterfaceC2722a30
    public final void t0() {
        Q0();
    }
}
