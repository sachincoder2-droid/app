package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.ReminderReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: tg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7981tg3 {
    public static XD0 a() {
        return new XD0(null);
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-1288669095);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1443529744);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C9261yT1.f.o(context);
                c7639sQ.l0(objQ);
            }
            C9261yT1 c9261yT1 = (C9261yT1) objQ;
            Object objI = AbstractC9355yo2.i(1443531574, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == c6536oI) {
                objI = T03.h(c9261yT1.c(), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1443533657, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(c9261yT1.h(), h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1443535786, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h("", h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1443537437, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(null, h53);
                c7639sQ.l0(objI4);
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-630216285, c7639sQ, new C3261c4(interfaceC6123mk1, c9261yT1, interfaceC6123mk3, interfaceC6123mk2, (InterfaceC6123mk1) objI4, 13)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 26);
        }
    }

    public static final void c(C9529zT1 c9529zT1, List list, InterfaceC0035Ai0 interfaceC0035Ai0, C5670l4 c5670l4, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(-1222918477);
        c7639sQ.b0(-944416910);
        String str = c9529zT1.a;
        boolean zG = c7639sQ.g(str);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        H53 h53 = H53.Y;
        if (zG || objQ == obj) {
            objQ = T03.h(c9529zT1.b, h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        c7639sQ.r(false);
        c7639sQ.b0(-944414701);
        boolean zG2 = c7639sQ.g(str);
        Object objQ2 = c7639sQ.Q();
        if (zG2 || objQ2 == obj) {
            objQ2 = T03.h(c9529zT1.c, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(-944412461);
        boolean zG3 = c7639sQ.g(str);
        Object objQ3 = c7639sQ.Q();
        if (zG3 || objQ3 == obj) {
            objQ3 = T03.h(c9529zT1.e, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        LQ1 lq1 = AbstractC7653sT1.a;
        List listE = AbstractC7653sT1.e((String) interfaceC6123mk3.getValue());
        C6986pz0 c6986pz0A = P53.a();
        if (str.length() == 0) {
            i2 = 788182222;
            i3 = R.string.settings_safety_wagroups_editor_new;
        } else {
            i2 = 788271533;
            i3 = R.string.settings_safety_wagroups_editor_edit;
        }
        AbstractC2904ai3.j(c6986pz0A, PU1.c(c7639sQ, i2, i3, c7639sQ, false), null, AbstractC5952m63.i(R.string.settings_safety_wagroups_editor_subtitle, c7639sQ), 0L, null, false, "", ZF2.m(2134399252, c7639sQ, new X4(interfaceC6123mk1, interfaceC6123mk2, list, interfaceC6123mk3, listE, interfaceC0035Ai0, c5670l4, c9529zT1)), c7639sQ, 113246208, 116);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) c9529zT1, (Object) list, interfaceC0035Ai0, (InterfaceC0347Di0) c5670l4, i, 24);
        }
    }

    public static final void d(C9529zT1 c9529zT1, C7038q92 c7038q92, C0761Hh2 c0761Hh2, C7639sQ c7639sQ, int i) {
        C2527Yh1 c2527Yh1;
        c7639sQ.d0(-709142227);
        LQ1 lq1 = AbstractC7653sT1.a;
        List listE = AbstractC7653sT1.e(c9529zT1.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (AbstractC7653sT1.a((String) obj) == null) {
                arrayList.add(obj);
            }
        }
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
        C6536oI c6536oI = AbstractC8255ui.c;
        C1206Lp c1206Lp = C8289uq0.a0;
        MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, mmA);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B);
        Ve3.g(c7639sQ, mp2, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
        MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i4 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, mmA2);
        Ve3.g(c7639sQ, mp2, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
        ZA2 za2N = C6536oI.N();
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(c9529zT1.b, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
        String strJ = AbstractC5952m63.j(c9529zT1.d ? R.string.settings_safety_wagroups_to_target_group : R.string.settings_safety_wagroups_to_target, new Object[]{c9529zT1.c}, c7639sQ);
        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
        c4506gi.a();
        DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
        c7639sQ.r(true);
        Ze3.a(c7038q92, null, false, null, null, QP.c, c7639sQ, ((i >> 3) & 14) | 196608, 30);
        Ze3.a(c0761Hh2, null, false, null, null, QP.d, c7639sQ, ((i >> 6) & 14) | 196608, 30);
        c7639sQ.r(true);
        c7639sQ.b0(-200503109);
        if (!arrayList.isEmpty()) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 8));
            c2527Yh1 = c2527Yh2;
            AbstractC3956ef0.a(null, AbstractC8255ui.g(6), null, 0, 0, null, ZF2.m(-11828617, c7639sQ, new C6947pp1(2, arrayList)), c7639sQ, 1572912, 61);
        } else {
            c2527Yh1 = c2527Yh2;
        }
        c7639sQ.r(false);
        c7639sQ.b0(-200489632);
        long j = c9529zT1.g;
        if (j > 0) {
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
            String strJ2 = AbstractC5952m63.j(R.string.settings_safety_wagroups_last_sent, new Object[]{NK.e(j, new SimpleDateFormat("dd MMM, hh:mm a", Locale.ENGLISH))}, c7639sQ);
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
            Map map = c9529zT1.f;
            if (!map.isEmpty()) {
                String strQ = AbstractC6552oM.Q(map.entrySet(), "  ", null, null, C5779lT2.V, 30);
                ZA2 za2R2 = C6536oI.R();
                c4506gi.a();
                DA2.b(strQ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ, 0, 0, 65530);
            }
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, false, true);
        if (bo1G != null) {
            bo1G.d = new BR2(i, 1, c7038q92, c9529zT1, c0761Hh2);
        }
    }

    public static final void e(PU pu, CancellationException cancellationException) {
        SD0 sd0 = (SD0) pu.N(Rg3.X);
        if (sd0 != null) {
            sd0.g(cancellationException);
        }
    }

    public static final Object f(SD0 sd0, InterfaceC4174fU interfaceC4174fU) {
        sd0.g(null);
        Object objO = sd0.O(interfaceC4174fU);
        return objO == XU.O ? objO : UG2.a;
    }

    public static final void g(PU pu) {
        SD0 sd0 = (SD0) pu.N(Rg3.X);
        if (sd0 != null && !sd0.c()) {
            throw sd0.V();
        }
    }

    public static String h(int i, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i2 = 0;
        while (true) {
            char c = '-';
            if (i2 >= lowerCase.length()) {
                break;
            }
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt)) {
                c = cCharAt;
            }
            arrayList.add(Character.valueOf(c));
            i2++;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6552oM.Q(arrayList, "", null, null, null, 62), new char[]{'-'}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strP0 = AbstractC5868ln2.p0(40, AbstractC6552oM.Q(arrayList2, "-", null, null, null, 62));
        if (strP0.length() == 0) {
            strP0 = "carousel";
        }
        return AbstractC6494o8.k(strP0, i + 1, "-");
    }

    public static final SD0 i(PU pu) {
        SD0 sd0 = (SD0) pu.N(Rg3.X);
        if (sd0 != null) {
            return sd0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + pu).toString());
    }

    public static String j(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        return (string.length() == 0 || AbstractC8011tn2.u(string, "@", false)) ? string : "@".concat(string);
    }

    public static InterfaceC8062u00 k(SD0 sd0, boolean z, AbstractC2773aE0 abstractC2773aE0, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        if (sd0 instanceof C5181jE0) {
            return ((C5181jE0) sd0).d0(z, z2, abstractC2773aE0);
        }
        return sd0.y(z, z2, new C3663da(1, abstractC2773aE0, InterfaceC7584sC0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 8));
    }

    public static final boolean l(PU pu) {
        SD0 sd0 = (SD0) pu.N(Rg3.X);
        if (sd0 != null) {
            return sd0.c();
        }
        return true;
    }

    public static boolean m(long j, Context context) {
        Long lValueOf;
        Object next;
        C8453vS1 c8453vS1;
        MH1 mh1I = MH1.h.i(context);
        synchronized (mh1I.c) {
            try {
                Iterator it = mh1I.f().iterator();
                do {
                    lValueOf = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C8453vS1) next).a != j);
                c8453vS1 = (C8453vS1) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c8453vS1 == null) {
            return true;
        }
        int i = 0;
        if (c8453vS1.d) {
            return false;
        }
        if (c8453vS1.e <= 0) {
            synchronized (mh1I.c) {
                List listF = mh1I.f();
                Iterator it2 = listF.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((C8453vS1) it2.next()).a == j) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    listF.set(i, C8453vS1.a((C8453vS1) listF.get(i), 0L, 0L, true, 23));
                    mh1I.j(listF);
                }
            }
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = c8453vS1.c;
        long j3 = c8453vS1.e;
        long jMax = Math.max(jCurrentTimeMillis, j2);
        if (j2 > 0) {
            if (j3 > 0) {
                long j4 = j3 * 60000;
                lValueOf = j2 > jMax ? Long.valueOf(j2) : Long.valueOf(((((jMax - j2) / j4) + 1) * j4) + j2);
            } else if (j2 > jMax) {
                lValueOf = Long.valueOf(j2);
            } else if (jMax - j2 <= 43200000) {
                lValueOf = Long.valueOf(jMax);
            }
        }
        if (lValueOf == null) {
            return true;
        }
        long jLongValue = lValueOf.longValue();
        mh1I.i(j, jLongValue);
        o(context, c8453vS1, jLongValue);
        return true;
    }

    public static void n(Context context) {
        MH1 mh1I = MH1.h.i(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C8453vS1 c8453vS1 : mh1I.h()) {
            long j = c8453vS1.c;
            if (j > 0) {
                long j2 = c8453vS1.e;
                Long lValueOf = null;
                if (j > 0) {
                    if (j2 > 0) {
                        long j3 = 60000 * j2;
                        lValueOf = j > jCurrentTimeMillis ? Long.valueOf(j) : Long.valueOf(((((jCurrentTimeMillis - j) / j3) + 1) * j3) + j);
                    } else if (j > jCurrentTimeMillis) {
                        lValueOf = Long.valueOf(j);
                    } else if (jCurrentTimeMillis - j <= 43200000) {
                        lValueOf = Long.valueOf(jCurrentTimeMillis);
                    }
                }
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    if (j2 > 0 && jLongValue != c8453vS1.c) {
                        mh1I.i(c8453vS1.a, jLongValue);
                    }
                    o(context, c8453vS1, jLongValue);
                }
            }
        }
    }

    public static void o(Context context, C8453vS1 c8453vS1, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent(context, (Class<?>) ReminderReceiver.class);
        intent.putExtra("reminder_text", c8453vS1.b);
        long j2 = c8453vS1.a;
        intent.putExtra("reminder_id", j2);
        intent.putExtra("reminder_repeat_minutes", c8453vS1.e);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (j2 % ((long) Reader.READ_DONE)), intent, 201326592);
        try {
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, PendingIntent.getActivity(context, 32, new Intent(context, (Class<?>) MainActivity.class), 201326592)), broadcast);
        } catch (SecurityException | RuntimeException unused) {
            try {
                if (Build.VERSION.SDK_INT < 31 || !alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setAndAllowWhileIdle(0, j, broadcast);
                } else {
                    alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
                }
            } catch (SecurityException unused2) {
                alarmManager.setAndAllowWhileIdle(0, j, broadcast);
            }
        }
    }
}
