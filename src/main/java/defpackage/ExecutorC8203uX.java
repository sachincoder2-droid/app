package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: uX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC8203uX extends AbstractC4621h80 implements Executor {
    public static final ExecutorC8203uX P = new ExecutorC8203uX();
    public static final QU Q;

    static {
        XG2 xg2 = XG2.P;
        int i = AbstractC8563vr2.a;
        if (64 >= i) {
            i = 64;
        }
        Q = xg2.v0(AbstractC5957m73.d(i, 0, 0, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        s0(O50.O, runnable);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        Q.s0(pu, runnable);
    }

    @Override // defpackage.QU
    public final void t0(PU pu, Runnable runnable) {
        Q.t0(pu, runnable);
    }

    @Override // defpackage.QU
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.AbstractC4621h80
    public final Executor v0() {
        return this;
    }
}
