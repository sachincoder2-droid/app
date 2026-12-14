package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: sp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableScheduledFutureC7749sp0 implements RunnableScheduledFuture {
    public final AtomicReference O = new AtomicReference(null);
    public final long P;
    public final Callable Q;
    public final C4031ex R;

    public RunnableScheduledFutureC7749sp0(Handler handler, long j, Callable callable) {
        this.P = j;
        this.Q = callable;
        this.R = Kf3.i(new C7398rW2(this, handler, callable));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.R.cancel(z);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.R.P.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.P - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.R.P.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C3229bx c3229bx = (C3229bx) this.O.getAndSet(null);
        if (c3229bx != null) {
            try {
                c3229bx.b(this.Q.call());
            } catch (Exception e) {
                c3229bx.c(e);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.R.P.get(j, timeUnit);
    }
}
