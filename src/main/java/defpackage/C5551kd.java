package defpackage;

/* JADX INFO: renamed from: kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5551kd implements InterfaceC9484zI0 {
    public final JE2 b;
    public final InterfaceC2232Vl2 c;
    public final /* synthetic */ C5819ld d;

    public C5551kd(C5819ld c5819ld, JE2 je2, InterfaceC6123mk1 interfaceC6123mk1) {
        this.d = c5819ld;
        this.b = je2;
        this.c = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC9484zI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.Z(i);
    }

    @Override // defpackage.InterfaceC9484zI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.X(i);
    }

    @Override // defpackage.InterfaceC9484zI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.a0(i);
    }

    @Override // defpackage.InterfaceC9484zI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        C5819ld c5819ld = this.d;
        long jA = interfaceC3145bd1.u() ? Mf3.a(abstractC4380gE1B.O, abstractC4380gE1B.P) : ((C3568dC0) this.b.a(new C1(13, c5819ld, this), new I(c5819ld, 9)).getValue()).a;
        return interfaceC3145bd1.q((int) (jA >> 32), (int) (4294967295L & jA), R50.O, new C5283jd(c5819ld, abstractC4380gE1B, jA, 0));
    }

    @Override // defpackage.InterfaceC9484zI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return interfaceC2299Wc1.e(i);
    }
}
