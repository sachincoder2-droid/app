package defpackage;

/* JADX INFO: renamed from: Vb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2192Vb2 extends AbstractC2902ai1 implements BI0 {
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public boolean f0;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long Q0(GY gy) {
        int iV;
        int iV2;
        int iV3;
        int i = 0;
        if (K10.a(this.d0, Float.NaN)) {
            iV = Integer.MAX_VALUE;
        } else {
            iV = gy.V(this.d0);
            if (iV < 0) {
                iV = 0;
            }
        }
        if (K10.a(this.e0, Float.NaN)) {
            iV2 = Integer.MAX_VALUE;
        } else {
            iV2 = gy.V(this.e0);
            if (iV2 < 0) {
                iV2 = 0;
            }
        }
        if (K10.a(this.b0, Float.NaN)) {
            iV3 = 0;
        } else {
            iV3 = gy.V(this.b0);
            if (iV3 > iV) {
                iV3 = iV;
            }
            if (iV3 < 0) {
                iV3 = 0;
            }
            if (iV3 == Integer.MAX_VALUE) {
                iV3 = 0;
            }
        }
        if (!K10.a(this.c0, Float.NaN)) {
            int iV4 = gy.V(this.c0);
            if (iV4 > iV2) {
                iV4 = iV2;
            }
            if (iV4 < 0) {
                iV4 = 0;
            }
            if (iV4 != Integer.MAX_VALUE) {
                i = iV4;
            }
        }
        return AbstractC5848li3.a(iV3, iV, i, iV2);
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        long jQ0 = Q0(jc0);
        return C5772lS.g(jQ0) ? C5772lS.i(jQ0) : AbstractC5848li3.h(interfaceC2299Wc1.Z(i), jQ0);
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        long jQ0 = Q0(jc0);
        return C5772lS.g(jQ0) ? C5772lS.i(jQ0) : AbstractC5848li3.h(interfaceC2299Wc1.X(i), jQ0);
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        long jQ0 = Q0(jc0);
        return C5772lS.f(jQ0) ? C5772lS.h(jQ0) : AbstractC5848li3.g(interfaceC2299Wc1.a0(i), jQ0);
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iK;
        int i;
        int iJ;
        int iH;
        long jA;
        long jQ0 = Q0(interfaceC3145bd1);
        if (this.f0) {
            jA = AbstractC5848li3.f(j, jQ0);
        } else {
            if (K10.a(this.b0, Float.NaN)) {
                iK = C5772lS.k(j);
                int i2 = C5772lS.i(jQ0);
                if (iK > i2) {
                    iK = i2;
                }
            } else {
                iK = C5772lS.k(jQ0);
            }
            if (K10.a(this.d0, Float.NaN)) {
                i = C5772lS.i(j);
                int iK2 = C5772lS.k(jQ0);
                if (i < iK2) {
                    i = iK2;
                }
            } else {
                i = C5772lS.i(jQ0);
            }
            if (K10.a(this.c0, Float.NaN)) {
                iJ = C5772lS.j(j);
                int iH2 = C5772lS.h(jQ0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = C5772lS.j(jQ0);
            }
            if (K10.a(this.e0, Float.NaN)) {
                iH = C5772lS.h(j);
                int iJ2 = C5772lS.j(jQ0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = C5772lS.h(jQ0);
            }
            jA = AbstractC5848li3.a(iK, i, iJ, iH);
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(jA);
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 10));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        long jQ0 = Q0(jc0);
        return C5772lS.f(jQ0) ? C5772lS.h(jQ0) : AbstractC5848li3.g(interfaceC2299Wc1.e(i), jQ0);
    }
}
