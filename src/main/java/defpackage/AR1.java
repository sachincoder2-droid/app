package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AR1(NR1 nr1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        AR1 ar1 = (AR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        ar1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AR1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        NR1 nr1 = this.S;
        String strT = nr1.t();
        String str = this.T;
        if (AbstractC2894ag3.b(strT, str) && str.length() > 0) {
            nr1.d(new C5097iw(this.U));
        }
        return UG2.a;
    }
}
