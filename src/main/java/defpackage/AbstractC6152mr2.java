package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: renamed from: mr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6152mr2 {
    public static void a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            Ki3 ki3W = Ki3.w();
            int i3 = SystemForegroundService.T;
            ki3W.getClass();
        } catch (SecurityException unused2) {
            Ki3 ki3W2 = Ki3.w();
            int i4 = SystemForegroundService.T;
            ki3W2.getClass();
        }
    }
}
