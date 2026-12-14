package com.getmaya.android.play;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8746wY2;
import defpackage.C3639dU;
import defpackage.C9473zF1;
import defpackage.F63;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/play/PlayActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class PlayActionReceiver extends BroadcastReceiver {
    public static final C3639dU a = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.play.DECLINE") && (stringExtra = intent.getStringExtra("invite")) != null) {
            if (!(!AbstractC8011tn2.o(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            try {
                Object systemService = applicationContext.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null) {
                    notificationManager.cancel((stringExtra.hashCode() & 1048575) + 61100000);
                }
            } catch (Throwable unused) {
            }
            AbstractC5030if3.f(a, null, 0, new C9473zF1(applicationContext, stringExtra, goAsync(), null), 3);
        }
    }
}
