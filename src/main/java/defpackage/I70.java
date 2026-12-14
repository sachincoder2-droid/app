package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I70 extends J70 implements InterfaceC2852aY {
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(I70.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(I70.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater V = AtomicIntegerFieldUpdater.newUpdater(I70.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8 A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #0 {, blocks: (B:85:0x00e4, B:87:0x00e8), top: B:99:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.J70
    public final long A0() {
        Runnable runnable;
        H70 h70;
        G70 g70;
        G70 g70B;
        if (B0()) {
            return 0L;
        }
        H70 h71 = (H70) U.get(this);
        if (h71 != null && C7047qB2.b.get(h71) != 0) {
            long jNanoTime = System.nanoTime();
            do {
                synchronized (h71) {
                    try {
                        G70[] g70Arr = h71.a;
                        G70 g71 = g70Arr != null ? g70Arr[0] : null;
                        if (g71 == null) {
                            g70B = null;
                        } else {
                            g70B = ((jNanoTime - g71.O) > 0L ? 1 : ((jNanoTime - g71.O) == 0L ? 0 : -1)) >= 0 ? E0(g71) : false ? h71.b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (g70B != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (obj instanceof UQ0) {
                    UQ0 uq0 = (UQ0) obj;
                    Object objD = uq0.d();
                    if (objD != UQ0.g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    UQ0 uq0C = uq0.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uq0C) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != E03.b) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C8791wi c8791wi = this.R;
        if (((c8791wi == null || c8791wi.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = T.get(this);
        if (obj2 == null) {
            h70 = (H70) U.get(this);
            if (h70 != null) {
                synchronized (h70) {
                    G70[] g70Arr2 = h70.a;
                    g70 = g70Arr2 != null ? g70Arr2[0] : null;
                }
                if (g70 != null) {
                    return AbstractC9316yf3.c(g70.O - System.nanoTime(), 0L);
                }
            }
        } else if (obj2 instanceof UQ0) {
            long j = UQ0.f.get((UQ0) obj2);
            if (!(((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
            h70 = (H70) U.get(this);
            if (h70 != null) {
                synchronized (h70) {
                    G70[] g70Arr3 = h70.a;
                    if (g70Arr3 != null) {
                    }
                    if (g70 != null) {
                        return AbstractC9316yf3.c(g70.O - System.nanoTime(), 0L);
                    }
                }
            }
        } else if (obj2 != E03.b) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    public void D0(Runnable runnable) {
        if (!E0(runnable)) {
            RunnableC5256jX.W.D0(runnable);
            return;
        }
        Thread threadX0 = x0();
        if (Thread.currentThread() != threadX0) {
            LockSupport.unpark(threadX0);
        }
    }

    public final boolean E0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (V.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof UQ0)) {
                if (obj == E03.b) {
                    return false;
                }
                UQ0 uq0 = new UQ0(8, true);
                uq0.a((Runnable) obj);
                uq0.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uq0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            UQ0 uq1 = (UQ0) obj;
            int iA = uq1.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                UQ0 uq0C = uq1.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uq0C) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean F0() {
        C8791wi c8791wi = this.R;
        if (!(c8791wi != null ? c8791wi.isEmpty() : true)) {
            return false;
        }
        H70 h70 = (H70) U.get(this);
        if (h70 != null && C7047qB2.b.get(h70) != 0) {
            return false;
        }
        Object obj = T.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof UQ0) {
            long j = UQ0.f.get((UQ0) obj);
            if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == E03.b) {
            return true;
        }
        return false;
    }

    public final void G0(long j, G70 g70) {
        int iC;
        Thread threadX0;
        boolean z = V.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
        G70 g71 = null;
        if (z) {
            iC = 1;
        } else {
            H70 h70 = (H70) atomicReferenceFieldUpdater.get(this);
            if (h70 == null) {
                H70 h71 = new H70();
                h71.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, h71) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                h70 = (H70) atomicReferenceFieldUpdater.get(this);
            }
            iC = g70.c(j, h70, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                C0(j, g70);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        H70 h72 = (H70) atomicReferenceFieldUpdater.get(this);
        if (h72 != null) {
            synchronized (h72) {
                G70[] g70Arr = h72.a;
                g71 = g70Arr != null ? g70Arr[0] : null;
            }
        }
        if (g71 != g70 || Thread.currentThread() == (threadX0 = x0())) {
            return;
        }
        LockSupport.unpark(threadX0);
    }

    @Override // defpackage.InterfaceC2852aY
    public InterfaceC8062u00 c0(long j, Runnable runnable, PU pu) {
        return AbstractC5524kX.a.c0(j, runnable, pu);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        D0(runnable);
    }

    @Override // defpackage.J70
    public void shutdown() {
        G70 g70B;
        ThreadLocal threadLocal = AbstractC6511oB2.a;
        AbstractC6511oB2.a.set(null);
        V.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C2659Zo1 c2659Zo1 = E03.b;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c2659Zo1)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof UQ0) {
                ((UQ0) obj).b();
                break;
            } else {
                if (obj == c2659Zo1) {
                    break;
                }
                UQ0 uq0 = new UQ0(8, true);
                uq0.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, uq0)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (A0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            H70 h70 = (H70) U.get(this);
            if (h70 == null) {
                return;
            }
            synchronized (h70) {
                g70B = C7047qB2.b.get(h70) > 0 ? h70.b(0) : null;
            }
            if (g70B == null) {
                return;
            } else {
                C0(jNanoTime, g70B);
            }
        }
    }

    @Override // defpackage.InterfaceC2852aY
    public final void w(long j, C2181Uz c2181Uz) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            E70 e70 = new E70(this, j2 + jNanoTime, c2181Uz);
            G0(jNanoTime, e70);
            AbstractC3697dg3.c(c2181Uz, new C1349Mz(e70, 2));
        }
    }
}
