package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        BR1 br1 = (BR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        br1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BR1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        NR1 nr1 = this.S;
        if (nr1.t().length() > 0) {
            nr1.d(C3759dw.e);
        }
        return UG2.a;
    }
}
