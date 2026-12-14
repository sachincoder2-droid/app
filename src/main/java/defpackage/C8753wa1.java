package defpackage;

/* JADX INFO: renamed from: wa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8753wa1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3937eb1 T;
    public final /* synthetic */ C8001tl0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8753wa1(C3937eb1 c3937eb1, C8001tl0 c8001tl0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
        this.U = c8001tl0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8753wa1 c8753wa1 = (C8753wa1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8753wa1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8753wa1 c8753wa1 = new C8753wa1(this.T, this.U, interfaceC4174fU);
        c8753wa1.S = obj;
        return c8753wa1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3937eb1 c3937eb1 = this.T;
        try {
            Rg3.p(c3937eb1.a, this.U);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
