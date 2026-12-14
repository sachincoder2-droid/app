package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import java.util.Iterator;

/* JADX INFO: renamed from: vL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8425vL1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC8425vL1(C8693wL1 c8693wL1, C3382cW2 c3382cW2) {
        this.O = 0;
        this.Q = c8693wL1;
        this.R = c3382cW2;
        this.P = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8693wL1 c8693wL1 = (C8693wL1) this.Q;
                C3382cW2 c3382cW2 = (C3382cW2) this.R;
                boolean z = this.P;
                synchronized (c8693wL1.k) {
                    try {
                        Iterator it = c8693wL1.j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC4085f80) it.next()).d(c3382cW2, z);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                Context context = (Context) this.Q;
                C2272Vv2 c2272Vv2 = (C2272Vv2) this.R;
                try {
                    if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                        SharedPreferences.Editor editorEdit = AbstractC4763hf3.c(context).edit();
                        editorEdit.putBoolean("proxy_notification_initialized", true);
                        editorEdit.apply();
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (this.P) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                            notificationManager.setNotificationDelegate(null);
                        }
                    } else {
                        context.getPackageName();
                    }
                    return;
                } finally {
                    c2272Vv2.d(null);
                }
        }
    }

    public /* synthetic */ RunnableC8425vL1(Context context, boolean z, C2272Vv2 c2272Vv2) {
        this.O = 1;
        this.Q = context;
        this.P = z;
        this.R = c2272Vv2;
    }
}
