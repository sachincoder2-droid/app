package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3738dq2 T;
    public final /* synthetic */ InterfaceC0937Iz2 U;
    public final /* synthetic */ C4901iA2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JU(C3738dq2 c3738dq2, InterfaceC0937Iz2 interfaceC0937Iz2, C4901iA2 c4901iA2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3738dq2;
        this.U = interfaceC0937Iz2;
        this.V = c4901iA2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        JU ju = (JU) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        ju.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        JU ju = new JU(this.T, this.U, this.V, interfaceC4174fU);
        ju.S = obj;
        return ju;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C3738dq2 c3738dq2 = this.T;
        AbstractC5030if3.f(wu, null, 4, new HU(c3738dq2, this.U, null), 1);
        AbstractC5030if3.f(wu, null, 4, new IU(c3738dq2, this.V, null), 1);
        return UG2.a;
    }
}
