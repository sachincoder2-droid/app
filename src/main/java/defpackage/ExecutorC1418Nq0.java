package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: Nq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1418Nq0 implements Executor {
    public static volatile ExecutorC1418Nq0 Q;
    public final /* synthetic */ int O;
    public final Object P;

    public ExecutorC1418Nq0(ExecutorService executorService) {
        this.O = 1;
        this.P = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                ((ExecutorService) this.P).execute(runnable);
                break;
            case 1:
                ((Executor) this.P).execute(new EX1(runnable, 0));
                break;
            default:
                ((HandlerC5267jZ2) this.P).post(runnable);
                break;
        }
    }

    public ExecutorC1418Nq0(int i) {
        this.O = i;
        switch (i) {
            case 2:
                HandlerC5267jZ2 handlerC5267jZ2 = new HandlerC5267jZ2(Looper.getMainLooper());
                Looper.getMainLooper();
                this.P = handlerC5267jZ2;
                break;
            default:
                this.P = Executors.newSingleThreadExecutor(new ThreadFactoryC1314Mq0());
                break;
        }
    }
}
