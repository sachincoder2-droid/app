package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class DV0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DV0(Context context, int i) {
        super(0);
        this.P = i;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z;
        boolean z2;
        boolean zIsIgnoringBatteryOptimizations;
        List listQ;
        Object nu1;
        FirebaseMessaging firebaseMessaging;
        Executor executorC5115j00;
        Intent intentRegisterReceiver;
        Object nu2;
        Object nu3;
        Object nu4;
        int i = 10;
        int i2 = 2;
        boolean z3 = false;
        switch (this.P) {
            case 0:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E(this.Q, "mera portfolio review karo");
                return UG2.a;
            case 1:
                GD0 gd1 = MayaForegroundService.T5;
                GD0.E(this.Q, "agle saat din ka content calendar banao");
                return UG2.a;
            case 2:
                GD0 gd2 = MayaForegroundService.T5;
                GD0.E(this.Q, "agle tees din ka content calendar banao");
                return UG2.a;
            case 3:
                GD0 gd3 = MayaForegroundService.T5;
                GD0.E(this.Q, "mere business ke liye aaj ke trend ideas nikalo");
                return UG2.a;
            case 4:
                GD0 gd4 = MayaForegroundService.T5;
                Context context = this.Q;
                C2544Yl2 c2544Yl2 = MayaForegroundService.G7;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                try {
                    context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENGINE_SWITCH"));
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 5:
                GD0 gd5 = MayaForegroundService.T5;
                AbstractC5030if3.f(MayaForegroundService.U5, null, 0, new C6193n11(this.Q.getApplicationContext(), null), 3);
                return UG2.a;
            case 6:
                GD0 gd6 = MayaForegroundService.T5;
                Context context2 = this.Q;
                context2.startService(new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.TOGGLE_MIC"));
                return UG2.a;
            case 7:
                C1281Mi.a.d(this.Q, "card");
                return UG2.a;
            case 8:
                C1281Mi.a.a(this.Q, "card");
                return UG2.a;
            case 9:
                GD0 gd7 = MayaForegroundService.T5;
                Context context3 = this.Q;
                Iterable iterable = (Iterable) MayaForegroundService.B7.getValue();
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((C3952ee1) it.next()).a));
                }
                Set setT0 = AbstractC6552oM.t0(arrayList);
                C2544Yl2 c2544Yl3 = MayaForegroundService.B7;
                Q50 q50 = Q50.O;
                c2544Yl3.getClass();
                c2544Yl3.j(null, q50);
                if (!setT0.isEmpty()) {
                    C6630oe1 c6630oe1F = C6630oe1.r.f(context3);
                    synchronized (c6630oe1F.e) {
                        try {
                            List listG = c6630oe1F.g();
                            int size = listG.size();
                            AbstractC8159uM.w(listG, new C4395gI0(setT0, i2), true);
                            if (listG.size() != size) {
                                c6630oe1F.o(true);
                                Iterator it2 = setT0.iterator();
                                while (it2.hasNext()) {
                                    c6630oe1F.g.A(((Number) it2.next()).longValue());
                                }
                                c6630oe1F.k(listG);
                            }
                            listG.size();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return UG2.a;
            case 10:
                Context context4 = this.Q;
                try {
                    z = context4.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("setup_done", false);
                    break;
                } catch (Exception unused2) {
                    z = false;
                }
                if (!z) {
                    S72 s72D = S72.g.d(context4.getApplicationContext());
                    try {
                        z2 = s72D.s() || (AbstractC8011tn2.o(s72D.f()) ^ true);
                    } catch (Exception unused3) {
                    }
                    boolean z4 = AbstractC4986iW.d(context4, "android.permission.RECORD_AUDIO") == 0;
                    try {
                        zIsIgnoringBatteryOptimizations = ((PowerManager) context4.getSystemService("power")).isIgnoringBatteryOptimizations(context4.getPackageName());
                    } catch (Exception unused4) {
                        zIsIgnoringBatteryOptimizations = true;
                    }
                    if ((z2 && z4 && zIsIgnoringBatteryOptimizations) ? false : true) {
                        z3 = true;
                    } else {
                        try {
                            context4.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("setup_done", true).apply();
                            break;
                        } catch (Throwable unused5) {
                        }
                    }
                    break;
                }
                return T03.h(Boolean.valueOf(z3), H53.Y);
            case 11:
                AbstractC3702dh3.b(this.Q, "https://getmaya.online/contact");
                return UG2.a;
            case 12:
                return S72.g.d(this.Q).d();
            case TYPE_UINT32_VALUE:
                return S72.g.d(this.Q).f();
            case TYPE_ENUM_VALUE:
                return S72.g.d(this.Q).o();
            case TYPE_SFIXED32_VALUE:
                boolean z5 = !((Collection) C0853Ie2.I.o(this.Q).j.O.getValue()).isEmpty();
                Collection collectionSingletonList = z5 ? Collections.singletonList("smart_home_control") : Q50.O;
                C5746lL1 c5746lL1J = C5746lL1.h.j(this.Q);
                Set set = z5 ? V50.O : C1268Me2.c;
                synchronized (c5746lL1J.c) {
                    listQ = H53.q(AbstractC6552oM.q0(((LinkedHashMap) c5746lL1J.c()).values()), System.currentTimeMillis(), set);
                }
                return AbstractC6552oM.c0(listQ, collectionSingletonList);
            case 16:
                if (I91.b) {
                    I91 i91 = I91.a;
                    if (I91.e(this.Q).length() > 0) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            case TYPE_SINT32_VALUE:
                I91 i92 = I91.a;
                Context context5 = this.Q;
                String strE = I91.e(context5);
                if (I91.b) {
                    if (strE.length() == 0) {
                        return null;
                    }
                    return strE;
                }
                if (strE.length() == 0) {
                    return null;
                }
                I91.d(context5, "");
                AbstractC3806e6.c("PUSH token present=no: push is off in this build, the relay is told to forget the old one");
                return "";
            case TYPE_SINT64_VALUE:
                I91 i93 = I91.a;
                Context context6 = this.Q;
                if (I91.b) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (I91.c == 0 || jElapsedRealtime - I91.c >= 60000) {
                        I91.c = jElapsedRealtime;
                        try {
                            C8097u70 c8097u70 = FirebaseMessaging.k;
                            synchronized (FirebaseMessaging.class) {
                                firebaseMessaging = FirebaseMessaging.getInstance(C1678Qd0.b());
                            }
                            firebaseMessaging.getClass();
                            C2272Vv2 c2272Vv2 = new C2272Vv2();
                            firebaseMessaging.f.execute(new RunnableC6485o60(i, firebaseMessaging, c2272Vv2));
                            C8795wi3 c8795wi3 = c2272Vv2.a;
                            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                            ExecutorC8203uX executorC8203uX2 = executorC8203uX instanceof AbstractC4621h80 ? executorC8203uX : null;
                            if (executorC8203uX2 == null || (executorC5115j00 = executorC8203uX2.v0()) == null) {
                                executorC5115j00 = new ExecutorC5115j00(executorC8203uX);
                            }
                            c8795wi3.a(executorC5115j00, new C8379vA(context6));
                            nu1 = c8795wi3;
                        } catch (Throwable th2) {
                            nu1 = new NU1(th2);
                        }
                        Throwable thA = OU1.a(nu1);
                        if (thA != null) {
                            File file = AbstractC3806e6.a;
                            AbstractC1258Mc0.m("PUSH token fetch not started (connect): ", thA);
                        }
                    }
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7701se1 c7701se1 = C7701se1.a;
                EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.i6.O.getValue();
                if (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) {
                    Context context7 = this.Q;
                    if (!C1799Rh1.A(context7) && (intentRegisterReceiver = context7.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
                        int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", 100);
                        int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
                        boolean z6 = intExtra3 == 2 || intExtra3 == 5;
                        double intExtra4 = ((double) intentRegisterReceiver.getIntExtra("temperature", 0)) / 10.0d;
                        if ((z6 || intExtra < 0 || intExtra2 <= 0 || (intExtra * 100) / intExtra2 >= 30) && intExtra4 < 40.0d) {
                            PowerManager powerManager = (PowerManager) context7.getSystemService("power");
                            if ((!powerManager.isPowerSaveMode() || z6) && (Build.VERSION.SDK_INT < 29 || powerManager.getCurrentThermalStatus() < 2)) {
                                z3 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z3);
            case 20:
                return R63.a(this.Q);
            case 21:
                return C4545gr1.a(C4545gr1.a, this.Q);
            case 22:
                C4545gr1 c4545gr1 = C4545gr1.a;
                String str = "0";
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    nu2 = runningAppProcessInfo.importance <= 100 ? "1" : "0";
                } catch (Throwable th3) {
                    nu2 = new NU1(th3);
                }
                boolean z7 = nu2 instanceof NU1;
                String str2 = "-";
                Object obj = nu2;
                if (z7) {
                    obj = "-";
                }
                String str3 = (String) obj;
                Object systemService = this.Q.getSystemService("power");
                PowerManager powerManager2 = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager2 != null) {
                    try {
                        if (powerManager2.isInteractive()) {
                            str = "1";
                        }
                    } catch (Throwable th4) {
                        nu3 = new NU1(th4);
                    }
                }
                nu3 = str;
                boolean z8 = nu3 instanceof NU1;
                Object obj2 = nu3;
                if (z8) {
                    obj2 = "-";
                }
                String str4 = (String) obj2;
                try {
                    if (Build.VERSION.SDK_INT < 29) {
                        nu4 = "-1";
                    } else if (powerManager2 != null) {
                        String string = Integer.valueOf(powerManager2.getCurrentThermalStatus()).toString();
                        nu4 = string;
                        if (string == null) {
                            nu4 = "-";
                        }
                    } else {
                        nu4 = "-";
                    }
                } catch (Throwable th5) {
                    nu4 = new NU1(th5);
                }
                Object obj3 = str2;
                if (!(nu4 instanceof NU1)) {
                    obj3 = nu4;
                }
                StringBuilder sbN = AbstractC0094Ax.n("fg=", str3, " screen=", str4, " thermal=");
                sbN.append((String) obj3);
                return sbN.toString();
            case 23:
                Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                Context context8 = this.Q;
                if (!AbstractC6761p73.d(context8, intent)) {
                    AbstractC6761p73.a(context8);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC6761p73.e(this.Q);
                return UG2.a;
            case 25:
                C5582kj0 c5582kj0 = C5582kj0.a;
                C5582kj0.f(this.Q, C3169bi0.V);
                return UG2.a;
            case 26:
                Context context9 = this.Q;
                try {
                    context9.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context9.getPackageName(), null)).addFlags(268435456));
                    break;
                } catch (Throwable unused6) {
                }
                return UG2.a;
            case 27:
                C3669db0 c3669db0 = AbstractC6078mb0.a;
                AbstractC6078mb0.d(this.Q);
                return UG2.a;
            case 28:
                AbstractC3702dh3.b(this.Q, "https://aistudio.google.com/apikey");
                return UG2.a;
            default:
                AbstractC6761p73.a(this.Q);
                return UG2.a;
        }
    }
}
