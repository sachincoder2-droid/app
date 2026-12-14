package defpackage;

/* JADX INFO: renamed from: Eg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0444Eg1 extends AbstractC2902ai1 implements InterfaceC9247yQ, BI0 {
    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        float f = 0;
        float fB = AbstractC9316yf3.b(((K10) AbstractC3974ei3.a(this, AbstractC5709lC0.a)).O, f);
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        boolean z = this.a0 && (Float.isNaN(fB) ^ true) && Float.compare(fB, f) > 0;
        int iV = true ^ Float.isNaN(fB) ? interfaceC3145bd1.V(fB) : 0;
        int iMax = z ? Math.max(abstractC4380gE1B.O, iV) : abstractC4380gE1B.O;
        int iMax2 = z ? Math.max(abstractC4380gE1B.P, iV) : abstractC4380gE1B.P;
        return interfaceC3145bd1.q(iMax, iMax2, R50.O, new C2761aB0(iMax, iMax2, abstractC4380gE1B));
    }
}
