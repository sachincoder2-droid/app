package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: g80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC4353g80 implements Executor {
    public static volatile ExecutorC4353g80 Q;
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ ExecutorC4353g80(Handler handler, int i) {
        this.O = i;
        this.P = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                runnable.getClass();
                Handler handler = (Handler) this.P;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                ((Handler) this.P).post(runnable);
                return;
            default:
                ((ExecutorService) this.P).execute(runnable);
                return;
        }
    }

    public ExecutorC4353g80() {
        this.O = 2;
        this.P = Executors.newFixedThreadPool(2, new ThreadFactoryC7456rj(0));
    }
}
