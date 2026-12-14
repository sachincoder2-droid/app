package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class KC0 extends AbstractC2902ai1 implements BI0 {
    public abstract long Q0(InterfaceC2299Wc1 interfaceC2299Wc1, long j);

    public abstract boolean R0();

    @Override // defpackage.BI0
    public int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.BI0
    public int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.X(i);
    }

    public int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.a0(i);
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        long jQ0 = Q0(interfaceC2299Wc1, j);
        if (R0()) {
            jQ0 = AbstractC5848li3.f(j, jQ0);
        }
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(jQ0);
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 7));
    }

    public int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.e(i);
    }
}
