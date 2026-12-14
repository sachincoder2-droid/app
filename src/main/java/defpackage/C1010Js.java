package defpackage;

/* JADX INFO: renamed from: Js, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1010Js extends AbstractC2902ai1 implements InterfaceC0178Bs, InterfaceC7340rI0, InterfaceC3047bF2 {
    public static final C6536oI d0 = new C6536oI(21);
    public WS b0;
    public boolean c0;

    public static final C6298nP1 Q0(C1010Js c1010Js, InterfaceC7876tI0 interfaceC7876tI0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C6298nP1 c6298nP1;
        if (!c1010Js.a0 || !c1010Js.c0) {
            return null;
        }
        AbstractC0472En1 abstractC0472En1G = S03.g(c1010Js);
        if (!interfaceC7876tI0.J()) {
            interfaceC7876tI0 = null;
        }
        if (interfaceC7876tI0 == null || (c6298nP1 = (C6298nP1) interfaceC0035Ai0.a()) == null) {
            return null;
        }
        return c6298nP1.l(abstractC0472En1G.P(interfaceC7876tI0, false).f());
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC0178Bs
    public final Object T(AbstractC0472En1 abstractC0472En1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new C0906Is(this, abstractC0472En1, interfaceC0035Ai0, new C4595h3((Object) this, (Object) abstractC0472En1, interfaceC0035Ai0, 6), null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    @Override // defpackage.InterfaceC7340rI0
    public final void r(InterfaceC7876tI0 interfaceC7876tI0) {
        this.c0 = true;
    }

    @Override // defpackage.InterfaceC3047bF2
    public final Object s() {
        return d0;
    }
}
