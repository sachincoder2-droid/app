package defpackage;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.core.DrivingOffReceiver;

/* JADX INFO: loaded from: classes.dex */
public abstract class F53 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final int[] b = {15, 200, 18, 105, 194, 15, 116, 53, 89, 25, 81, 152, 65, 228, 141, 55, 185, 217, 236, 71, 199, 9, 89, 176, 83, 215, 104, 250, 59, 33, 201, 170, 199, 2, 214, 211, 180, 251, 221, 85, 145, 230, 156, 179, 94, 209, 214, 153, 218, 247, 35, 176, 63, 137, 238, 15, 153, 249, 209, 85, 224, 234, 36, 56, 205, 61, 69, 139, 7, 95, 177, 188, 132, 10, 110, 157, 240, 40, 68, 148, 68, 74, 44, 62, 172, 252, 51, 49, 59, 39, 157};
    public static final int[] c = new int[0];
    public static C6986pz0 d;

    public static String a(InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() + 32);
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '{') {
                int iK = AbstractC5868ln2.K(str, '}', i, false, 4);
                if (iK < 0 || (str2 = (String) interfaceC0139Bi0.k(str.substring(i + 1, iK))) == null) {
                    return null;
                }
                sb.append(str2);
                i = iK + 1;
            } else {
                sb.append(cCharAt);
                i++;
            }
        }
        return sb.toString();
    }

    public static void b(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            ((NotificationManager) applicationContext.getApplicationContext().getSystemService("notification")).cancel(10);
        } catch (Exception unused) {
        }
        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
        C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_driving");
        c0892Io1.B.icon = R.drawable.ic_menu_directions;
        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_title, new Object[0]));
        c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_text, new Object[0]));
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_text, new Object[0]));
        c0892Io1.e(c0684Go1);
        c0892Io1.k = -1;
        c0892Io1.d(16, true);
        try {
            notificationManager.notify(19, c0892Io1.b());
        } catch (Exception unused2) {
        }
    }

    public static void c(Context context) {
        Rg3 rg3 = C7273r30.c;
        try {
            if (rg3.z(context).a()) {
                Context applicationContext = context.getApplicationContext();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_driving", AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_channel_driving, new Object[0]), 2));
                PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 23, new Intent(applicationContext, (Class<?>) DrivingOffReceiver.class).setAction("com.getmaya.android.DRIVING_OFF"), 201326592);
                C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_driving");
                c0892Io1.B.icon = R.drawable.ic_menu_directions;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_on_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_on_text, new Object[0]));
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_driving_on_text, new Object[0]));
                c0892Io1.e(c0684Go1);
                c0892Io1.k = -1;
                c0892Io1.d(2, true);
                SharedPreferences sharedPreferences = rg3.z(applicationContext).b;
                long jC = 0;
                if (sharedPreferences.getBoolean("on", false)) {
                    long j = sharedPreferences.getLong("since", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    jC = (j <= 0 || j > jCurrentTimeMillis) ? 3600000L : AbstractC9316yf3.c(3600000 - (jCurrentTimeMillis - j), 0L);
                }
                c0892Io1.z = AbstractC9316yf3.c(jC, 1000L);
                c0892Io1.a(R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(applicationContext, com.getmaya.android.R.string.system_notif_action_turn_off, new Object[0]), broadcast);
                notificationManager.notify(10, c0892Io1.b());
            } else {
                ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(10);
            }
        } catch (Exception unused) {
        }
    }
}
