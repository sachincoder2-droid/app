package defpackage;

/* JADX INFO: renamed from: qd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7160qd0 extends AbstractC2902ai1 implements BI0 {
    public int b0;
    public float c0;

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iK;
        int i;
        int iH;
        int i2;
        if (!C5772lS.e(j) || this.b0 == 1) {
            iK = C5772lS.k(j);
            i = C5772lS.i(j);
        } else {
            iK = AbstractC9316yf3.i(Math.round(C5772lS.i(j) * this.c0), C5772lS.k(j), C5772lS.i(j));
            i = iK;
        }
        if (!C5772lS.d(j) || this.b0 == 2) {
            int iJ = C5772lS.j(j);
            iH = C5772lS.h(j);
            i2 = iJ;
        } else {
            i2 = AbstractC9316yf3.i(Math.round(C5772lS.h(j) * this.c0), C5772lS.j(j), C5772lS.h(j));
            iH = i2;
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.a(iK, i, i2, iH));
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 6));
    }
}
