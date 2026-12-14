package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2142Up0 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F90(InterfaceC2142Up0 interfaceC2142Up0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC2142Up0;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        F90 f90 = (F90) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        f90.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new F90(this.S, (InterfaceC6123mk1) this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int i = M90.b;
        if (((CA) this.T.getValue()).f == EnumC2063Tv1.O) {
            ((C3046bF1) this.S).a(0);
        }
        return UG2.a;
    }
}
