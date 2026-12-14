package defpackage;

/* JADX INFO: renamed from: qR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7109qR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3738dq2 T;
    public final /* synthetic */ InterfaceC0937Iz2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7109qR0(C3738dq2 c3738dq2, InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3738dq2;
        this.U = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7109qR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7109qR0 c7109qR0 = new C7109qR0(this.T, this.U, interfaceC4174fU);
        c7109qR0.S = obj;
        return c7109qR0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C3738dq2 c3738dq2 = this.T;
        InterfaceC0937Iz2 interfaceC0937Iz2 = this.U;
        AbstractC5030if3.f(wu, null, 4, new C6573oR0(c3738dq2, interfaceC0937Iz2, null), 1);
        return AbstractC5030if3.f(wu, null, 4, new C6841pR0(c3738dq2, interfaceC0937Iz2, null), 1);
    }
}
