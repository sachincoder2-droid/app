package defpackage;

import android.net.ConnectivityManager;

/* JADX INFO: renamed from: gH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4392gH1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4392gH1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4392gH1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4392gH1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5730lH1 c5730lH1 = this.S;
        int i = c5730lH1.O;
        UG2 ug2 = UG2.a;
        if (i > 0) {
            return ug2;
        }
        c5730lH1.C = false;
        C5730lH1 c5730lH2 = this.S;
        Object systemService = c5730lH2.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        C8747wZ c8747wZ = c5730lH2.N;
        if (c8747wZ != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(c8747wZ);
            } catch (Throwable unused) {
            }
        }
        c5730lH2.N = null;
        SD0 sd0 = this.S.L;
        if (sd0 != null) {
            sd0.g(null);
        }
        C5730lH1 c5730lH3 = this.S;
        c5730lH3.L = null;
        c5730lH3.n("stop");
        SD0 sd1 = this.S.I;
        if (sd1 != null) {
            sd1.g(null);
        }
        C5730lH1 c5730lH4 = this.S;
        c5730lH4.I = null;
        C2544Yl2 c2544Yl2 = c5730lH4.b;
        HF1 hf1 = new HF1(1, 6, 0L, null);
        c2544Yl2.getClass();
        c2544Yl2.j(null, hf1);
        return ug2;
    }
}
