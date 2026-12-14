package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: My, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1345My implements Executor {
    public static final ThreadFactoryC7456rj Q = new ThreadFactoryC7456rj(1);
    public final Object O = new Object();
    public ThreadPoolExecutor P;

    public ExecutorC1345My() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Q);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandlerC1241Ly());
        this.P = threadPoolExecutor;
    }

    public final void a(IN in) {
        ThreadPoolExecutor threadPoolExecutor;
        in.getClass();
        synchronized (this.O) {
            try {
                if (this.P.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Q);
                    threadPoolExecutor2.setRejectedExecutionHandler(new RejectedExecutionHandlerC1241Ly());
                    this.P = threadPoolExecutor2;
                }
                threadPoolExecutor = this.P;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, new LinkedHashSet((ArrayList) in.f).size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.O) {
            this.P.execute(runnable);
        }
    }
}
