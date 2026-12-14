package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
public final class NM1 {
    public final Context a;
    public PowerManager.WakeLock b;

    public NM1(Context context) {
        this.a = context;
    }

    public final MM1 a() {
        Object nu1;
        Object nu2;
        Object obj;
        PowerManager.WakeLock wakeLock = this.b;
        boolean z = true;
        if (wakeLock != null && wakeLock.isHeld()) {
            return MM1.P;
        }
        Context context = this.a;
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        MM1 mm1 = MM1.R;
        if (powerManager == null) {
            return mm1;
        }
        try {
            Object systemService2 = context.getSystemService("power");
            PowerManager powerManager2 = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
            if (powerManager2 == null || !powerManager2.isWakeLockLevelSupported(32)) {
                z = false;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return MM1.Q;
        }
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(32, "maya:earpiece-proximity");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire();
            this.b = wakeLockNewWakeLock;
            nu2 = MM1.O;
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (OU1.a(nu2) == null) {
            obj = nu2;
        } else {
            this.b = null;
            obj = mm1;
        }
        return (MM1) obj;
    }

    public final void b() {
        Object nu1;
        PowerManager.WakeLock wakeLock = this.b;
        this.b = null;
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        }
        nu1 = UG2.a;
        OU1.a(nu1);
    }
}
