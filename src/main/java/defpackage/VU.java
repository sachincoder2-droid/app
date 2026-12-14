package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class VU implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater V = AtomicLongFieldUpdater.newUpdater(VU.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater W = AtomicLongFieldUpdater.newUpdater(VU.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater X = AtomicIntegerFieldUpdater.newUpdater(VU.class, "_isTerminated$volatile");
    public static final C2659Zo1 Y = new C2659Zo1("NOT_IN_STACK", 7);
    public final int O;
    public final int P;
    public final long Q;
    public final String R;
    public final C7469rm0 S;
    public final C7469rm0 T;
    public final C4712hU1 U;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public VU(int i, int i2, long j, String str) {
        this.O = i;
        this.P = i2;
        this.Q = j;
        this.R = str;
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Core pool size ", i, " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(AbstractC2951au1.f(j, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.S = new C7469rm0();
        this.T = new C7469rm0();
        this.U = new C4712hU1((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void g(VU vu, Runnable runnable, boolean z, int i) {
        C3731dp c3731dp = AbstractC2960aw2.g;
        if ((i & 4) != 0) {
            z = false;
        }
        vu.d(runnable, c3731dp, z);
    }

    public final int c() {
        synchronized (this.U) {
            try {
                if (X.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = W;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.O) {
                    return 0;
                }
                if (i >= this.P) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.U.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                UU uu = new UU(this, i3);
                this.U.c(i3, uu);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i4 = i2 + 1;
                uu.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2A;
        if (X.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            UU uu = threadCurrentThread instanceof UU ? (UU) threadCurrentThread : null;
            if (uu == null || !AbstractC2894ag3.b(uu.V, this)) {
                uu = null;
            }
            synchronized (this.U) {
                i = (int) (W.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    UU uu2 = (UU) this.U.b(i2);
                    if (uu2 != uu) {
                        while (uu2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(uu2);
                            uu2.join(10000L);
                        }
                        C7934tW2 c7934tW2 = uu2.O;
                        C7469rm0 c7469rm0 = this.T;
                        c7934tW2.getClass();
                        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = (AbstractRunnableC2168Uv2) C7934tW2.b.getAndSet(c7934tW2, null);
                        if (abstractRunnableC2168Uv2 != null) {
                            c7469rm0.a(abstractRunnableC2168Uv2);
                        }
                        while (true) {
                            AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2B = c7934tW2.b();
                            if (abstractRunnableC2168Uv2B == null) {
                                break;
                            } else {
                                c7469rm0.a(abstractRunnableC2168Uv2B);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.T.b();
            this.S.b();
            while (true) {
                if (uu != null) {
                    abstractRunnableC2168Uv2A = uu.a(true);
                    if (abstractRunnableC2168Uv2A == null) {
                        abstractRunnableC2168Uv2A = (AbstractRunnableC2168Uv2) this.S.d();
                        if (abstractRunnableC2168Uv2A == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC2168Uv2A = (AbstractRunnableC2168Uv2) this.S.d();
                    if (abstractRunnableC2168Uv2A == null && (abstractRunnableC2168Uv2A = (AbstractRunnableC2168Uv2) this.T.d()) == null) {
                        break;
                    }
                }
                try {
                    abstractRunnableC2168Uv2A.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (uu != null) {
                uu.h(5);
            }
            V.set(this, 0L);
            W.set(this, 0L);
        }
    }

    public final void d(Runnable runnable, C3731dp c3731dp, boolean z) {
        AbstractRunnableC2168Uv2 c2480Xv2;
        int i;
        AbstractC2960aw2.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC2168Uv2) {
            c2480Xv2 = (AbstractRunnableC2168Uv2) runnable;
            c2480Xv2.O = jNanoTime;
            c2480Xv2.P = c3731dp;
        } else {
            c2480Xv2 = new C2480Xv2(runnable, jNanoTime, c3731dp);
        }
        boolean z2 = false;
        boolean z3 = c2480Xv2.P.O == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = W;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        UU uu = threadCurrentThread instanceof UU ? (UU) threadCurrentThread : null;
        if (uu == null || !AbstractC2894ag3.b(uu.V, this)) {
            uu = null;
        }
        if (uu != null && (i = uu.Q) != 5 && (c2480Xv2.P.O != 0 || i != 2)) {
            uu.U = true;
            C7934tW2 c7934tW2 = uu.O;
            if (z) {
                c2480Xv2 = c7934tW2.a(c2480Xv2);
            } else {
                c7934tW2.getClass();
                AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = (AbstractRunnableC2168Uv2) C7934tW2.b.getAndSet(c7934tW2, c2480Xv2);
                c2480Xv2 = abstractRunnableC2168Uv2 == null ? null : c7934tW2.a(abstractRunnableC2168Uv2);
            }
        }
        if (c2480Xv2 != null) {
            if (!(c2480Xv2.P.O == 1 ? this.T.a(c2480Xv2) : this.S.a(c2480Xv2))) {
                throw new RejectedExecutionException(NK.h(new StringBuilder(), this.R, " was terminated"));
            }
        }
        if (z && uu != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || y() || w(jAddAndGet)) {
                return;
            }
            y();
            return;
        }
        if (z2 || y() || w(atomicLongFieldUpdater.get(this))) {
            return;
        }
        y();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g(this, runnable, false, 6);
    }

    public final void m(UU uu, int i, int i2) {
        while (true) {
            long j = V.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = uu.c();
                    while (true) {
                        if (objC == Y) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        UU uu2 = (UU) objC;
                        int iB = uu2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = uu2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (V.compareAndSet(this, j, ((long) i3) | j2)) {
                    return;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C4712hU1 c4712hU1 = this.U;
        int iA = c4712hU1.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            UU uu = (UU) c4712hU1.b(i6);
            if (uu != null) {
                C7934tW2 c7934tW2 = uu.O;
                c7934tW2.getClass();
                int i7 = C7934tW2.b.get(c7934tW2) != null ? (C7934tW2.c.get(c7934tW2) - C7934tW2.d.get(c7934tW2)) + 1 : C7934tW2.c.get(c7934tW2) - C7934tW2.d.get(c7934tW2);
                int iC = AbstractC0094Ax.C(uu.Q);
                if (iC == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iC == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iC == 2) {
                    i3++;
                } else if (iC == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iC == 4) {
                    i5++;
                }
            }
        }
        long j = W.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.R);
        sb4.append('@');
        sb4.append(WW.f(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.O;
        sb4.append(i8);
        sb4.append(", max = ");
        AbstractC0094Ax.x(sb4, this.P, "}, Worker States {CPU = ", i, ", blocking = ");
        AbstractC0094Ax.x(sb4, i2, ", parked = ", i3, ", dormant = ");
        AbstractC0094Ax.x(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.S.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.T.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean w(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.O;
        if (i < i2) {
            int iC = c();
            if (iC == 1 && i2 > 1) {
                c();
            }
            if (iC > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        C2659Zo1 c2659Zo1;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = V;
            long j = atomicLongFieldUpdater.get(this);
            UU uu = (UU) this.U.b((int) (2097151 & j));
            if (uu == null) {
                uu = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = uu.c();
                while (true) {
                    c2659Zo1 = Y;
                    if (objC == c2659Zo1) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    UU uu2 = (UU) objC;
                    iB = uu2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = uu2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j2 | ((long) iB))) {
                    uu.g(c2659Zo1);
                }
            }
            if (uu == null) {
                return false;
            }
            if (UU.W.compareAndSet(uu, -1, 0)) {
                LockSupport.unpark(uu);
                return true;
            }
        }
    }
}
