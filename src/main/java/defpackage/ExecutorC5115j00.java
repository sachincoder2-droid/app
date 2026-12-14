package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: j00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC5115j00 implements Executor {
    public final QU O;

    public ExecutorC5115j00(QU qu) {
        this.O = qu;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        O50 o50 = O50.O;
        QU qu = this.O;
        if (qu.u0()) {
            qu.s0(o50, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.O.toString();
    }
}
