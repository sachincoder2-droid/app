package defpackage;

import android.net.ConnectivityManager;

/* JADX INFO: renamed from: dH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3589dH1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5730lH1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3589dH1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3589dH1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3589dH1 c3589dH1 = new C3589dH1(this.T, interfaceC4174fU);
        c3589dH1.S = obj;
        return c3589dH1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean z = this.T.C;
        UG2 ug2 = UG2.a;
        if (z) {
            return ug2;
        }
        this.T.C = true;
        C5730lH1 c5730lH1 = this.T;
        if (!c5730lH1.D) {
            C2544Yl2 c2544Yl2 = c5730lH1.d;
            try {
                nu1 = ((C7074qI1) c5730lH1.x.getValue()).a();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            C5998mH1 c5998mH1 = new C5998mH1();
            if (nu1 instanceof NU1) {
                nu1 = c5998mH1;
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, nu1);
            this.T.D = true;
        }
        C5730lH1 c5730lH2 = this.T;
        if (c5730lH2.N == null) {
            Object systemService = c5730lH2.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                C8747wZ c8747wZ = new C8747wZ(c5730lH2, 4);
                try {
                    connectivityManager.registerDefaultNetworkCallback(c8747wZ);
                    c5730lH2.N = c8747wZ;
                } catch (Throwable unused) {
                }
            }
        }
        C5730lH1 c5730lH3 = this.T;
        SD0 sd0 = c5730lH3.L;
        if (sd0 == null || !sd0.c()) {
            c5730lH3.L = AbstractC5030if3.f(c5730lH3.w, null, 0, new C5462kH1(c5730lH3, null), 3);
        }
        try {
            XF.a.h(this.T.a);
        } catch (Throwable unused2) {
        }
        try {
            C1169Lf2.a.g(this.T.a);
        } catch (Throwable unused3) {
        }
        try {
            US0.a.f(this.T.a);
        } catch (Throwable unused4) {
        }
        try {
            HB.a.f(this.T.a);
        } catch (Throwable unused5) {
        }
        this.T.o("start");
        return ug2;
    }
}
