package defpackage;

/* JADX INFO: renamed from: Lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1210Lq extends AbstractC2902ai1 implements BI0 {
    public InterfaceC0139Bi0 b0;

    public C1210Lq(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b0 = interfaceC0139Bi0;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C1(15, abstractC4380gE1B, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.b0 + ')';
    }
}
