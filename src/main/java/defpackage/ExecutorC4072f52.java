package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: f52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC4072f52 implements Executor {
    public final /* synthetic */ int O;
    public final Executor P;
    public final Object Q;
    public Object R;
    public final Object S;

    public /* synthetic */ ExecutorC4072f52(Executor executor, C1563Pa1 c1563Pa1, LS1 ls1, C2272Vv2 c2272Vv2) {
        this.O = 1;
        this.P = executor;
        this.Q = c1563Pa1;
        this.R = ls1;
        this.S = c2272Vv2;
    }

    public void a() {
        Runnable runnable = (Runnable) ((ArrayDeque) this.Q).poll();
        this.R = runnable;
        if (runnable != null) {
            this.P.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                synchronized (this.S) {
                    try {
                        ((ArrayDeque) this.Q).add(new RunnableC2218Vi0(10, this, runnable));
                        if (((Runnable) this.R) == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                try {
                    this.P.execute(runnable);
                    return;
                } catch (RuntimeException e) {
                    if (((C8795wi3) ((C1563Pa1) this.Q).P).h()) {
                        ((LS1) this.R).d();
                    } else {
                        ((C2272Vv2) this.S).a(e);
                    }
                    throw e;
                }
        }
    }

    public ExecutorC4072f52(ExecutorService executorService) {
        this.O = 0;
        this.P = executorService;
        this.Q = new ArrayDeque();
        this.S = new Object();
    }
}
