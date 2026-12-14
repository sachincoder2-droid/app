package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC6112mi implements Executor {
    public final /* synthetic */ int O;

    public /* synthetic */ ExecutorC6112mi(int i) {
        this.O = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.O) {
            case 0:
                C6380ni.d().b.c.execute(runnable);
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
