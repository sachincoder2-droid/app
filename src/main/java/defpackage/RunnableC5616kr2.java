package defpackage;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: renamed from: kr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5616kr2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Notification P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ SystemForegroundService R;

    public RunnableC5616kr2(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.R = systemForegroundService;
        this.O = i;
        this.P = notification;
        this.Q = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = Build.VERSION.SDK_INT;
        int i2 = this.Q;
        Notification notification = this.P;
        int i3 = this.O;
        SystemForegroundService systemForegroundService = this.R;
        if (i >= 31) {
            AbstractC6152mr2.a(systemForegroundService, i3, notification, i2);
        } else if (i >= 29) {
            AbstractC5884lr2.a(systemForegroundService, i3, notification, i2);
        } else {
            systemForegroundService.startForeground(i3, notification);
        }
    }
}
