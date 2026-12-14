package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IR0 implements InterfaceC7876tI0 {
    public final HR0 O;

    public IR0(HR0 hr0) {
        this.O = hr0;
    }

    @Override // defpackage.InterfaceC7876tI0
    public final boolean J() {
        return this.O.Z.Z0().a0;
    }

    @Override // defpackage.InterfaceC7876tI0
    public final void L(float[] fArr) {
        this.O.Z.L(fArr);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final void O(InterfaceC7876tI0 interfaceC7876tI0, float[] fArr) {
        this.O.Z.O(interfaceC7876tI0, fArr);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final C6298nP1 P(InterfaceC7876tI0 interfaceC7876tI0, boolean z) {
        return this.O.Z.P(interfaceC7876tI0, z);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long S() {
        HR0 hr0 = this.O;
        return Mf3.a(hr0.O, hr0.P);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long T(long j) {
        return this.O.Z.T(C1935Sp1.i(j, a()));
    }

    public final long a() {
        HR0 hr0 = this.O;
        HR0 hr0A = AbstractC6116mi3.a(hr0);
        return C1935Sp1.h(b(hr0A.c0, 0L), hr0.Z.h1(hr0A.Z, 0L));
    }

    public final long b(InterfaceC7876tI0 interfaceC7876tI0, long j) {
        boolean z = interfaceC7876tI0 instanceof IR0;
        HR0 hr0 = this.O;
        if (!z) {
            HR0 hr0A = AbstractC6116mi3.a(hr0);
            long jB = b(hr0A.c0, j);
            AbstractC0472En1 abstractC0472En1 = hr0A.Z;
            abstractC0472En1.getClass();
            return C1935Sp1.i(jB, abstractC0472En1.h1(interfaceC7876tI0, 0L));
        }
        HR0 hr1 = ((IR0) interfaceC7876tI0).O;
        hr1.Z.i1();
        HR0 hr0X0 = hr0.Z.V0(hr1.Z).X0();
        if (hr0X0 != null) {
            long jB2 = WB0.b(WB0.c(hr1.Q0(hr0X0, false), Kf3.j(j)), hr0.Q0(hr0X0, false));
            return R73.a((int) (jB2 >> 32), (int) (jB2 & 4294967295L));
        }
        HR0 hr0A2 = AbstractC6116mi3.a(hr1);
        long jC = WB0.c(WB0.c(hr1.Q0(hr0A2, false), hr0A2.a0), Kf3.j(j));
        HR0 hr0A3 = AbstractC6116mi3.a(hr0);
        long jB3 = WB0.b(jC, WB0.c(hr0.Q0(hr0A3, false), hr0A3.a0));
        return hr0A3.Z.c0.h1(hr0A2.Z.c0, R73.a((int) (jB3 >> 32), (int) (jB3 & 4294967295L)));
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long f(long j) {
        return C1935Sp1.i(this.O.Z.f(j), a());
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long g(long j) {
        return this.O.Z.g(C1935Sp1.i(j, a()));
    }

    @Override // defpackage.InterfaceC7876tI0
    public final InterfaceC7876tI0 l() {
        HR0 hr0X0;
        if (!J()) {
            Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC0472En1 abstractC0472En1 = ((AbstractC0472En1) this.O.Z.Z.k0.d).c0;
        if (abstractC0472En1 == null || (hr0X0 = abstractC0472En1.X0()) == null) {
            return null;
        }
        return hr0X0.c0;
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long t(InterfaceC7876tI0 interfaceC7876tI0, long j) {
        return b(interfaceC7876tI0, j);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long v(long j) {
        return C1935Sp1.i(this.O.Z.v(j), a());
    }
}
