package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class OV2 implements ServiceConnection {
    public final Context a;
    public final Intent b;
    public final ScheduledExecutorService c;
    public final ArrayDeque d;
    public MV2 e;
    public boolean f;

    public OV2(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0256Cl1("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = new ArrayDeque();
        this.f = false;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        while (!this.d.isEmpty()) {
            try {
                MV2 mv2 = this.e;
                if (mv2 == null || !mv2.isBinderAlive()) {
                    if (!this.f) {
                        this.f = true;
                        try {
                            C6666om0 c6666om0G = C6666om0.G();
                            Context context = this.a;
                            if (!c6666om0G.c0(context, context.getClass().getName(), this.b, this, 65, null)) {
                                this.f = false;
                                while (true) {
                                    ArrayDeque arrayDeque = this.d;
                                    if (arrayDeque.isEmpty()) {
                                        break;
                                    } else {
                                        ((NV2) arrayDeque.poll()).b.d(null);
                                    }
                                }
                            }
                        } catch (SecurityException unused) {
                        }
                    }
                    return;
                }
                this.e.a((NV2) this.d.poll());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized C8795wi3 b(Intent intent) {
        NV2 nv2;
        nv2 = new NV2(intent);
        ScheduledExecutorService scheduledExecutorService = this.c;
        nv2.b.a.a(scheduledExecutorService, new C8019tp2(scheduledExecutorService.schedule(new RunnableC1963Sw1(nv2, 24), 20L, TimeUnit.SECONDS), 14));
        this.d.add(nv2);
        a();
        return nv2.b.a;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f = false;
            if (iBinder instanceof MV2) {
                this.e = (MV2) iBinder;
                a();
            } else {
                Objects.toString(iBinder);
                while (true) {
                    ArrayDeque arrayDeque = this.d;
                    if (arrayDeque.isEmpty()) {
                        return;
                    } else {
                        ((NV2) arrayDeque.poll()).b.d(null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        a();
    }
}
