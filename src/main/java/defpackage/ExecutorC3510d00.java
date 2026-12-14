package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: d00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC3510d00 implements Executor {
    public static volatile ExecutorC3510d00 P;
    public static final /* synthetic */ ExecutorC3510d00 Q = new ExecutorC3510d00(1);
    public static final /* synthetic */ ExecutorC3510d00 R = new ExecutorC3510d00(2);
    public final /* synthetic */ int O;

    public /* synthetic */ ExecutorC3510d00(int i) {
        this.O = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
