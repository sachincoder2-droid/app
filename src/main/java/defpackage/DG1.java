package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DG1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        FW1 fw1 = (FW1) c5730lH1.h.getValue();
        UG2 ug2 = UG2.a;
        if (fw1 == null) {
            return ug2;
        }
        XI1 xi1 = ((C5998mH1) c5730lH1.d.getValue()).a;
        String str = xi1 != null ? xi1.a : null;
        if (str == null) {
            str = "";
        }
        if (!fw1.f(str)) {
            c5730lH1.h.i(null);
            Q50 q50 = Q50.O;
            C2544Yl2 c2544Yl2 = c5730lH1.j;
            c2544Yl2.getClass();
            c2544Yl2.j(null, q50);
        }
        return ug2;
    }
}
