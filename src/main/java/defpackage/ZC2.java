package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ZC2 implements Runnable {
    public static final Object T = new Object();
    public static Boolean U;
    public static Boolean V;
    public final Context O;
    public final C6385nj P;
    public final PowerManager.WakeLock Q;
    public final XC2 R;
    public final long S;

    public ZC2(XC2 xc2, Context context, C6385nj c6385nj, long j) {
        this.R = xc2;
        this.O = context;
        this.S = j;
        this.P = c6385nj;
        this.Q = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (T) {
            try {
                Boolean bool = V;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                V = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean b(Context context) {
        boolean zBooleanValue;
        synchronized (T) {
            try {
                Boolean bool = U;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                U = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final synchronized boolean c() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.O.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zB;
        XC2 xc2 = this.R;
        Context context = this.O;
        boolean zB2 = b(context);
        PowerManager.WakeLock wakeLock = this.Q;
        if (zB2) {
            wakeLock.acquire(ZR.a);
        }
        try {
            xc2.d(true);
            if (!this.P.e()) {
                xc2.d(false);
            } else {
                if (!a(context) || c()) {
                    if (xc2.e()) {
                        xc2.d(false);
                    } else {
                        xc2.f(this.S);
                    }
                    if (!zB) {
                        return;
                    }
                    try {
                        return;
                    } catch (RuntimeException unused) {
                        return;
                    }
                }
                YC2 yc2 = new YC2();
                yc2.a = this;
                context.registerReceiver(yc2, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
        } catch (IOException e) {
            e.getMessage();
            xc2.d(false);
        } finally {
            if (b(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused2) {
                }
            }
        }
    }
}
