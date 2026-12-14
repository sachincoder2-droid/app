package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        MG1 mg1 = (MG1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        mg1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MG1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        int i = c5730lH1.O - 1;
        if (i < 0) {
            i = 0;
        }
        c5730lH1.O = i;
        if (i == 0) {
            c5730lH1.o("screen gone");
        }
        return UG2.a;
    }
}
