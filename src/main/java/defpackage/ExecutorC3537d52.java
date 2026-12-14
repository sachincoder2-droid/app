package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: d52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC3537d52 implements Executor {
    public static final Logger T = Logger.getLogger(ExecutorC3537d52.class.getName());
    public final Executor O;
    public final ArrayDeque P = new ArrayDeque();
    public int Q = 1;
    public long R = 0;
    public final RunnableC2218Vi0 S = new RunnableC2218Vi0(this);

    public ExecutorC3537d52(Executor executor) {
        Je3.h(executor);
        this.O = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Je3.h(runnable);
        synchronized (this.P) {
            int i = this.Q;
            if (i != 4 && i != 3) {
                long j = this.R;
                EX1 ex1 = new EX1(runnable, 1);
                this.P.add(ex1);
                this.Q = 2;
                try {
                    this.O.execute(this.S);
                    if (this.Q != 2) {
                        return;
                    }
                    synchronized (this.P) {
                        try {
                            if (this.R == j && this.Q == 2) {
                                this.Q = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.P) {
                        try {
                            int i2 = this.Q;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.P.removeLastOccurrence(ex1)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.P.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.O + "}";
    }
}
