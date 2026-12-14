package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: renamed from: ol0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6662ol0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH);

    public static void a(Context context, C7198ql0 c7198ql0, C6930pl0 c6930pl0) {
        int i;
        Context applicationContext = context.getApplicationContext();
        try {
            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_agentic_plan", AbstractC8765wc3.h(applicationContext, R.string.system_channel_agentic_plan, new Object[0]), 3));
            int iC = AbstractC0094Ax.C(c7198ql0.a);
            if (iC == 0) {
                i = R.string.system_gift_notice_title_two;
            } else if (iC == 1) {
                i = R.string.system_gift_notice_title_tomorrow;
            } else {
                if (iC != 2) {
                    throw new C6288nN();
                }
                i = R.string.system_gift_notice_title_today;
            }
            String strH = AbstractC8765wc3.h(applicationContext, i, new Object[0]);
            String strH2 = AbstractC8765wc3.h(applicationContext, R.string.system_gift_notice_text, a.format(LocalDate.ofEpochDay(c6930pl0.a)), String.valueOf(c6930pl0.c), String.valueOf(c6930pl0.b));
            PendingIntent activity = PendingIntent.getActivity(applicationContext, 7315, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
            PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7316, new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456), 201326592);
            C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_agentic_plan");
            c0892Io1.B.icon = android.R.drawable.ic_dialog_info;
            c0892Io1.e = C0892Io1.c(strH);
            c0892Io1.f = C0892Io1.c(strH2);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(strH2);
            c0892Io1.e(c0684Go1);
            c0892Io1.d(8, true);
            c0892Io1.d(16, true);
            c0892Io1.g = activity;
            c0892Io1.a(0, AbstractC8765wc3.h(applicationContext, R.string.settings_voice_plan_buy, new Object[0]), activity2);
            notificationManager.notify(7315, c0892Io1.b());
        } catch (Throwable unused) {
        }
    }
}
