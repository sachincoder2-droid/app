package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ZD0 implements InterfaceFutureC7364rO0 {
    public final C52 O = new C52();

    public ZD0(XD0 xd0) {
        xd0.U(new C2650Zm0(this, 12));
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        this.O.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.O.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.O.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.O.O instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.O.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.O.get(j, timeUnit);
    }
}
