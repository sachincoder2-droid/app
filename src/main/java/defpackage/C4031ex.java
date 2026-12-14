package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4031ex implements InterfaceFutureC7364rO0 {
    public final WeakReference O;
    public final C3763dx P = new C3763dx(this);

    public C4031ex(C3229bx c3229bx) {
        this.O = new WeakReference(c3229bx);
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        this.P.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C3229bx c3229bx = (C3229bx) this.O.get();
        boolean zCancel = this.P.cancel(z);
        if (zCancel && c3229bx != null) {
            c3229bx.a = null;
            c3229bx.b = null;
            c3229bx.c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.P.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.P.O instanceof C6454o0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.P.isDone();
    }

    public final String toString() {
        return this.P.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.P.get(j, timeUnit);
    }
}
