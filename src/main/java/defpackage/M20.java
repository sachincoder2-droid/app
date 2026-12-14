package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M20 extends AbstractC2902ai1 implements BI0 {
    public C9274yW2 b0;
    public InterfaceC0555Fi0 c0;
    public EnumC1855Rv1 d0;
    public boolean e0;

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.e0 = false;
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        if (!interfaceC3145bd1.u() || !this.e0) {
            C5911ly1 c5911ly1 = (C5911ly1) this.c0.j(new C3568dC0(Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P)), new C5772lS(j));
            this.b0.B((IU0) c5911ly1.O, c5911ly1.P);
        }
        this.e0 = interfaceC3145bd1.u() || this.e0;
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new A1(interfaceC3145bd1, this, abstractC4380gE1B, 18));
    }
}
