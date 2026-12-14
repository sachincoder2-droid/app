package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public abstract class MW0 {
    public static final C3639dU a = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    /* JADX WARN: Code duplicated, block: B:123:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[LOOP:6: B:81:0x0232->B:129:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x020c  */
    /* JADX WARN: Code duplicated, block: B:79:0x022b A[EDGE_INSN: B:79:0x022b->B:86:0x0248 BREAK  A[LOOP:6: B:81:0x0232->B:129:?]] */
    /* JADX WARN: Code duplicated, block: B:80:0x022e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0238  */
    /* JADX WARN: Code duplicated, block: B:89:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x025b  */
    public static void a(Context context) {
        Object next;
        ArrayList arrayList;
        Long lValueOf;
        Iterator it;
        boolean z;
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        UF0 uf0 = CW0.P;
        String strF = AbstractC0094Ax.f(applicationContext, "maya_marketing", 0, "entitlement", null);
        uf0.getClass();
        Iterator it2 = CW0.U.iterator();
        do {
            C2974b0 c2974b0 = (C2974b0) it2;
            if (!c2974b0.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0.next();
        } while (!AbstractC2894ag3.b(((CW0) next).O, strF));
        CW0 cw0 = (CW0) next;
        if (cw0 == null) {
            cw0 = CW0.UNKNOWN;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 90111, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.CALENDAR_DUE"), 201326592);
        List listO = AbstractC7404rY0.o(applicationContext);
        boolean z2 = !listO.isEmpty();
        CW0 cw1 = CW0.LICENSED;
        if (cw0 == cw1 && z2) {
            b(alarmManager, Math.max(((Number) AbstractC6552oM.I(listO)).longValue(), System.currentTimeMillis() + 15000), broadcast);
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("MARKETING calendar armed, ", listO.size(), " scheduled");
        } else {
            alarmManager.cancel(broadcast);
        }
        PendingIntent broadcast2 = PendingIntent.getBroadcast(applicationContext, 90112, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.DAILY_TRENDS"), 201326592);
        boolean z3 = applicationContext.getApplicationContext().getSharedPreferences(r6, 0).getBoolean("trends_daily", false);
        if (cw0 == cw1 && z3) {
            String strF2 = AbstractC0094Ax.f(applicationContext, r6, 0, "trends_time", "7:30");
            C2632Zh2 c2632Zh2D = Y03.d(strF2 != null ? strF2 : "7:30");
            if (c2632Zh2D == null) {
                c2632Zh2D = new C2632Zh2(7, 30);
            }
            b(alarmManager, C2903ai2.d(c2632Zh2D), broadcast2);
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("MARKETING daily trends armed for ".concat(c2632Zh2D.a()));
        } else {
            alarmManager.cancel(broadcast2);
        }
        PendingIntent broadcast3 = PendingIntent.getBroadcast(applicationContext, 90113, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.FOLLOWUPS_DUE"), 201326592);
        String strF3 = AbstractC0094Ax.f(applicationContext, r6, 0, "followups_upcoming", "");
        List listD0 = AbstractC5868ln2.d0(strF3 != null ? strF3 : "", new char[]{','}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = listD0.iterator();
        while (it3.hasNext()) {
            Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0((String) it3.next()).toString());
            if (lK != null) {
                arrayList2.add(lK);
            }
        }
        List listJ0 = AbstractC6552oM.j0(arrayList2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = applicationContext.getApplicationContext().getSharedPreferences(r6, 0).getLong("followups_announced_at", 0L);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(jCurrentTimeMillis2);
        calendar.set(11, 10);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= jCurrentTimeMillis2) {
            calendar.add(6, 1);
        }
        long timeInMillis = calendar.getTimeInMillis();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listJ0) {
            if (((Number) obj).longValue() > 0) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            lValueOf = null;
        } else if (arrayList3.isEmpty()) {
            arrayList = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((Number) obj2).longValue() > jCurrentTimeMillis) {
                    arrayList.add(obj2);
                }
            }
            lValueOf = (Long) AbstractC6552oM.Y(arrayList);
            if (arrayList3.isEmpty()) {
                z = false;
                break;
            }
            it = arrayList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Number) it.next()).longValue() <= jCurrentTimeMillis) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z && lValueOf != null) {
                lValueOf = Long.valueOf(Math.min(lValueOf.longValue(), timeInMillis));
            } else if (z) {
                lValueOf = Long.valueOf(timeInMillis);
            }
        } else {
            Iterator it4 = arrayList3.iterator();
            while (true) {
                if (it4.hasNext()) {
                    long jLongValue = ((Number) it4.next()).longValue();
                    if (j + 1 <= jLongValue && jLongValue <= jCurrentTimeMillis) {
                        lValueOf = Long.valueOf(jCurrentTimeMillis + 15000);
                    }
                } else {
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        if (((Number) obj2).longValue() > jCurrentTimeMillis) {
                            arrayList.add(obj2);
                        }
                    }
                    lValueOf = (Long) AbstractC6552oM.Y(arrayList);
                    if (arrayList3.isEmpty()) {
                        z = false;
                        break;
                    }
                    it = arrayList3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Number) it.next()).longValue() <= jCurrentTimeMillis) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        if (z) {
                            lValueOf = Long.valueOf(timeInMillis);
                        }
                    } else if (z) {
                        lValueOf = Long.valueOf(timeInMillis);
                    }
                }
            }
        }
        if (lValueOf == null || cw0 != CW0.LICENSED) {
            alarmManager.cancel(broadcast3);
        } else {
            b(alarmManager, lValueOf.longValue(), broadcast3);
        }
        PendingIntent broadcast4 = PendingIntent.getBroadcast(applicationContext, 90114, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.WEEKLY_NUMBERS"), 201326592);
        boolean z4 = applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("weekly_summary", false);
        if (cw0 != CW0.LICENSED || !z4) {
            alarmManager.cancel(broadcast4);
            return;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(jCurrentTimeMillis3);
        calendar2.setFirstDayOfWeek(2);
        calendar2.set(7, 2);
        calendar2.set(11, 9);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        while (calendar2.getTimeInMillis() <= jCurrentTimeMillis3) {
            calendar2.add(6, 7);
        }
        b(alarmManager, calendar2.getTimeInMillis(), broadcast4);
    }

    public static void b(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
            } else {
                alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
            }
        } catch (SecurityException e) {
            alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
            File file = AbstractC3806e6.a;
            PU1.f("MARKETING exact alarm denied: ", e.getMessage());
        }
    }

    public static Object c(Context context, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new KW0(context, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }
}
