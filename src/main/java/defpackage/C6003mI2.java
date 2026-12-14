package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: mI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6003mI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8682wI2 S;
    public final /* synthetic */ C4665hI2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6003mI2(C8682wI2 c8682wI2, C4665hI2 c4665hI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8682wI2;
        this.T = c4665hI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6003mI2 c6003mI2 = (C6003mI2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6003mI2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6003mI2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Object nu1;
        boolean zBooleanValue;
        Object nu2;
        Object nu3;
        AbstractC5550kc3 c6125ml;
        C2020Tk2 c2020Tk2;
        NetworkCapabilities networkCapabilities;
        Gg3.i(obj);
        C8682wI2 c8682wI2 = this.S;
        c8682wI2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = c8682wI2.a;
        try {
            z = context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
        } catch (Exception unused) {
            z = true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                zBooleanValue = false;
            } else {
                nu1 = Boolean.valueOf(networkCapabilities.hasCapability(12));
                Object obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                zBooleanValue = ((Boolean) nu1).booleanValue();
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        try {
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
            nu2 = Boolean.valueOf(connectivityManager2.isActiveNetworkMetered() && connectivityManager2.getRestrictBackgroundStatus() == 3);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj3;
        }
        boolean zBooleanValue2 = ((Boolean) nu2).booleanValue();
        C4665hI2 c4665hI2 = this.T;
        int i = c4665hI2.a;
        try {
            nu3 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getLong("auto_attempt_" + i, 0L));
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        if (nu3 instanceof NU1) {
            nu3 = 0L;
        }
        long jLongValue = ((Number) nu3).longValue();
        long jF = c8682wI2.f();
        boolean z2 = jLongValue > 0 && jCurrentTimeMillis - jLongValue < 21600000;
        if (!z) {
            c6125ml = new C6125ml(1);
        } else if (!zBooleanValue) {
            c6125ml = new C6125ml(3);
        } else if (zBooleanValue2) {
            c6125ml = new C6125ml(2);
        } else if (z2) {
            c6125ml = new C6125ml(4);
        } else {
            c6125ml = jF < 52428800 ? new C6125ml(5) : C5857ll.a;
        }
        boolean z3 = c6125ml instanceof C6125ml;
        int i2 = c4665hI2.a;
        if (z3) {
            StringBuilder sbH = AbstractC6079mb1.h("UPDATE auto v", i2, ": skip ");
            sbH.append(AbstractC3708dj.t(((C6125ml) c6125ml).a));
            C8682wI2.n(sbH.toString());
        } else {
            C2544Yl2 c2544Yl2 = c8682wI2.e;
            if ((c2544Yl2.getValue() instanceof E10) && ((c2020Tk2 = c8682wI2.i) == null || !c2020Tk2.c())) {
                try {
                    context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putLong("auto_attempt_" + i2, jCurrentTimeMillis).apply();
                } catch (Throwable unused2) {
                }
                C8682wI2.n("UPDATE auto v" + i2 + ": downloading");
                c2544Yl2.j(null, new C10(0.0f, 0L, -1L));
                c8682wI2.i = AbstractC5030if3.f(c8682wI2.h, null, 0, new C7610sI2(c8682wI2, c4665hI2, null), 3);
            }
        }
        return UG2.a;
    }
}
