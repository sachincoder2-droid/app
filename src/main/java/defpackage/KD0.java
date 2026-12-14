package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class KD0 implements Executor {
    public static volatile KD0 Q;
    public final /* synthetic */ int O;
    public final Object P;

    public KD0() {
        this.O = 0;
        this.P = Executors.newFixedThreadPool(2, new ThreadFactoryC7456rj(3));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                ((ExecutorService) this.P).execute(runnable);
                break;
            default:
                ((C6595oW2) this.P).c.post(runnable);
                break;
        }
    }

    public KD0(C6595oW2 c6595oW2) {
        this.O = 1;
        this.P = c6595oW2;
    }
}
