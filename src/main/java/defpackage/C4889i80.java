package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: i80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4889i80 extends AbstractC4621h80 implements InterfaceC2852aY {
    public final Executor P;

    public C4889i80(Executor executor) {
        Method method;
        this.P = executor;
        Method method2 = IQ.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = IQ.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.InterfaceC2852aY
    public final InterfaceC8062u00 c0(long j, Runnable runnable, PU pu) {
        Executor executor = this.P;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC7981tg3.e(pu, cancellationException);
            }
        }
        return scheduledFutureSchedule != null ? new C7794t00(scheduledFutureSchedule) : RunnableC5256jX.W.c0(j, runnable, pu);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.P;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C4889i80) && ((C4889i80) obj).P == this.P;
    }

    public final int hashCode() {
        return System.identityHashCode(this.P);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        try {
            this.P.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            AbstractC7981tg3.e(pu, cancellationException);
            AbstractC5651l00.b.s0(pu, runnable);
        }
    }

    @Override // defpackage.QU
    public final String toString() {
        return this.P.toString();
    }

    @Override // defpackage.AbstractC4621h80
    public final Executor v0() {
        return this.P;
    }

    @Override // defpackage.InterfaceC2852aY
    public final void w(long j, C2181Uz c2181Uz) {
        Executor executor = this.P;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new RunnableC2218Vi0(8, this, c2181Uz), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC7981tg3.e(c2181Uz.S, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            AbstractC3697dg3.c(c2181Uz, new C1349Mz(scheduledFutureSchedule, 0));
        } else {
            RunnableC5256jX.W.w(j, c2181Uz);
        }
    }
}
