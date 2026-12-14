package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2321Wi extends PB2 {
    public static final ReentrantLock h;
    public static final Condition i;
    public static final long j;
    public static final long k;
    public static C2321Wi l;
    public boolean e;
    public C2321Wi f;
    public long g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        i = reentrantLock.newCondition();
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        C2321Wi c2321Wi;
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                if (!(!this.e)) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.e = true;
                if (l == null) {
                    l = new C2321Wi();
                    C2009Ti c2009Ti = new C2009Ti("Okio Watchdog");
                    c2009Ti.setDaemon(true);
                    c2009Ti.start();
                }
                long jNanoTime = System.nanoTime();
                if (j2 != 0 && z) {
                    this.g = Math.min(j2, c() - jNanoTime) + jNanoTime;
                } else if (j2 != 0) {
                    this.g = j2 + jNanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    this.g = c();
                }
                long j3 = this.g - jNanoTime;
                C2321Wi c2321Wi2 = l;
                while (true) {
                    c2321Wi = c2321Wi2.f;
                    if (c2321Wi == null || j3 < c2321Wi.g - jNanoTime) {
                        break;
                        break;
                    }
                    c2321Wi2 = c2321Wi;
                }
                this.f = c2321Wi;
                c2321Wi2.f = this;
                if (c2321Wi2 == l) {
                    i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                return false;
            }
            this.e = false;
            C2321Wi c2321Wi = l;
            while (c2321Wi != null) {
                C2321Wi c2321Wi2 = c2321Wi.f;
                if (c2321Wi2 == this) {
                    c2321Wi.f = this.f;
                    this.f = null;
                    return false;
                }
                c2321Wi = c2321Wi2;
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException k(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void l() {
    }
}
