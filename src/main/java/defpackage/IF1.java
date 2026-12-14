package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MF1 S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IF1(MF1 mf1, C5730lH1 c5730lH1, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mf1;
        this.T = c5730lH1;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        IF1 if1 = (IF1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        if1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IF1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int i = this.S.a;
        C5730lH1 c5730lH1 = this.T;
        if (i == c5730lH1.G) {
            c5730lH1.O(this.U);
        }
        return UG2.a;
    }
}
