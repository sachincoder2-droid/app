package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HW0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FW0(HW0 hw0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = hw0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        FW0 fw0 = (FW0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        fw0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new FW0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        HW0.a(this.S);
        return UG2.a;
    }
}
