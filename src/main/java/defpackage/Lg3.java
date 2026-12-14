package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import com.getmaya.android.R;
import com.getmaya.android.ring.RingActionReceiver;
import com.getmaya.android.ring.RingActivity;
import java.security.cert.X509Certificate;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public abstract class Lg3 {
    public static C6986pz0 a;

    public static PendingIntent a(int i, Context context, String str, String str2) {
        return PendingIntent.getBroadcast(context, i, new Intent(context, (Class<?>) RingActionReceiver.class).setAction(str).putExtra("call_id", str2), 201326592);
    }

    public static void b(Context context) {
        NotificationManager notificationManagerD = d(context);
        if (notificationManagerD == null) {
            return;
        }
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_ring", AbstractC8765wc3.h(context, R.string.system_ring_channel, new Object[0]), 4);
            notificationChannel.setDescription(AbstractC8765wc3.h(context, R.string.system_ring_channel_desc, new Object[0]));
            notificationChannel.setSound(RingtoneManager.getDefaultUri(1), new AudioAttributes.Builder().setUsage(6).setContentType(4).build());
            notificationChannel.enableVibration(true);
            notificationChannel.setVibrationPattern(new long[]{0, 900, 700, 900, 700});
            notificationChannel.setLockscreenVisibility(1);
            notificationManagerD.createNotificationChannel(notificationChannel);
            NotificationChannel notificationChannel2 = new NotificationChannel("maya_ring_call", AbstractC8765wc3.h(context, R.string.system_ring_call_channel, new Object[0]), 2);
            notificationChannel2.setSound(null, null);
            notificationManagerD.createNotificationChannel(notificationChannel2);
            notificationManagerD.createNotificationChannel(new NotificationChannel("maya_ring_missed", AbstractC8765wc3.h(context, R.string.system_ring_missed_channel, new Object[0]), 3));
        } catch (Throwable unused) {
        }
    }

    public static String c(Context context, GV1 gv1) {
        switch (gv1 == null ? -1 : JV1.a[gv1.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return null;
            case 0:
            default:
                throw new C6288nN();
            case 1:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_news, new Object[0]);
            case 2:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_question, new Object[0]);
            case 3:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_reminder, new Object[0]);
            case 4:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_job_done, new Object[0]);
            case 5:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_call_back, new Object[0]);
            case 6:
                return AbstractC8765wc3.h(context, R.string.system_ring_kind_customer, new Object[0]);
        }
    }

    public static NotificationManager d(Context context) {
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    public static String e(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }
        return "sha256/" + C7191qj1.B(x509Certificate.getPublicKey().getEncoded()).c("SHA-256").a();
    }

    public static PendingIntent f(int i, Context context, String str, boolean z) {
        int i2 = RingActivity.j0;
        return PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) RingActivity.class).putExtra("ring_call_id", str).putExtra("ring_accept", z).addFlags(805568512), 201326592);
    }

    public static void g(long j, Context context, String str, boolean z) {
        b(context);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_ring_call");
        c0892Io1.B.icon = R.drawable.ic_stat_maya;
        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_ring_ongoing_title, new Object[0]));
        c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, z ? R.string.system_ring_connecting : R.string.system_ring_ongoing_text, new Object[0]));
        c0892Io1.t = "call";
        c0892Io1.d(2, true);
        c0892Io1.C = true;
        c0892Io1.d(8, true);
        c0892Io1.g = f(4, context, str, false);
        c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_ring_end, new Object[0]), a(5, context, "com.getmaya.android.ring.END", str));
        if (!z) {
            c0892Io1.B.when = j;
            c0892Io1.m = true;
            c0892Io1.l = true;
        }
        try {
            NotificationManager notificationManagerD = d(context);
            if (notificationManagerD != null) {
                notificationManagerD.notify(61500002, c0892Io1.b());
            }
        } catch (Throwable unused) {
        }
    }
}
