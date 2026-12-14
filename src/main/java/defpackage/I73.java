package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.tapsend.TapActionReceiver;
import com.getmaya.android.tapsend.TapReceiveActivity;
import com.getmaya.android.tapsend.TapSendActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class I73 {
    public static PendingIntent a(int i, Context context, String str, String str2) {
        Intent intentAddFlags = new Intent(context, (Class<?>) TapReceiveActivity.class).setAction(str).addFlags(805306368);
        if (str2 != null) {
            intentAddFlags.putExtra("tapsend_offer_id", str2);
        }
        return PendingIntent.getActivity(context, i, intentAddFlags, 201326592);
    }

    public static void b(Context context) {
        NotificationManager notificationManagerD = d(context);
        if (notificationManagerD == null) {
            return;
        }
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_tapsend_offer", AbstractC8765wc3.h(context, R.string.system_tapsend_channel_offer, new Object[0]), 4);
            notificationChannel.setDescription(AbstractC8765wc3.h(context, R.string.system_tapsend_channel_offer_desc, new Object[0]));
            notificationManagerD.createNotificationChannel(notificationChannel);
            NotificationChannel notificationChannel2 = new NotificationChannel("maya_tapsend_transfer", AbstractC8765wc3.h(context, R.string.system_tapsend_channel_transfer, new Object[0]), 2);
            notificationChannel2.setDescription(AbstractC8765wc3.h(context, R.string.system_tapsend_channel_transfer_desc, new Object[0]));
            notificationManagerD.createNotificationChannel(notificationChannel2);
        } catch (Throwable unused) {
        }
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static NotificationManager d(Context context) {
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    public static float[] e(float[] fArr) {
        double d = 0.0d;
        for (float f : fArr) {
            d += (double) (f * f);
        }
        double dSqrt = d >= 1.0E-12d ? 1.0d / Math.sqrt(d) : 0.0d;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = (float) (((double) fArr[i]) * dSqrt);
        }
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0157  */
    public static Notification f(Context context, AbstractC6168mv2 abstractC6168mv2, AbstractC8575vu2 abstractC8575vu2) {
        int i;
        String strG;
        boolean z;
        boolean z2;
        int i2;
        C0892Io1 c0892Io1;
        boolean z3;
        b(context);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 62100002, new Intent(context, (Class<?>) TapActionReceiver.class).setAction("com.getmaya.android.tapsend.CANCEL"), 201326592);
        PendingIntent pendingIntentA = (!abstractC6168mv2.a() || abstractC8575vu2.a()) ? a(62100022, context, "com.getmaya.android.tapsend.SHOW", null) : PendingIntent.getActivity(context, 62100032, new Intent(context, (Class<?>) TapSendActivity.class).addFlags(805306368), 201326592);
        String strH = AbstractC8765wc3.h(context, R.string.system_tapsend_title, new Object[0]);
        int i3 = 1000;
        if (!(abstractC8575vu2 instanceof C8039tu2)) {
            i = 0;
            if (abstractC8575vu2 instanceof C8307uu2) {
                strH = AbstractC8765wc3.h(context, R.string.system_tapsend_waiting_sender, new Object[0]);
            } else {
                if (!(abstractC8575vu2 instanceof C7771su2)) {
                    if (abstractC6168mv2 instanceof C5364jv2) {
                        String strH2 = AbstractC8765wc3.h(context, R.string.system_tapsend_sending, new Object[0]);
                        C5364jv2 c5364jv2 = (C5364jv2) abstractC6168mv2;
                        strG = g(context, c5364jv2.a, c5364jv2.b, c5364jv2.c, c5364jv2.d);
                        long j = c5364jv2.d;
                        if (j <= 0) {
                            i2 = 1000;
                            z2 = false;
                        } else {
                            z2 = false;
                            i2 = AbstractC9316yf3.i((int) ((AbstractC9316yf3.c(c5364jv2.c, 0L) * ((long) 1000)) / j), 0, 1000);
                        }
                        z = z2;
                        strH = strH2;
                    } else if (abstractC6168mv2 instanceof C4026ev2) {
                        strH = AbstractC8765wc3.h(context, R.string.system_tapsend_sending, new Object[0]);
                    } else {
                        if (abstractC6168mv2 instanceof C5632kv2) {
                            strH = AbstractC8765wc3.h(context, R.string.system_tapsend_waiting_accept, new Object[0]);
                        }
                        strG = "";
                        z = true;
                        i = 0;
                        i3 = 0;
                    }
                    c0892Io1 = new C0892Io1(context, "maya_tapsend_transfer");
                    c0892Io1.B.icon = R.drawable.ic_stat_maya;
                    c0892Io1.e = C0892Io1.c(strH);
                    c0892Io1.d(2, true);
                    c0892Io1.d(8, true);
                    c0892Io1.C = true;
                    c0892Io1.t = "progress";
                    c0892Io1.p = i3;
                    c0892Io1.q = i;
                    c0892Io1.r = z;
                    c0892Io1.g = pendingIntentA;
                    c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_tapsend_cancel, new Object[0]), broadcast);
                    if (strG.length() > 0) {
                        c0892Io1.f = C0892Io1.c(strG);
                    }
                    AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_transfer");
                    return c0892Io1.b();
                }
                strH = AbstractC8765wc3.h(context, R.string.system_tapsend_preparing, new Object[0]);
            }
            i3 = 0;
            strG = "";
            z = true;
            c0892Io1 = new C0892Io1(context, "maya_tapsend_transfer");
            c0892Io1.B.icon = R.drawable.ic_stat_maya;
            c0892Io1.e = C0892Io1.c(strH);
            c0892Io1.d(2, true);
            c0892Io1.d(8, true);
            c0892Io1.C = true;
            c0892Io1.t = "progress";
            c0892Io1.p = i3;
            c0892Io1.q = i;
            c0892Io1.r = z;
            c0892Io1.g = pendingIntentA;
            c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_tapsend_cancel, new Object[0]), broadcast);
            if (strG.length() > 0) {
                c0892Io1.f = C0892Io1.c(strG);
            }
            AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_transfer");
            return c0892Io1.b();
        }
        String strH3 = AbstractC8765wc3.h(context, R.string.system_tapsend_receiving, new Object[0]);
        C8039tu2 c8039tu2 = (C8039tu2) abstractC8575vu2;
        strG = g(context, c8039tu2.a, c8039tu2.b, c8039tu2.c, c8039tu2.d);
        long j2 = c8039tu2.d;
        if (j2 <= 0) {
            i2 = 1000;
            z3 = false;
        } else {
            z3 = false;
            i2 = AbstractC9316yf3.i((int) ((AbstractC9316yf3.c(c8039tu2.c, 0L) * ((long) 1000)) / j2), 0, 1000);
        }
        strH = strH3;
        z = z3;
        i = i2;
        c0892Io1 = new C0892Io1(context, "maya_tapsend_transfer");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(strH);
        c0892Io1.d(2, true);
        c0892Io1.d(8, true);
        c0892Io1.C = true;
        c0892Io1.t = "progress";
        c0892Io1.p = i3;
        c0892Io1.q = i;
        c0892Io1.r = z;
        c0892Io1.g = pendingIntentA;
        c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_tapsend_cancel, new Object[0]), broadcast);
        if (strG.length() > 0) {
            c0892Io1.f = C0892Io1.c(strG);
        }
        AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_transfer");
        return c0892Io1.b();
    }

    public static String g(Context context, int i, int i2, long j, long j2) {
        int i3 = i + 1;
        if (i3 > i2) {
            i3 = i2;
        }
        return AbstractC8765wc3.h(context, R.string.system_tapsend_progress, String.valueOf(i3), String.valueOf(i2), AbstractC0817Hv2.f(j), AbstractC0817Hv2.f(j2));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final int h(E22 e22, int i) {
        int i2;
        int i3 = i + 1;
        int length = e22.S.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = e22.T[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static void i(Context context, AbstractC8575vu2 abstractC8575vu2) {
        C5911ly1 c5911ly1;
        b(context);
        if (abstractC8575vu2 instanceof C6700ou2) {
            C6700ou2 c6700ou2 = (C6700ou2) abstractC8575vu2;
            int i = c6700ou2.a;
            String strG = AbstractC8765wc3.g(context, R.plurals.system_tapsend_received_title, i, String.valueOf(i));
            LQ1 lq1 = AbstractC0817Hv2.a;
            c5911ly1 = new C5911ly1(strG, AbstractC8765wc3.h(context, R.string.system_tapsend_received_text, AbstractC0817Hv2.f(c6700ou2.b)));
        } else {
            if (!(abstractC8575vu2 instanceof C6968pu2)) {
                return;
            }
            C6968pu2 c6968pu2 = (C6968pu2) abstractC8575vu2;
            C6156ms2 c6156ms2 = C6156ms2.b;
            AbstractC0493Es2 abstractC0493Es2 = c6968pu2.a;
            if (AbstractC2894ag3.b(abstractC0493Es2, c6156ms2) || AbstractC2894ag3.b(abstractC0493Es2, C9639zs2.b)) {
                return;
            }
            String strH = AbstractC8765wc3.h(context, D73.b(abstractC0493Es2), new Object[0]);
            int i2 = c6968pu2.b;
            if (i2 > 0) {
                strH = NK.g(AbstractC8765wc3.h(context, R.string.system_tapsend_partial, String.valueOf(i2), String.valueOf(c6968pu2.c)), " ", strH);
            }
            c5911ly1 = new C5911ly1(AbstractC8765wc3.h(context, R.string.system_tapsend_failed_receive_title, new Object[0]), strH);
        }
        String str = (String) c5911ly1.O;
        String str2 = (String) c5911ly1.P;
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_tapsend_transfer");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(str);
        c0892Io1.f = C0892Io1.c(str2);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(str2);
        c0892Io1.e(c0684Go1);
        c0892Io1.d(16, true);
        c0892Io1.g = a(62100003, context, "com.getmaya.android.tapsend.SHOW", null);
        try {
            NotificationManager notificationManagerD = d(context);
            if (notificationManagerD != null) {
                AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_transfer");
                notificationManagerD.notify(62100003, c0892Io1.b());
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(Context context, AbstractC6168mv2 abstractC6168mv2) {
        C5911ly1 c5911ly1;
        b(context);
        if (abstractC6168mv2 instanceof C4294fv2) {
            C4294fv2 c4294fv2 = (C4294fv2) abstractC6168mv2;
            int i = c4294fv2.a;
            String strG = AbstractC8765wc3.g(context, R.plurals.system_tapsend_sent_title, i, String.valueOf(i));
            LQ1 lq1 = AbstractC0817Hv2.a;
            c5911ly1 = new C5911ly1(strG, AbstractC0817Hv2.f(c4294fv2.b));
        } else {
            if (!(abstractC6168mv2 instanceof C4562gv2)) {
                return;
            }
            C4562gv2 c4562gv2 = (C4562gv2) abstractC6168mv2;
            C6156ms2 c6156ms2 = C6156ms2.b;
            AbstractC0493Es2 abstractC0493Es2 = c4562gv2.a;
            if (AbstractC2894ag3.b(abstractC0493Es2, c6156ms2)) {
                return;
            }
            String strH = AbstractC8765wc3.h(context, D73.c(abstractC0493Es2), new Object[0]);
            int i2 = c4562gv2.b;
            if (i2 > 0) {
                strH = NK.g(AbstractC8765wc3.h(context, R.string.system_tapsend_partial, String.valueOf(i2), String.valueOf(c4562gv2.c)), " ", strH);
            }
            c5911ly1 = new C5911ly1(AbstractC8765wc3.h(context, R.string.system_tapsend_failed_send_title, new Object[0]), strH);
        }
        String str = (String) c5911ly1.O;
        String str2 = (String) c5911ly1.P;
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_tapsend_transfer");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(str);
        c0892Io1.f = C0892Io1.c(str2);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(str2);
        c0892Io1.e(c0684Go1);
        c0892Io1.d(16, true);
        c0892Io1.g = PendingIntent.getActivity(context, 62100033, new Intent(context, (Class<?>) TapSendActivity.class).addFlags(805306368), 201326592);
        try {
            NotificationManager notificationManagerD = d(context);
            if (notificationManagerD != null) {
                AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_transfer");
                notificationManagerD.notify(62100003, c0892Io1.b());
            }
        } catch (Throwable unused) {
        }
    }
}
