package defpackage;

import android.app.Notification;
import android.app.Service;

/* JADX INFO: renamed from: lr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5884lr2 {
    public static void a(Service service, int i, Notification notification, int i2) {
        service.startForeground(i, notification, i2);
    }
}
