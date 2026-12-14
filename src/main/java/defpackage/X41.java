package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3937eb1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X41(C3937eb1 c3937eb1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3937eb1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        X41 x41 = (X41) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        x41.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new X41(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3937eb1.z0(this.S, this.T, false, false, 6);
        return UG2.a;
    }
}
