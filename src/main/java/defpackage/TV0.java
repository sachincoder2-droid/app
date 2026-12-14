package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ VV0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TV0(VV0 vv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = vv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        TV0 tv0 = (TV0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        tv0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new TV0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.e();
        return UG2.a;
    }
}
