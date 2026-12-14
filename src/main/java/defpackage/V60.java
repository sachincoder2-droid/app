package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class V60 extends Service {
    public final ExecutorService O;
    public MV2 P;
    public final Object Q;
    public int R;
    public int S;

    public V60() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0256Cl1("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.O = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.Q = new Object();
        this.S = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            AbstractC6571oQ2.b(intent);
        }
        synchronized (this.Q) {
            try {
                int i = this.S - 1;
                this.S = i;
                if (i == 0) {
                    stopSelfResult(this.R);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (this.P == null) {
                this.P = new MV2(new LS1(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.P;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.O.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.Q) {
            this.R = i2;
            this.S++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) C5410k52.i().R).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        this.O.execute(new RunnableC3524d3(this, intent2, c2272Vv2, 13));
        C8795wi3 c8795wi3 = c2272Vv2.a;
        if (c8795wi3.h()) {
            a(intent);
            return 2;
        }
        c8795wi3.a(new ExecutorC6112mi(1), new C1445Nx(4, this, intent));
        return 3;
    }
}
