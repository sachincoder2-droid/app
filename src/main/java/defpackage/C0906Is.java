package defpackage;

/* JADX INFO: renamed from: Is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0906Is extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C1010Js T;
    public final /* synthetic */ InterfaceC7876tI0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0906Is(C1010Js c1010Js, AbstractC0472En1 abstractC0472En1, InterfaceC0035Ai0 interfaceC0035Ai0, C4595h3 c4595h3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1010Js;
        this.U = abstractC0472En1;
        this.V = interfaceC0035Ai0;
        this.W = c4595h3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0906Is) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0906Is c0906Is = new C0906Is(this.T, (AbstractC0472En1) this.U, this.V, (C4595h3) this.W, interfaceC4174fU);
        c0906Is.S = obj;
        return c0906Is;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C1010Js c1010Js = this.T;
        AbstractC5030if3.f(wu, null, 0, new C0698Gs(c1010Js, this.U, this.V, null), 3);
        return AbstractC5030if3.f(wu, null, 0, new C0802Hs(c1010Js, this.W, null), 3);
    }
}
