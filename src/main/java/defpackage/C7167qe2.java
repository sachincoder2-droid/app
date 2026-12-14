package defpackage;

/* JADX INFO: renamed from: qe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7167qe2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7167qe2(C0853Ie2 c0853Ie2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7167qe2 c7167qe2 = (C7167qe2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7167qe2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7167qe2 c7167qe2 = new C7167qe2(this.T, this.U, interfaceC4174fU);
        c7167qe2.S = obj;
        return c7167qe2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C0853Ie2 c0853Ie2 = this.T;
        for (C5286jd2 c5286jd2 : c0853Ie2.b.b()) {
            AbstractC5030if3.f(wu, null, 0, new C6631oe2(c0853Ie2, c5286jd2, this.U, null), 3);
            AbstractC5030if3.f(wu, null, 0, new C6899pe2(c0853Ie2, c5286jd2, null), 3);
        }
        return UG2.a;
    }
}
