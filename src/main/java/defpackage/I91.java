package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class I91 {
    public static volatile boolean b;
    public static volatile long c;
    public static final I91 a = new I91();
    public static final UM1 d = new UM1(0);
    public static final C3639dU e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    /* JADX WARN: Code duplicated, block: B:138:0x0237  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    public static void a(Context context) {
        int i;
        String string;
        Object nu1;
        Throwable thA;
        ArrayList arrayList;
        C1678Qd0 c1678Qd0;
        int i2;
        char cCharAt;
        Context applicationContext = context.getApplicationContext();
        String string2 = AbstractC5868ln2.s0("maya-ac220").toString();
        String string3 = AbstractC5868ln2.s0("1:620791721053:android:12565d9840ffbdd523f1b4").toString();
        String string4 = AbstractC5868ln2.s0("AIzaSyDlNaAI-qAmlFYs0zTThrAix57xRUoAIl0").toString();
        String string5 = AbstractC5868ln2.s0("620791721053").toString();
        C3348cO0 c3348cO0 = new C3348cO0();
        if (string2.length() == 0) {
            c3348cO0.add("project_id");
        }
        if (string3.length() == 0) {
            c3348cO0.add("app_id");
        }
        if (string4.length() == 0) {
            c3348cO0.add("api_key");
        }
        if (string5.length() == 0) {
            c3348cO0.add("sender_id");
        }
        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
        C3348cO0 c3348cO1 = new C3348cO0();
        if (string2.length() > 0) {
            int length = string2.length();
            if (6 > length || length >= 31 || 'a' > (cCharAt = string2.charAt(0))) {
                c3348cO1.add("project_id");
                break;
            }
            char c2 = '{';
            if (cCharAt >= '{' || AbstractC5868ln2.N(string2) == '-') {
                c3348cO1.add("project_id");
                break;
            }
            int i3 = 0;
            while (i3 < string2.length()) {
                char cCharAt2 = string2.charAt(i3);
                if (('a' > cCharAt2 || cCharAt2 >= c2) && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '-')) {
                    c3348cO1.add("project_id");
                    break;
                } else {
                    i3++;
                    c2 = '{';
                }
            }
        }
        if (string3.length() > 0 && !AbstractC5565kf3.a(string3)) {
            c3348cO1.add("app_id");
        }
        if (string4.length() > 0) {
            if (string4.length() != 39 || string4.charAt(0) != 'A') {
                c3348cO1.add("api_key");
                break;
            }
            for (int i4 = 0; i4 < string4.length(); i4 += i2) {
                char cCharAt3 = string4.charAt(i4);
                if (('a' > cCharAt3 || cCharAt3 >= '{') && ('A' > cCharAt3 || cCharAt3 >= '[')) {
                    if ('0' > cCharAt3 || cCharAt3 >= ':') {
                        if (cCharAt3 != '_' && cCharAt3 != '-') {
                            c3348cO1.add("api_key");
                            break;
                        }
                        i2 = 1;
                    } else {
                        i2 = 1;
                    }
                } else {
                    i2 = 1;
                }
            }
        }
        if (string5.length() > 0) {
            i = 6;
            if (!AbstractC5565kf3.b(6, string5, 20)) {
                c3348cO1.add("sender_id");
            }
        } else {
            i = 6;
        }
        if (AbstractC5565kf3.a(string3) && AbstractC5565kf3.b(i, string5, 20) && !AbstractC2894ag3.b(AbstractC5868ln2.d0(string3, new char[]{':'}, 0, i).get(1), string5)) {
            c3348cO1.add("sender_id_vs_app_id");
        }
        C3348cO0 c3348cO0C2 = AbstractC6820pM.c(c3348cO1);
        boolean z = c3348cO0C.isEmpty() && c3348cO0C2.isEmpty();
        InterfaceC0035Ai0 interfaceC0035Ai0 = AbstractC0190Bv.a;
        AbstractC0190Bv.a = new DV0(applicationContext, 16);
        InterfaceC0035Ai0 interfaceC0035Ai1 = AbstractC7649sS1.a;
        AbstractC7649sS1.a = new DV0(applicationContext, 17);
        AbstractC7649sS1.b = new DV0(applicationContext, 18);
        AbstractC7649sS1.c = C6724p01.j0;
        AbstractC7649sS1.d = C6724p01.k0;
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        if (z) {
            string = "on";
        } else if (c3348cO0C.d() == 4 && c3348cO0C2.isEmpty()) {
            string = "off (not configured)";
        } else {
            StringBuilder sb = new StringBuilder("off");
            if (!c3348cO0C.isEmpty()) {
                sb.append(" missing=");
                sb.append(AbstractC6552oM.Q(c3348cO0C, ",", null, null, null, 62));
            }
            if (!c3348cO0C2.isEmpty()) {
                sb.append(" malformed=");
                sb.append(AbstractC6552oM.Q(c3348cO0C2, ",", null, null, null, 62));
            }
            string = sb.toString();
        }
        c5766lQ1.O = string;
        if (z) {
            try {
                synchronized (C1678Qd0.j) {
                    arrayList = new ArrayList(C1678Qd0.k.values());
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (it.hasNext()) {
                            c1678Qd0 = (C1678Qd0) it.next();
                            c1678Qd0.a();
                        }
                    } while (!AbstractC2894ag3.b(c1678Qd0.b, "[DEFAULT]"));
                    nu1 = Boolean.TRUE;
                    thA = OU1.a(nu1);
                    if (thA != null) {
                        c5766lQ1.O = AbstractC6079mb1.e("off (init failed: ", thA.getClass().getSimpleName(), ")");
                        nu1 = Boolean.FALSE;
                    }
                    b = ((Boolean) nu1).booleanValue();
                }
                C1678Qd0.e(applicationContext, b());
                nu1 = Boolean.TRUE;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            thA = OU1.a(nu1);
            if (thA != null) {
                c5766lQ1.O = AbstractC6079mb1.e("off (init failed: ", thA.getClass().getSimpleName(), ")");
                nu1 = Boolean.FALSE;
            }
            b = ((Boolean) nu1).booleanValue();
        }
        AbstractC5030if3.f(e, null, 0, new H91(applicationContext, b, c5766lQ1, null), 3);
    }

    public static C3149be0 b() {
        String string = AbstractC5868ln2.s0("maya-ac220").toString();
        String string2 = AbstractC5868ln2.s0("1:620791721053:android:12565d9840ffbdd523f1b4").toString();
        Je3.f(string2, "ApplicationId must be set.");
        String string3 = AbstractC5868ln2.s0("AIzaSyDlNaAI-qAmlFYs0zTThrAix57xRUoAIl0").toString();
        Je3.f(string3, "ApiKey must be set.");
        return new C3149be0(string2, string3, AbstractC5868ln2.s0("620791721053").toString(), string);
    }

    public static Long c(String str) {
        Long l;
        UM1 um1 = d;
        synchronized (um1) {
            l = (Long) um1.c.get(str);
        }
        if (l == null) {
            return null;
        }
        return Long.valueOf(AbstractC9316yf3.c(SystemClock.elapsedRealtime() - l.longValue(), 0L));
    }

    public static void d(Context context, String str) {
        try {
            context.getSharedPreferences("maya_push", 0).edit().putString("fcm_token", str).apply();
        } catch (Throwable unused) {
        }
    }

    public static String e(Context context) {
        Object nu1;
        try {
            nu1 = context.getSharedPreferences("maya_push", 0).getString("fcm_token", "");
            if (nu1 == null) {
                nu1 = "";
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }

    public static void f(Context context, String str) {
        Object nu1;
        GD0 gd0 = MayaForegroundService.T5;
        try {
            LT.b(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.RING_PUSH").putExtra("ring_call_id", str));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("SERVICE start refused by OS (ring push): ", thA);
        }
        boolean z = !(nu1 instanceof NU1);
        File file2 = AbstractC3806e6.a;
        if (str.length() == 0) {
            str = "-";
        }
        AbstractC3806e6.c("PUSH wake id=" + ((Object) str) + " service=" + (z ? "started" : "refused"));
        if (z) {
            return;
        }
        BV1.a.e(context);
        NR1 nr1J = NR1.e0.j(context);
        AbstractC5030if3.f(nr1J.e, null, 0, new C6842pR1(null, nr1J, "ring push, no service"), 3);
    }
}
