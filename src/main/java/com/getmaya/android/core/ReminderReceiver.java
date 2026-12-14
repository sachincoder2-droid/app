package com.getmaya.android.core;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AbstractC3672db3;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC7981tg3;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8765wc3;
import defpackage.C0684Go1;
import defpackage.C0892Io1;
import defpackage.C5121j11;
import defpackage.GD0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/ReminderReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class ReminderReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zM;
        String stringExtra = intent.getStringExtra("reminder_text");
        if (stringExtra != null) {
            if (!(!AbstractC8011tn2.o(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                return;
            }
            long longExtra = intent.getLongExtra("reminder_id", System.currentTimeMillis());
            try {
                zM = AbstractC7981tg3.m(longExtra, context);
            } catch (Exception unused) {
                zM = true;
            }
            if (zM) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_reminders", AbstractC8765wc3.h(context, R.string.system_channel_reminders, new Object[0]), 4));
                PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 67108864);
                C0892Io1 c0892Io1 = new C0892Io1(context, "maya_reminders");
                c0892Io1.B.icon = android.R.drawable.ic_popup_reminder;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.system_reminder_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(stringExtra);
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(stringExtra);
                c0892Io1.e(c0684Go1);
                c0892Io1.d(16, true);
                c0892Io1.g = activity;
                AbstractC3672db3.e(context, c0892Io1, "maya_reminders");
                notificationManager.notify((int) (longExtra % ((long) Reader.READ_DONE)), c0892Io1.b());
                try {
                    GD0 gd0 = MayaForegroundService.T5;
                    MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                    if (mayaForegroundService == null) {
                        return;
                    }
                    AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C5121j11(null, mayaForegroundService, stringExtra), 3);
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
