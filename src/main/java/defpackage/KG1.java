package defpackage;

import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final class KG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ Network T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KG1(C5730lH1 c5730lH1, Network network, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = network;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KG1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Network network;
        Gg3.i(obj);
        boolean z = this.S.C;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        C5730lH1 c5730lH1 = this.S;
        if (c5730lH1.E != null && c5730lH1.F && (network = c5730lH1.M) != null && !AbstractC2894ag3.b(this.T, network)) {
            this.S.getClass();
            C5730lH1.S("network changed: redial");
            this.S.n("network changed");
        }
        C5730lH1 c5730lH2 = this.S;
        if (c5730lH2.E == null) {
            c5730lH2.H = 0;
            SD0 sd0 = c5730lH2.I;
            if (sd0 != null) {
                sd0.g(null);
            }
            C5730lH1 c5730lH3 = this.S;
            c5730lH3.I = null;
            if (((HF1) c5730lH3.b.getValue()).a == 7) {
                C2544Yl2 c2544Yl2 = this.S.b;
                HF1 hf1 = new HF1(5, 6, 0L, null);
                c2544Yl2.getClass();
                c2544Yl2.j(null, hf1);
            }
            this.S.o("network");
        }
        return ug2;
    }
}
