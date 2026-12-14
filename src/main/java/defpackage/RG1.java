package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RG1(C5730lH1 c5730lH1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RG1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8201uW1 c8201uW1G;
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        FW1 fw1 = (FW1) c5730lH1.h.getValue();
        String str = null;
        if (fw1 == null || !AbstractC2894ag3.b(fw1.a, this.T)) {
            fw1 = null;
        }
        C2544Yl2 c2544Yl2 = c5730lH1.d;
        XI1 xi1 = ((C5998mH1) c2544Yl2.getValue()).a;
        String str2 = xi1 != null ? xi1.a : null;
        if (str2 == null) {
            str2 = "";
        }
        if (fw1 != null && (c8201uW1G = fw1.g(str2)) != null) {
            str = c8201uW1G.a;
        }
        String str3 = str != null ? str : "";
        return new C7866tF2(fw1, Boolean.valueOf(((C5998mH1) c2544Yl2.getValue()).d(str3)), Boolean.valueOf(((C5998mH1) c2544Yl2.getValue()).c(str3)));
    }
}
