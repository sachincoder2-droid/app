package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: pg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6910pg3 {
    public static final Object h = new Object();
    public static C6910pg3 i;
    public static HandlerThread j;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile HandlerC5267jZ2 c;
    public final C6666om0 d;
    public final long e;
    public final long f;
    public volatile Executor g;

    public C6910pg3(Context context, Looper looper) {
        Pc3 pc3 = new Pc3(this, 1);
        this.b = context.getApplicationContext();
        HandlerC5267jZ2 handlerC5267jZ2 = new HandlerC5267jZ2(looper, pc3);
        Looper.getMainLooper();
        this.c = handlerC5267jZ2;
        this.d = C6666om0.G();
        this.e = 5000L;
        this.f = 300000L;
        this.g = null;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        C5828le3 c5828le3 = new C5828le3(str, z);
        Je3.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.a) {
            try {
                Le3 le3 = (Le3) this.a.get(c5828le3);
                if (le3 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(c5828le3.toString()));
                }
                if (!le3.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(c5828le3.toString()));
                }
                le3.a.remove(serviceConnection);
                if (le3.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, c5828le3), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(C5828le3 c5828le3, H33 h33, String str) {
        boolean z;
        synchronized (this.a) {
            try {
                Le3 le3 = (Le3) this.a.get(c5828le3);
                Executor executor = this.g;
                if (le3 == null) {
                    le3 = new Le3(this, c5828le3);
                    le3.a.put(h33, h33);
                    le3.a(str, executor);
                    this.a.put(c5828le3, le3);
                } else {
                    this.c.removeMessages(0, c5828le3);
                    if (le3.a.containsKey(h33)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(c5828le3.toString()));
                    }
                    le3.a.put(h33, h33);
                    int i2 = le3.b;
                    if (i2 == 1) {
                        h33.onServiceConnected(le3.f, le3.d);
                    } else if (i2 == 2) {
                        le3.a(str, executor);
                    }
                }
                z = le3.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
