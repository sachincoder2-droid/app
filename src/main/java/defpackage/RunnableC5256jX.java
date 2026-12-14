package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: jX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC5256jX extends I70 implements Runnable {
    public static final RunnableC5256jX W;
    public static final long X;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        RunnableC5256jX runnableC5256jX = new RunnableC5256jX();
        W = runnableC5256jX;
        runnableC5256jX.y0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        X = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.J70
    public final void C0(long j, G70 g70) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.I70
    public final void D0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.D0(runnable);
    }

    public final synchronized void H0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            I70.T.set(this, null);
            I70.U.set(this, null);
            notifyAll();
        }
    }

    @Override // defpackage.I70, defpackage.InterfaceC2852aY
    public final InterfaceC8062u00 c0(long j, Runnable runnable, PU pu) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return C1407Nn1.O;
        }
        long jNanoTime = System.nanoTime();
        F70 f70 = new F70(j2 + jNanoTime, runnable);
        G0(jNanoTime, f70);
        return f70;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC6511oB2.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    H0();
                    if (F0()) {
                        return;
                    }
                    x0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jA0 = A0();
                    if (jA0 == j) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == j) {
                            j2 = X + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            H0();
                            if (F0()) {
                                return;
                            }
                            x0();
                            return;
                        }
                        jA0 = AbstractC9316yf3.f(jA0, j3);
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jA0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            H0();
                            if (F0()) {
                                return;
                            }
                            x0();
                            return;
                        }
                        LockSupport.parkNanos(this, jA0);
                    }
                    j = Long.MAX_VALUE;
                }
            }
        } catch (Throwable th) {
            _thread = null;
            H0();
            if (!F0()) {
                x0();
            }
            throw th;
        }
    }

    @Override // defpackage.I70, defpackage.J70
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.J70
    public final Thread x0() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(RunnableC5256jX.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }
}
