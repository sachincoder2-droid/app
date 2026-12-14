package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z implements InterfaceFutureC7364rO0 {
    public static final boolean R = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger S = Logger.getLogger(Z.class.getName());
    public static final R73 T;
    public static final Object U;
    public volatile Object O;
    public volatile U P;
    public volatile Y Q;

    static {
        R73 x;
        try {
            x = new V(AtomicReferenceFieldUpdater.newUpdater(Y.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Y.class, Y.class, "b"), AtomicReferenceFieldUpdater.newUpdater(Z.class, Y.class, "Q"), AtomicReferenceFieldUpdater.newUpdater(Z.class, U.class, "P"), AtomicReferenceFieldUpdater.newUpdater(Z.class, Object.class, "O"));
            th = null;
        } catch (Throwable th) {
            th = th;
            x = new X();
        }
        T = x;
        if (th != null) {
            S.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        U = new Object();
    }

    public static void c(Z z) {
        U u;
        U u2;
        U u3 = null;
        while (true) {
            Y y = z.Q;
            if (T.d(z, y, Y.c)) {
                while (y != null) {
                    Thread thread = y.a;
                    if (thread != null) {
                        y.a = null;
                        LockSupport.unpark(thread);
                    }
                    y = y.b;
                }
                do {
                    u = z.P;
                } while (!T.b(z, u, U.d));
                while (true) {
                    u2 = u3;
                    u3 = u;
                    if (u3 == null) {
                        break;
                    }
                    u = u3.c;
                    u3.c = u2;
                }
                while (u2 != null) {
                    u3 = u2.c;
                    Runnable runnable = u2.a;
                    if (runnable instanceof W) {
                        W w = (W) runnable;
                        z = w.O;
                        if (z.O == w) {
                            if (T.c(z, w, f(w.P))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, u2.b);
                    }
                    u2 = u3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            S.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof Q) {
            Throwable th = ((Q) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof T) {
            throw new ExecutionException(((T) obj).a);
        }
        if (obj == U) {
            return null;
        }
        return obj;
    }

    public static Object f(InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        if (interfaceFutureC7364rO0 instanceof Z) {
            Object obj = ((Z) interfaceFutureC7364rO0).O;
            if (!(obj instanceof Q)) {
                return obj;
            }
            Q q = (Q) obj;
            if (q.a) {
                return q.b != null ? new Q(false, (CancellationException) q.b) : Q.d;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC7364rO0.isCancelled();
        if ((!R) && zIsCancelled) {
            return Q.d;
        }
        try {
            Object objG = g(interfaceFutureC7364rO0);
            return objG == null ? U : objG;
        } catch (CancellationException e) {
            if (zIsCancelled) {
                return new Q(false, e);
            }
            return new T(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC7364rO0, e));
        } catch (ExecutionException e2) {
            return new T(e2.getCause());
        } catch (Throwable th) {
            return new T(th);
        }
    }

    public static Object g(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    @Override // defpackage.InterfaceFutureC7364rO0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        U u = this.P;
        U u2 = U.d;
        if (u != u2) {
            U u3 = new U(runnable, executor);
            do {
                u3.c = u;
                if (T.b(this, u, u3)) {
                    return;
                } else {
                    u = this.P;
                }
            } while (u != u2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(objG == this ? "this future" : String.valueOf(objG));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Q q;
        Object obj = this.O;
        if (!(obj == null) && !(obj instanceof W)) {
            return false;
        }
        if (R) {
            q = new Q(z, new CancellationException("Future.cancel() was called."));
        } else {
            q = z ? Q.c : Q.d;
        }
        Z z2 = this;
        boolean z3 = false;
        while (true) {
            if (T.c(z2, obj, q)) {
                c(z2);
                if (!(obj instanceof W)) {
                    return true;
                }
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = ((W) obj).P;
                if (!(interfaceFutureC7364rO0 instanceof Z)) {
                    interfaceFutureC7364rO0.cancel(z);
                    return true;
                }
                z2 = (Z) interfaceFutureC7364rO0;
                obj = z2.O;
                if (!(obj == null) && !(obj instanceof W)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = z2.O;
                if (!(obj instanceof W)) {
                    return z3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8 A[EDGE_INSN: B:56:0x00a8->B:36:0x0074 BREAK  A[LOOP:0: B:21:0x0041->B:86:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0153  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00a8 -> B:36:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Z.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        Object obj = this.O;
        if (obj instanceof W) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = ((W) obj).P;
            return NK.h(sb, interfaceFutureC7364rO0 == this ? "this future" : String.valueOf(interfaceFutureC7364rO0), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(Y y) {
        y.a = null;
        while (true) {
            Y y2 = this.Q;
            if (y2 == Y.c) {
                return;
            }
            Y y3 = null;
            while (y2 != null) {
                Y y4 = y2.b;
                if (y2.a != null) {
                    y3 = y2;
                } else if (y3 != null) {
                    y3.b = y4;
                    if (y3.a == null) {
                    }
                } else if (!T.d(this, y2, y4)) {
                }
                y2 = y4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.O instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.O;
        return (!(obj instanceof W)) & (obj != null);
    }

    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.O instanceof Q) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e) {
                strH = "Exception thrown from implementation: " + e.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strH);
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
            if ((obj2 != null) & (!(obj2 instanceof W))) {
                return e(obj2);
            }
            Y y = this.Q;
            Y y2 = Y.c;
            if (y != y2) {
                Y y3 = new Y();
                do {
                    R73 r73 = T;
                    r73.j(y3, y);
                    if (r73.d(this, y, y3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.O;
                            } else {
                                i(y3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof W))));
                        return e(obj);
                    }
                    y = this.Q;
                } while (y != y2);
            }
            return e(this.O);
        }
        throw new InterruptedException();
    }
}
