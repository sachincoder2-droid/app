package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: renamed from: Am0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0051Am0 extends C0155Bm0 {
    public static final Object c = new Object();
    public static final C0051Am0 d = new C0051Am0();

    public static AlertDialog e(Context context, int i, XY2 xy2, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(HY2.b(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = context.getResources();
        if (i == 1) {
            string = resources.getString(com.getmaya.android.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.getmaya.android.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.getmaya.android.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, xy2);
        }
        String strC = HY2.c(context, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC9437z70 dialogFragmentC9437z70 = new DialogFragmentC9437z70();
        Je3.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC9437z70.O = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC9437z70.P = onCancelListener;
        }
        dialogFragmentC9437z70.show(fragmentManager, str);
    }

    public final void d(Activity activity, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i, new PY2(super.b(i, activity, "d"), activity), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        new IllegalArgumentException();
        if (i == 18) {
            new RY2(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strE = i == 6 ? HY2.e(context, "common_google_play_services_resolution_required_title") : HY2.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.getmaya.android.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? HY2.d(context, "common_google_play_services_resolution_required_text", HY2.a(context)) : HY2.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        Je3.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C0892Io1 c0892Io1 = new C0892Io1(context, null);
        c0892Io1.s = true;
        c0892Io1.d(16, true);
        c0892Io1.e = C0892Io1.c(strE);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(strD);
        c0892Io1.e(c0684Go1);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC3518d13.b == null) {
            AbstractC3518d13.b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC3518d13.b.booleanValue()) {
            c0892Io1.B.icon = context.getApplicationInfo().icon;
            c0892Io1.k = 2;
            if (AbstractC3518d13.c(context)) {
                c0892Io1.a(com.getmaya.android.R.drawable.common_full_open_on_phone, resources.getString(com.getmaya.android.R.string.common_open_on_phone), pendingIntent);
            } else {
                c0892Io1.g = pendingIntent;
            }
        } else {
            c0892Io1.B.icon = R.drawable.stat_sys_warning;
            c0892Io1.B.tickerText = C0892Io1.c(resources.getString(com.getmaya.android.R.string.common_google_play_services_notification_ticker));
            c0892Io1.B.when = System.currentTimeMillis();
            c0892Io1.g = pendingIntent;
            c0892Io1.f = C0892Io1.c(strD);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.getmaya.android.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        c0892Io1.y = "com.google.android.gms.availability";
        Notification notificationB = c0892Io1.b();
        if (i == 1 || i == 2 || i == 3) {
            AbstractC0571Fm0.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    public final void h(Activity activity, InterfaceC5753lN0 interfaceC5753lN0, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogE = e(activity, i, new WY2(super.b(i, activity, "d"), interfaceC5753lN0), onCancelListener);
        if (alertDialogE == null) {
            return;
        }
        f(activity, alertDialogE, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
