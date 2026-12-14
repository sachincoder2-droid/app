package defpackage;

/* JADX INFO: renamed from: Kb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1049Kb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ C8322uy1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049Kb2(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC0035Ai0;
        this.T = interfaceC6123mk1;
        this.U = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1049Kb2 c1049Kb2 = (C1049Kb2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1049Kb2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1049Kb2(this.S, (InterfaceC6123mk1) this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
        if (((InterfaceC9027xb2) this.T.getValue()) instanceof C8223ub2) {
            this.S.a();
            C8322uy1 c8322uy1 = this.U;
            AbstractC1984Tb2.f(c8322uy1.h() + 1, c8322uy1);
        }
        return UG2.a;
    }
}
