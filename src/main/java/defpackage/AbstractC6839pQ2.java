package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: renamed from: pQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6839pQ2 {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("WakeLocks");
    }

    public static final PowerManager.WakeLock a(Context context, String str) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        String strConcat = "WorkManager: ".concat(str);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strConcat);
        synchronized (C7107qQ2.a) {
        }
        return wakeLockNewWakeLock;
    }
}
