package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZH2 extends AbstractC2902ai1 implements BI0 {
    public float b0;
    public float c0;

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int iZ = interfaceC2299Wc1.Z(i);
        int iV = !K10.a(this.b0, Float.NaN) ? jc0.V(this.b0) : 0;
        return iZ < iV ? iV : iZ;
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int iX = interfaceC2299Wc1.X(i);
        int iV = !K10.a(this.b0, Float.NaN) ? jc0.V(this.b0) : 0;
        return iX < iV ? iV : iX;
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int iA0 = interfaceC2299Wc1.a0(i);
        int iV = !K10.a(this.c0, Float.NaN) ? jc0.V(this.c0) : 0;
        return iA0 < iV ? iV : iA0;
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iK;
        int iJ = 0;
        if (K10.a(this.b0, Float.NaN) || C5772lS.k(j) != 0) {
            iK = C5772lS.k(j);
        } else {
            iK = interfaceC3145bd1.V(this.b0);
            int i = C5772lS.i(j);
            if (iK > i) {
                iK = i;
            }
            if (iK < 0) {
                iK = 0;
            }
        }
        int i2 = C5772lS.i(j);
        if (K10.a(this.c0, Float.NaN) || C5772lS.j(j) != 0) {
            iJ = C5772lS.j(j);
        } else {
            int iV = interfaceC3145bd1.V(this.c0);
            int iH = C5772lS.h(j);
            if (iV > iH) {
                iV = iH;
            }
            if (iV >= 0) {
                iJ = iV;
            }
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.a(iK, i2, iJ, C5772lS.h(j)));
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 14));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        int iE = interfaceC2299Wc1.e(i);
        int iV = !K10.a(this.c0, Float.NaN) ? jc0.V(this.c0) : 0;
        return iE < iV ? iV : iE;
    }
}
