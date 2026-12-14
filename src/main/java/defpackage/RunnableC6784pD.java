package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: pD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC6784pD extends C2010Ti0 implements Runnable {
    public InterfaceC1905Si Q;
    public final LinkedBlockingQueue R = new LinkedBlockingQueue(1);
    public final CountDownLatch S = new CountDownLatch(1);
    public InterfaceFutureC7364rO0 T;
    public volatile InterfaceFutureC7364rO0 U;

    public RunnableC6784pD(InterfaceC1905Si interfaceC1905Si, InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        this.Q = interfaceC1905Si;
        interfaceFutureC7364rO0.getClass();
        this.T = interfaceFutureC7364rO0;
    }

    public static Object c(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // defpackage.C2010Ti0, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.O.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.R.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = this.T;
        if (interfaceFutureC7364rO0 != null) {
            interfaceFutureC7364rO0.cancel(z);
        }
        InterfaceFutureC7364rO0 interfaceFutureC7364rO1 = this.U;
        if (interfaceFutureC7364rO1 != null) {
            interfaceFutureC7364rO1.cancel(z);
        }
        return true;
    }

    @Override // defpackage.C2010Ti0, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (!this.O.isDone()) {
            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = this.T;
            if (interfaceFutureC7364rO0 != null) {
                interfaceFutureC7364rO0.get();
            }
            this.S.await();
            InterfaceFutureC7364rO0 interfaceFutureC7364rO1 = this.U;
            if (interfaceFutureC7364rO1 != null) {
                interfaceFutureC7364rO1.get();
            }
        }
        return this.O.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                try {
                    try {
                        try {
                            InterfaceFutureC7364rO0 interfaceFutureC7364rO0Mo2apply = this.Q.mo2apply(Z03.e(this.T));
                            this.U = interfaceFutureC7364rO0Mo2apply;
                            if (this.O.isCancelled()) {
                                interfaceFutureC7364rO0Mo2apply.cancel(((Boolean) c(this.R)).booleanValue());
                                this.U = null;
                            } else {
                                interfaceFutureC7364rO0Mo2apply.a(new RunnableC2218Vi0((Object) this, (Object) interfaceFutureC7364rO0Mo2apply, false, 3), AbstractC3162bg3.b());
                            }
                        } catch (CancellationException unused) {
                            cancel(false);
                        } catch (ExecutionException e) {
                            Throwable cause = e.getCause();
                            C3229bx c3229bx = this.P;
                            if (c3229bx != null) {
                                c3229bx.c(cause);
                            }
                        }
                    } catch (Error e2) {
                        C3229bx c3229bx2 = this.P;
                        if (c3229bx2 != null) {
                            c3229bx2.c(e2);
                        }
                    }
                } catch (Exception e3) {
                    C3229bx c3229bx3 = this.P;
                    if (c3229bx3 != null) {
                        c3229bx3.c(e3);
                    }
                }
            } finally {
                this.Q = null;
                this.T = null;
                this.S.countDown();
            }
        } catch (UndeclaredThrowableException e4) {
            Throwable cause2 = e4.getCause();
            C3229bx c3229bx4 = this.P;
            if (c3229bx4 != null) {
                c3229bx4.c(cause2);
            }
        }
    }

    @Override // defpackage.C2010Ti0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.O.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = this.T;
            if (interfaceFutureC7364rO0 != null) {
                long jNanoTime = System.nanoTime();
                interfaceFutureC7364rO0.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.S.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - jNanoTime2);
                InterfaceFutureC7364rO0 interfaceFutureC7364rO1 = this.U;
                if (interfaceFutureC7364rO1 != null) {
                    interfaceFutureC7364rO1.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.O.get(j, timeUnit);
    }
}
