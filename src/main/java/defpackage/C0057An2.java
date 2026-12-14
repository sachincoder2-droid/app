package defpackage;

import androidx.compose.foundation.text.handwriting.a;

/* JADX INFO: renamed from: An2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057An2 extends AbstractC5260jY implements BI0, CJ1, InterfaceC6634of0 {
    public InterfaceC0035Ai0 d0;
    public boolean e0;
    public final C3738dq2 f0;

    public C0057An2(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.d0 = interfaceC0035Ai0;
        C9619zn2 c9619zn2 = new C9619zn2(this, null);
        C7613sJ1 c7613sJ1 = AbstractC2456Xp2.a;
        C3738dq2 c3738dq2 = new C3738dq2(null, null, null, c9619zn2);
        Q0(c3738dq2);
        this.f0 = c3738dq2;
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        this.f0.L(c7613sJ1, enumC7881tJ1, j);
    }

    @Override // defpackage.InterfaceC6634of0
    public final void Z(EnumC0647Gf0 enumC0647Gf0) {
        this.e0 = enumC0647Gf0.a();
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        int iV = interfaceC3145bd1.V(a.a);
        int iV2 = interfaceC3145bd1.V(a.b);
        int i = iV2 * 2;
        int i2 = iV * 2;
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.o(j, i, i2));
        int i3 = abstractC4380gE1B.P - i2;
        return interfaceC3145bd1.q(abstractC4380gE1B.O - i, i3, R50.O, new C2761aB0(abstractC4380gE1B, iV2, iV, 3));
    }

    @Override // defpackage.CJ1
    public final void m0() {
        this.f0.m0();
    }
}
