package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8061u0 implements InterfaceFutureC7364rO0 {
    public static final boolean R = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger S = Logger.getLogger(AbstractC8061u0.class.getName());
    public static final W73 T;
    public static final Object U;
    public volatile Object O;
    public volatile C6990q0 P;
    public volatile C7793t0 Q;

    static {
        W73 c7525s0;
        try {
            c7525s0 = new C7257r0(AtomicReferenceFieldUpdater.newUpdater(C7793t0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C7793t0.class, C7793t0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8061u0.class, C7793t0.class, "Q"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8061u0.class, C6990q0.class, "P"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8061u0.class, Object.class, "O"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c7525s0 = new C7525s0();
        }
        T = c7525s0;
        if (th != null) {
            S.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        U = new Object();
    }

    public static void d(AbstractC8061u0 abstractC8061u0) {
        C7793t0 c7793t0;
        C6990q0 c6990q0;
        C6990q0 c6990q1;
        C6990q0 c6990q2;
        do {
            c7793t0 = abstractC8061u0.Q;
        } while (!T.c(abstractC8061u0, c7793t0, C7793t0.c));
        while (true) {
            c6990q0 = null;
            if (c7793t0 == null) {
                break;
            }
            Thread thread = c7793t0.a;
            if (thread != null) {
                c7793t0.a = null;
                LockSupport.unpark(thread);
            }
            c7793t0 = c7793t0.b;
        }
        abstractC8061u0.c();
        do {
            c6990q1 = abstractC8061u0.P;
        } while (!T.a(abstractC8061u0, c6990q1, C6990q0.d));
        while (true) {
            c6990q2 = c6990q0;
            c6990q0 = c6990q1;
            if (c6990q0 == null) {
                break;
            }
            c6990q1 = c6990q0.c;
            c6990q0.c = c6990q2;
        }
        while (c6990q2 != null) {
            C6990q0 c6990q3 = c6990q2.c;
            e(c6990q2.a, c6990q2.b);
            c6990q2 = c6990q3;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            S.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof C6454o0) {
            Throwable th = ((C6454o0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C6722p0) {
            throw new ExecutionException(((C6722p0) obj).a);
        }
        if (obj == U) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        C6990q0 c6990q0 = this.P;
        C6990q0 c6990q1 = C6990q0.d;
        if (c6990q0 != c6990q1) {
            C6990q0 c6990q2 = new C6990q0(runnable, executor);
            do {
                c6990q2.c = c6990q0;
                if (T.a(this, c6990q0, c6990q2)) {
                    return;
                } else {
                    c6990q0 = this.P;
                }
            } while (c6990q0 != c6990q1);
        }
        e(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C6454o0 c6454o0;
        Object obj = this.O;
        if (obj != null) {
            return false;
        }
        if (R) {
            c6454o0 = new C6454o0(z, new CancellationException("Future.cancel() was called."));
        } else {
            c6454o0 = z ? C6454o0.c : C6454o0.d;
        }
        if (!T.b(this, obj, c6454o0)) {
            return false;
        }
        d(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.O;
        if (obj != null) {
            return f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C7793t0 c7793t0 = this.Q;
            C7793t0 c7793t1 = C7793t0.c;
            if (c7793t0 != c7793t1) {
                C7793t0 c7793t2 = new C7793t0();
                while (true) {
                    W73 w73 = T;
                    w73.f(c7793t2, c7793t0);
                    if (w73.c(this, c7793t0, c7793t2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(c7793t2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.O;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(c7793t2);
                        break;
                    }
                    c7793t0 = this.Q;
                    if (c7793t0 == c7793t1) {
                    }
                }
            }
            return f(this.O);
        }
        while (nanos > 0) {
            Object obj3 = this.O;
            if (obj3 != null) {
                return f(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbA = AbstractC2868ab2.a(j, "Waited ", " ");
        sbA.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbA.toString();
        if (nanos + 1000 < 0) {
            String strJ = AbstractC3708dj.j(string3, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strJ2 = strJ + jConvert + " " + lowerCase;
                if (z) {
                    strJ2 = AbstractC3708dj.j(strJ2, ",");
                }
                strJ = AbstractC3708dj.j(strJ2, " ");
            }
            if (z) {
                strJ = strJ + nanos2 + " nanoseconds ";
            }
            string3 = AbstractC3708dj.j(strJ, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC3708dj.j(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(NK.g(string3, " for ", string));
    }

    public final void h(C7793t0 c7793t0) {
        c7793t0.a = null;
        while (true) {
            C7793t0 c7793t1 = this.Q;
            if (c7793t1 == C7793t0.c) {
                return;
            }
            C7793t0 c7793t2 = null;
            while (c7793t1 != null) {
                C7793t0 c7793t3 = c7793t1.b;
                if (c7793t1.a != null) {
                    c7793t2 = c7793t1;
                } else if (c7793t2 != null) {
                    c7793t2.b = c7793t3;
                    if (c7793t2.a == null) {
                    }
                } else if (!T.c(this, c7793t1, c7793t3)) {
                }
                c7793t1 = c7793t3;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = U;
        }
        if (!T.b(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.O instanceof C6454o0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.O != null;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!T.b(this, null, new C6722p0(th))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.O instanceof C6454o0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.O;
            if (obj2 != null) {
                return f(obj2);
            }
            C7793t0 c7793t0 = this.Q;
            C7793t0 c7793t1 = C7793t0.c;
            if (c7793t0 != c7793t1) {
                C7793t0 c7793t2 = new C7793t0();
                do {
                    W73 w73 = T;
                    w73.f(c7793t2, c7793t0);
                    if (w73.c(this, c7793t0, c7793t2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.O;
                            } else {
                                h(c7793t2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    c7793t0 = this.Q;
                } while (c7793t0 != c7793t1);
            }
            return f(this.O);
        }
        throw new InterruptedException();
    }
}
