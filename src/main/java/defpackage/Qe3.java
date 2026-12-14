package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class Qe3 implements ServiceConnection {
    public int a = 0;
    public final Messenger b;
    public NY c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ Xh3 f;

    public Qe3(Xh3 xh3) {
        this.f = xh3;
        HandlerC5267jZ2 handlerC5267jZ2 = new HandlerC5267jZ2(Looper.getMainLooper(), new Pc3(this, 0));
        Looper.getMainLooper();
        this.b = new Messenger(handlerC5267jZ2);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized void a(int i, String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i = this.a;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            this.a = 4;
            C6666om0.G().K((Context) this.f.b, this);
            C0098Ay c0098Ay = new C0098Ay(str, securityException);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Sf3) it.next()).c(c0098Ay);
            }
            this.d.clear();
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                ((Sf3) this.e.valueAt(i2)).c(c0098Ay);
            }
            this.e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            this.a = 3;
            C6666om0.G().K((Context) this.f.b, this);
        }
    }

    public final synchronized boolean d(Sf3 sf3) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(sf3);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(sf3);
            ((ScheduledExecutorService) this.f.c).execute(new RunnableC8110u93(this, 0));
            return true;
        }
        this.d.add(sf3);
        if (this.a != 0) {
            throw new IllegalStateException();
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            C6666om0 c6666om0G = C6666om0.G();
            Context context = (Context) this.f.b;
            if (c6666om0G.c0(context, context.getClass().getName(), intent, this, 1, null)) {
                ((ScheduledExecutorService) this.f.c).schedule(new RunnableC8110u93(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ((ScheduledExecutorService) this.f.c).execute(new RunnableC2218Vi0(23, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((ScheduledExecutorService) this.f.c).execute(new RunnableC8110u93(this, 2));
    }
}
