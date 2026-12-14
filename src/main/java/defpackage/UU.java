package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class UU extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(UU.class, "workerCtl$volatile");
    public final C7934tW2 O;
    public final C5766lQ1 P;
    public int Q;
    public long R;
    public long S;
    public int T;
    public boolean U;
    public final /* synthetic */ VU V;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public UU(VU vu, int i) {
        this.V = vu;
        setDaemon(true);
        setContextClassLoader(vu.getClass().getClassLoader());
        this.O = new C7934tW2();
        this.P = new C5766lQ1();
        this.Q = 4;
        this.nextParkedWorker = VU.Y;
        int iNanoTime = (int) System.nanoTime();
        this.T = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final AbstractRunnableC2168Uv2 a(boolean z) {
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2E;
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2E2;
        VU vu;
        long j;
        int i = this.Q;
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = null;
        C7934tW2 c7934tW2 = this.O;
        VU vu2 = this.V;
        if (i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = VU.W;
            do {
                vu = this.V;
                j = atomicLongFieldUpdater.get(vu);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c7934tW2.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7934tW2.b;
                        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv3 = (AbstractRunnableC2168Uv2) atomicReferenceFieldUpdater.get(c7934tW2);
                        if (abstractRunnableC2168Uv3 == null || abstractRunnableC2168Uv3.P.O != 1) {
                            int i2 = C7934tW2.d.get(c7934tW2);
                            int i3 = C7934tW2.c.get(c7934tW2);
                            while (i2 != i3 && C7934tW2.e.get(c7934tW2) != 0) {
                                i3--;
                                AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2C = c7934tW2.c(i3, true);
                                if (abstractRunnableC2168Uv2C != null) {
                                    abstractRunnableC2168Uv2 = abstractRunnableC2168Uv2C;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(c7934tW2, abstractRunnableC2168Uv3, null)) {
                                abstractRunnableC2168Uv2 = abstractRunnableC2168Uv3;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(c7934tW2) == abstractRunnableC2168Uv3);
                    }
                    if (abstractRunnableC2168Uv2 != null) {
                        return abstractRunnableC2168Uv2;
                    }
                    AbstractRunnableC2168Uv2 abstractRunnableC2168Uv4 = (AbstractRunnableC2168Uv2) vu2.T.d();
                    return abstractRunnableC2168Uv4 == null ? i(1) : abstractRunnableC2168Uv4;
                }
            } while (!VU.W.compareAndSet(vu, j, j - 4398046511104L));
            this.Q = 1;
        }
        if (z) {
            boolean z2 = d(vu2.O * 2) == 0;
            if (z2 && (abstractRunnableC2168Uv2E2 = e()) != null) {
                return abstractRunnableC2168Uv2E2;
            }
            c7934tW2.getClass();
            AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2B = (AbstractRunnableC2168Uv2) C7934tW2.b.getAndSet(c7934tW2, null);
            if (abstractRunnableC2168Uv2B == null) {
                abstractRunnableC2168Uv2B = c7934tW2.b();
            }
            if (abstractRunnableC2168Uv2B != null) {
                return abstractRunnableC2168Uv2B;
            }
            if (!z2 && (abstractRunnableC2168Uv2E = e()) != null) {
                return abstractRunnableC2168Uv2E;
            }
        } else {
            AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2E3 = e();
            if (abstractRunnableC2168Uv2E3 != null) {
                return abstractRunnableC2168Uv2E3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.T;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.T = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Reader.READ_DONE) % i;
    }

    public final AbstractRunnableC2168Uv2 e() {
        int iD = d(2);
        VU vu = this.V;
        if (iD == 0) {
            AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = (AbstractRunnableC2168Uv2) vu.S.d();
            return abstractRunnableC2168Uv2 != null ? abstractRunnableC2168Uv2 : (AbstractRunnableC2168Uv2) vu.T.d();
        }
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv3 = (AbstractRunnableC2168Uv2) vu.T.d();
        return abstractRunnableC2168Uv3 != null ? abstractRunnableC2168Uv3 : (AbstractRunnableC2168Uv2) vu.S.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.V.R);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i) {
        int i2 = this.Q;
        boolean z = i2 == 1;
        if (z) {
            VU.W.addAndGet(this.V, 4398046511104L);
        }
        if (i2 != i) {
            this.Q = i;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final AbstractRunnableC2168Uv2 i(int i) {
        int i2;
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2C;
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = VU.W;
        VU vu = this.V;
        int i3 = (int) (atomicLongFieldUpdater.get(vu) & 2097151);
        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2 = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            int i5 = iD + 1;
            if (i5 > i3) {
                i5 = 1;
            }
            UU uu = (UU) vu.U.b(i5);
            if (uu == null || uu == this) {
                i2 = i5;
            } else {
                C7934tW2 c7934tW2 = uu.O;
                if (i != 3) {
                    c7934tW2.getClass();
                    int i6 = C7934tW2.d.get(c7934tW2);
                    int i7 = C7934tW2.c.get(c7934tW2);
                    boolean z = i == 1;
                    while (true) {
                        if (i6 != i7 && (!z || C7934tW2.e.get(c7934tW2) != 0)) {
                            int i8 = i6 + 1;
                            abstractRunnableC2168Uv2C = c7934tW2.c(i6, z);
                            if (abstractRunnableC2168Uv2C != null) {
                                break;
                            }
                            i6 = i8;
                        } else {
                            abstractRunnableC2168Uv2C = abstractRunnableC2168Uv2;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC2168Uv2C = c7934tW2.b();
                }
                C5766lQ1 c5766lQ1 = this.P;
                if (abstractRunnableC2168Uv2C != null) {
                    c5766lQ1.O = abstractRunnableC2168Uv2C;
                    i2 = i5;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7934tW2.b;
                        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv3 = (AbstractRunnableC2168Uv2) atomicReferenceFieldUpdater.get(c7934tW2);
                        if (abstractRunnableC2168Uv3 != null) {
                            if (((abstractRunnableC2168Uv3.P.O == 1 ? 1 : 2) & i) != 0) {
                                AbstractC2960aw2.f.getClass();
                                i2 = i5;
                                long jNanoTime = System.nanoTime() - abstractRunnableC2168Uv3.O;
                                long j2 = AbstractC2960aw2.b;
                                if (jNanoTime < j2) {
                                    j = j2 - jNanoTime;
                                    abstractRunnableC2168Uv2 = null;
                                    break;
                                }
                                while (true) {
                                    abstractRunnableC2168Uv2 = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(c7934tW2, abstractRunnableC2168Uv3, null)) {
                                        c5766lQ1.O = abstractRunnableC2168Uv3;
                                    } else if (atomicReferenceFieldUpdater.get(c7934tW2) != abstractRunnableC2168Uv3) {
                                        i5 = i2;
                                        abstractRunnableC2168Uv2 = null;
                                    }
                                }
                            }
                        }
                        i2 = i5;
                        j = -2;
                        break;
                    }
                    if (j == -1) {
                        AbstractRunnableC2168Uv2 abstractRunnableC2168Uv4 = (AbstractRunnableC2168Uv2) c5766lQ1.O;
                        c5766lQ1.O = abstractRunnableC2168Uv2;
                        return abstractRunnableC2168Uv4;
                    }
                    if (j > 0) {
                        jMin = Math.min(jMin, j);
                    }
                }
                j = -1;
                if (j == -1) {
                    AbstractRunnableC2168Uv2 abstractRunnableC2168Uv5 = (AbstractRunnableC2168Uv2) c5766lQ1.O;
                    c5766lQ1.O = abstractRunnableC2168Uv2;
                    return abstractRunnableC2168Uv5;
                }
                if (j > 0) {
                    jMin = Math.min(jMin, j);
                }
            }
            i4++;
            iD = i2;
            abstractRunnableC2168Uv2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.S = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                VU vu = this.V;
                vu.getClass();
                int i2 = 5;
                if (VU.X.get(vu) != 0 || this.Q == 5) {
                    break loop0;
                }
                AbstractRunnableC2168Uv2 abstractRunnableC2168Uv2A = a(this.U);
                int i3 = 3;
                if (abstractRunnableC2168Uv2A == null) {
                    this.U = false;
                    if (this.S == 0) {
                        Object obj = this.nextParkedWorker;
                        C2659Zo1 c2659Zo1 = VU.Y;
                        if (obj != c2659Zo1) {
                            W.set(this, -1);
                            while (this.nextParkedWorker != VU.Y) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                VU vu2 = this.V;
                                vu2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = VU.X;
                                if (atomicIntegerFieldUpdater2.get(vu2) != 0 || this.Q == i2) {
                                    break;
                                }
                                h(i3);
                                Thread.interrupted();
                                if (this.R == 0) {
                                    this.R = System.nanoTime() + this.V.Q;
                                }
                                LockSupport.parkNanos(this.V.Q);
                                if (System.nanoTime() - this.R >= 0) {
                                    this.R = 0L;
                                    VU vu3 = this.V;
                                    synchronized (vu3.U) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(vu3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = VU.W;
                                                if (((int) (atomicLongFieldUpdater2.get(vu3) & 2097151)) > vu3.O) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i4 = this.indexInArray;
                                                        f(0);
                                                        vu3.m(this, i4, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(vu3) & 2097151);
                                                        if (andDecrement != i4) {
                                                            UU uu = (UU) vu3.U.b(andDecrement);
                                                            vu3.U.c(i4, uu);
                                                            uu.f(i4);
                                                            vu3.m(uu, andDecrement, i4);
                                                        }
                                                        vu3.U.c(andDecrement, null);
                                                        this.Q = 5;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i2 = 5;
                                i3 = 3;
                            }
                        } else {
                            VU vu4 = this.V;
                            vu4.getClass();
                            if (this.nextParkedWorker == c2659Zo1) {
                                do {
                                    atomicLongFieldUpdater = VU.V;
                                    j = atomicLongFieldUpdater.get(vu4);
                                    i = this.indexInArray;
                                    this.nextParkedWorker = vu4.U.b((int) (j & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(vu4, j, ((j + 2097152) & (-2097152)) | ((long) i)));
                            }
                        }
                    } else {
                        if (z) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.S);
                            this.S = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    this.S = 0L;
                    int i5 = abstractRunnableC2168Uv2A.P.O;
                    this.R = 0L;
                    if (this.Q == 3) {
                        this.Q = 2;
                    }
                    VU vu5 = this.V;
                    if (i5 != 0 && h(2) && !vu5.y() && !vu5.w(VU.W.get(vu5))) {
                        vu5.y();
                    }
                    vu5.getClass();
                    try {
                        abstractRunnableC2168Uv2A.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i5 != 0) {
                        VU.W.addAndGet(vu5, -2097152L);
                        if (this.Q == 5) {
                            break;
                        }
                        this.Q = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
