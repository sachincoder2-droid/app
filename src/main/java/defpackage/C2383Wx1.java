package defpackage;

/* JADX INFO: renamed from: Wx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2383Wx1 extends AbstractC2902ai1 implements BI0 {
    public InterfaceC1967Sx1 b0;

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        float f = 0;
        if (Float.compare(this.b0.a(interfaceC3145bd1.getLayoutDirection()), f) < 0 || Float.compare(this.b0.d(), f) < 0 || Float.compare(this.b0.b(interfaceC3145bd1.getLayoutDirection()), f) < 0 || Float.compare(this.b0.c(), f) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int iV = interfaceC3145bd1.V(this.b0.b(interfaceC3145bd1.getLayoutDirection())) + interfaceC3145bd1.V(this.b0.a(interfaceC3145bd1.getLayoutDirection()));
        int iV2 = interfaceC3145bd1.V(this.b0.c()) + interfaceC3145bd1.V(this.b0.d());
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.o(j, -iV, -iV2));
        return interfaceC3145bd1.q(AbstractC5848li3.h(abstractC4380gE1B.O + iV, j), AbstractC5848li3.g(abstractC4380gE1B.P + iV2, j), R50.O, new C7081qK0(abstractC4380gE1B, interfaceC3145bd1, this, 20));
    }
}
