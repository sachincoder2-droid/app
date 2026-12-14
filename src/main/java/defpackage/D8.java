package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: loaded from: classes.dex */
public abstract class D8 {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("Alarms");
    }

    public static void a(Context context, C3382cW2 c3382cW2, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = WM.T;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        WM.c(intent, c3382cW2);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        Ki3 ki3W = Ki3.w();
        c3382cW2.toString();
        ki3W.getClass();
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, C3382cW2 c3382cW2, long j) {
        C6956pr2 c6956pr2Q = workDatabase.q();
        C6420nr2 c6420nr2E = c6956pr2Q.e(c3382cW2);
        if (c6420nr2E != null) {
            int i = c6420nr2E.c;
            a(context, c3382cW2, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            int i2 = WM.T;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            WM.c(intent, c3382cW2);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                C8.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        int iIntValue = ((Number) workDatabase.o(new CallableC4620h8(new LW1(workDatabase, 27), 1))).intValue();
        c6956pr2Q.g(new C6420nr2(c3382cW2.a, c3382cW2.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        int i3 = WM.T;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        WM.c(intent2, c3382cW2);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            C8.a(alarmManager2, 0, j, service2);
        }
    }
}
