package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: e52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC3804e52 implements Executor {
    public final Executor P;
    public final ArrayDeque O = new ArrayDeque();
    public final RunnableC5804la Q = new RunnableC5804la(this, 11);
    public int R = 1;
    public long S = 0;

    public ExecutorC3804e52(Executor executor) {
        executor.getClass();
        this.P = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.O) {
            int i = this.R;
            if (i != 4 && i != 3) {
                long j = this.S;
                EX1 ex1 = new EX1(runnable, 2);
                this.O.add(ex1);
                this.R = 2;
                try {
                    this.P.execute(this.Q);
                    if (this.R != 2) {
                        return;
                    }
                    synchronized (this.O) {
                        try {
                            if (this.S == j && this.R == 2) {
                                this.R = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.O) {
                        try {
                            int i2 = this.R;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.O.removeLastOccurrence(ex1)) {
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
            this.O.add(runnable);
        }
    }
}
