package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: v73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8368v73 {
    public static final long[] a = {400, 1200};

    public static final void a(int i, C7639sQ c7639sQ) {
        C7639sQ c7639sQ2;
        InterfaceC6123mk1 interfaceC6123mk1;
        c7639sQ.d0(1004400794);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-1065443426);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(null, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-1065441020, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            Object objI2 = AbstractC9355yo2.i(-1065439163, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1065437555, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C3555d90(null, interfaceC6123mk2, applicationContext), Integer.valueOf(c8322uy1.h()));
            C3639dU c3639dU = (C3639dU) wu;
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(19748580, c7639sQ, new C9148y3(interfaceC6123mk2, interfaceC6123mk4, c3639dU, applicationContext, c8322uy1, interfaceC6123mk3, 5)), c7639sQ, 196608, 31);
            String str = (String) interfaceC6123mk4.getValue();
            c7639sQ.b0(-1065388027);
            if (str == null) {
                c7639sQ2 = c7639sQ;
            } else {
                C6613ob c6613obH = h(1080, c7639sQ, str);
                c7639sQ.b0(-1114085040);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = new C7879tJ(interfaceC6123mk4, 14);
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(-1250364572, c7639sQ, new C7808t3(interfaceC6123mk4, 14)), null, null, null, null, ZF2.m(-3972567, c7639sQ, new K(c6613obH, 15)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1572918, 0, 16316);
                c7639sQ2 = c7639sQ;
            }
            c7639sQ2.r(false);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                c7639sQ2.b0(-1065369573);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk3;
                    objQ4 = new C7879tJ(interfaceC6123mk1, 16);
                    c7639sQ2.l0(objQ4);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk3;
                }
                c7639sQ2.r(false);
                Q93.a((InterfaceC0035Ai0) objQ4, ZF2.m(-1652200083, c7639sQ2, new Z6(c3639dU, interfaceC6123mk1, applicationContext, c8322uy1, 7)), null, ZF2.m(1550132011, c7639sQ2, new C7808t3(interfaceC6123mk1, 15)), null, AbstractC7899tO.f, AbstractC7899tO.g, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 22);
        }
    }

    public static final void b(S72 s72, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-967956184);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(721256502);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(721262742, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(721272182, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(721274166, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(721276019, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h("", h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(721280214, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = Boolean.valueOf(AbstractC6822pM1.a("actingMode"));
            c7639sQ.l0(objI5);
        }
        boolean zBooleanValue = ((Boolean) objI5).booleanValue();
        c7639sQ.r(false);
        c7639sQ.b0(721289060);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI) {
            objQ3 = T03.h(Q50.O, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objQ3;
        Object objI6 = AbstractC9355yo2.i(721291254, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(721293046, c7639sQ, false);
        if (objI7 == c6536oI) {
            objI7 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(721298134, c7639sQ, false);
        if (objI8 == c6536oI) {
            objI8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI8;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.F7, c7639sQ);
        A03.e(c7639sQ, new C1823Rn1(s72, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, context, interfaceC6123mk7, interfaceC6123mk9, interfaceC6123mk8, interfaceC6123mk1, null), UG2.a);
        if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3796e4(s72, i, 6);
                return;
            }
            return;
        }
        AbstractC2904ai3.j(N73.b(), AbstractC5952m63.i(R.string.settings_voice_normal_title, c7639sQ), null, null, 0L, null, false, "voice_engine.normal_mode", ZF2.m(2134946855, c7639sQ, new C1410No0(zBooleanValue, interfaceC6123mk6, interfaceC6123mk5, interfaceC6123mk2, interfaceC6123mk7, (C3639dU) wu, interfaceC6123mk8, s72, context, interfaceC6123mk3, interfaceC6123mk9, interfaceC6123mk1F, interfaceC6123mk4)), c7639sQ, 113246208, 124);
        AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC6647oh3.g() ? 22 : 16));
        Ff3.a(s72, false, c7639sQ, 8, 2);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C3796e4(s72, i, 7);
        }
    }

    public static final void c(C8124uD0 c8124uD0, InterfaceC0035Ai0 interfaceC0035Ai0, C8637w8 c8637w8, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(944924044);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c8124uD0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c8637w8) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1611727104);
            C6613ob c6613obH = AbstractC8011tn2.o(c8124uD0.f) ^ true ? h(160, c7639sQ, c8124uD0.f) : null;
            c7639sQ.r(false);
            float f = 12;
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), interfaceC0035Ai0, null, 0L, null, 0.0f, new C2175Ux1(f, f, f, f), ZF2.m(1175983068, c7639sQ, new C0858Ig(c8637w8, c6613obH, c8124uD0, 9)), c7639sQ, (i2 & 112) | 14155782, 60);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c8124uD0, interfaceC0035Ai0, (InterfaceC0347Di0) c8637w8, i, 19);
        }
    }

    public static AbstractC0493Es2 d(Context context) {
        C4014es2 c4014es2G = g(context);
        i(context, c4014es2G);
        if (c4014es2G.e < 29) {
            return C5352js2.b;
        }
        if (c4014es2G.a) {
            return !c4014es2G.b ? C8031ts2.b : f(context, c4014es2G);
        }
        return C8299us2.b;
    }

    public static AbstractC0493Es2 e(Context context) {
        Object nu1;
        boolean zC;
        if (!j(context)) {
            return C0389Ds2.b;
        }
        int i = Build.VERSION.SDK_INT;
        if (AbstractC4986iW.d(context, i >= 33 ? "android.permission.NEARBY_WIFI_DEVICES" : "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return new C9371ys2(i >= 33 ? "android.permission.NEARBY_WIFI_DEVICES" : "android.permission.ACCESS_FINE_LOCATION");
        }
        if (29 <= i && i < 33) {
            try {
                Object systemService = context.getSystemService("location");
                LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
                boolean z = false;
                if (locationManager != null) {
                    int i2 = GQ0.a;
                    if (i >= 28) {
                        zC = FQ0.c(locationManager);
                    } else {
                        zC = locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
                    }
                    if (zC) {
                        z = true;
                    }
                }
                nu1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (!((Boolean) nu1).booleanValue()) {
                return C7495rs2.b;
            }
        }
        return null;
    }

    public static AbstractC0493Es2 f(Context context, C4014es2 c4014es2) {
        if (c4014es2.e < 29) {
            return C5352js2.b;
        }
        if (!c4014es2.d) {
            return C9103xs2.b;
        }
        if (!j(context)) {
            return C0389Ds2.b;
        }
        int i = Build.VERSION.SDK_INT;
        if (AbstractC4986iW.d(context, i >= 33 ? "android.permission.NEARBY_WIFI_DEVICES" : "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return null;
        }
        return new C9371ys2(i >= 33 ? "android.permission.NEARBY_WIFI_DEVICES" : "android.permission.ACCESS_FINE_LOCATION");
    }

    public static C4014es2 g(Context context) {
        Object nu1;
        Object nu2;
        PackageManager packageManager = context.getPackageManager();
        try {
            nu1 = NfcAdapter.getDefaultAdapter(context);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        NfcAdapter nfcAdapter = (NfcAdapter) nu1;
        boolean z = false;
        boolean z2 = nfcAdapter != null && packageManager.hasSystemFeature("android.hardware.nfc");
        if (nfcAdapter != null) {
            try {
                if (nfcAdapter.isEnabled()) {
                    z = true;
                }
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
        }
        nu2 = Boolean.valueOf(z);
        Object obj = Boolean.FALSE;
        if (nu2 instanceof NU1) {
            nu2 = obj;
        }
        return new C4014es2(z2, ((Boolean) nu2).booleanValue(), packageManager.hasSystemFeature("android.hardware.nfc.hce"), packageManager.hasSystemFeature("android.hardware.wifi.direct"), Build.VERSION.SDK_INT);
    }

    public static final C6613ob h(int i, C7639sQ c7639sQ, String str) {
        c7639sQ.b0(-402304522);
        c7639sQ.b0(-88521229);
        boolean zG = c7639sQ.g(str);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C5428k90(i, null, str);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        C6613ob c6613ob = (C6613ob) T03.l(null, str, (InterfaceC0555Fi0) objQ, c7639sQ, 518).getValue();
        c7639sQ.r(false);
        return c6613ob;
    }

    public static void i(Context context, C4014es2 c4014es2) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        if (context.getApplicationContext().getSharedPreferences("maya_tapsend", 0).getLong("caps_day", -1L) == jCurrentTimeMillis) {
            return;
        }
        AbstractC0094Ax.d(0, context, "maya_tapsend").putLong("caps_day", jCurrentTimeMillis).apply();
        if (c4014es2.a) {
            str = c4014es2.b ? "on" : "off";
        } else {
            str = "0";
        }
        boolean z = context.getApplicationContext().getSharedPreferences("maya_tapsend", 0).getBoolean("tap_receive_enabled", true);
        StringBuilder sbB = AbstractC2868ab2.b("caps nfc=", str, " hce=");
        sbB.append(c4014es2.c ? 1 : 0);
        sbB.append(" p2p=");
        sbB.append(c4014es2.d ? 1 : 0);
        sbB.append(" api=");
        sbB.append(c4014es2.e);
        sbB.append(" recv=");
        sbB.append(z ? 1 : 0);
        AbstractC9172y73.d(sbB.toString());
    }

    public static boolean j(Context context) {
        Object nu1;
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            boolean z = false;
            if (wifiManager != null && wifiManager.isWifiEnabled()) {
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
