package defpackage;

/* JADX INFO: renamed from: Hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0802Hs extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1010Js T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0802Hs(C1010Js c1010Js, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1010Js;
        this.U = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0802Hs) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0802Hs(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC0178Bs c1114Ks;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1010Js c1010Js = this.T;
            if (c1010Js.a0) {
                if (c1010Js.O.a0) {
                    c1114Ks = (InterfaceC0178Bs) Wb3.a(c1010Js, C1010Js.d0);
                    if (c1114Ks == null) {
                        c1114Ks = new C1114Ks(c1010Js);
                    }
                } else {
                    c1114Ks = null;
                }
                if (c1114Ks != null) {
                    AbstractC0472En1 abstractC0472En1G = S03.g(c1010Js);
                    this.S = 1;
                    if (c1114Ks.T(abstractC0472En1G, this.U, this) == xu) {
                        return xu;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
