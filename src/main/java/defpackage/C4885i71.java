package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;

/* JADX INFO: renamed from: i71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4885i71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4885i71(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4885i71 c4885i71 = (C4885i71) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4885i71.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4885i71(interfaceC4174fU, this.S, this.T);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065 A[Catch: all -> 0x00f0, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:21:0x0049, B:24:0x0065), top: B:28:0x0049 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Context applicationContext;
        SharedPreferences sharedPreferences;
        long jCurrentTimeMillis;
        Gg3.i(obj);
        String str = this.T;
        int iHashCode = str.hashCode();
        if (iHashCode != -1824412521) {
            if (iHashCode != 73114979) {
                if (iHashCode == 213893897 && str.equals("phone_language")) {
                    i = R.string.system_ears_notice_phone_language;
                    applicationContext = this.S.getApplicationContext();
                    try {
                        sharedPreferences = applicationContext.getSharedPreferences("maya_agentic_ears_notice", 0);
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - sharedPreferences.getLong(str, 0L) >= 86400000) {
                            sharedPreferences.edit().putLong(str, jCurrentTimeMillis).apply();
                            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                            notificationManager.createNotificationChannel(new NotificationChannel("maya_setup_ears", AbstractC8765wc3.h(applicationContext, R.string.system_channel_setup, new Object[0]), 3));
                            PendingIntent activity = PendingIntent.getActivity(applicationContext, 7313, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
                            String strH = AbstractC8765wc3.h(applicationContext, i, new Object[0]);
                            C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_setup_ears");
                            c0892Io1.B.icon = android.R.drawable.ic_dialog_info;
                            c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_ears_notice_title, new Object[0]));
                            c0892Io1.f = C0892Io1.c(strH);
                            C0684Go1 c0684Go1 = new C0684Go1();
                            c0684Go1.P = C0892Io1.c(strH);
                            c0892Io1.e(c0684Go1);
                            c0892Io1.d(8, true);
                            c0892Io1.d(16, true);
                            c0892Io1.g = activity;
                            notificationManager.notify(7313, c0892Io1.b());
                        }
                    } catch (Throwable unused) {
                    }
                }
            } else if (str.equals("deepgram_key")) {
                i = R.string.system_ears_notice_deepgram_key;
                applicationContext = this.S.getApplicationContext();
                sharedPreferences = applicationContext.getSharedPreferences("maya_agentic_ears_notice", 0);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - sharedPreferences.getLong(str, 0L) >= 86400000) {
                    sharedPreferences.edit().putLong(str, jCurrentTimeMillis).apply();
                    NotificationManager notificationManager2 = (NotificationManager) applicationContext.getSystemService("notification");
                    notificationManager2.createNotificationChannel(new NotificationChannel("maya_setup_ears", AbstractC8765wc3.h(applicationContext, R.string.system_channel_setup, new Object[0]), 3));
                    PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7313, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
                    String strH2 = AbstractC8765wc3.h(applicationContext, i, new Object[0]);
                    C0892Io1 c0892Io2 = new C0892Io1(applicationContext, "maya_setup_ears");
                    c0892Io2.B.icon = android.R.drawable.ic_dialog_info;
                    c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_ears_notice_title, new Object[0]));
                    c0892Io2.f = C0892Io1.c(strH2);
                    C0684Go1 c0684Go2 = new C0684Go1();
                    c0684Go2.P = C0892Io1.c(strH2);
                    c0892Io2.e(c0684Go2);
                    c0892Io2.d(8, true);
                    c0892Io2.d(16, true);
                    c0892Io2.g = activity2;
                    notificationManager2.notify(7313, c0892Io2.b());
                }
            }
        } else if (str.equals("phone_deaf")) {
            i = R.string.system_ears_notice_phone_deaf;
            applicationContext = this.S.getApplicationContext();
            sharedPreferences = applicationContext.getSharedPreferences("maya_agentic_ears_notice", 0);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - sharedPreferences.getLong(str, 0L) >= 86400000) {
                sharedPreferences.edit().putLong(str, jCurrentTimeMillis).apply();
                NotificationManager notificationManager3 = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager3.createNotificationChannel(new NotificationChannel("maya_setup_ears", AbstractC8765wc3.h(applicationContext, R.string.system_channel_setup, new Object[0]), 3));
                PendingIntent activity3 = PendingIntent.getActivity(applicationContext, 7313, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
                String strH3 = AbstractC8765wc3.h(applicationContext, i, new Object[0]);
                C0892Io1 c0892Io3 = new C0892Io1(applicationContext, "maya_setup_ears");
                c0892Io3.B.icon = android.R.drawable.ic_dialog_info;
                c0892Io3.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_ears_notice_title, new Object[0]));
                c0892Io3.f = C0892Io1.c(strH3);
                C0684Go1 c0684Go3 = new C0684Go1();
                c0684Go3.P = C0892Io1.c(strH3);
                c0892Io3.e(c0684Go3);
                c0892Io3.d(8, true);
                c0892Io3.d(16, true);
                c0892Io3.g = activity3;
                notificationManager3.notify(7313, c0892Io3.b());
            }
        }
        return UG2.a;
    }
}
