package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: z42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C9424z42 implements InterfaceC8620w42 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(C9424z42.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(C9424z42.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(C9424z42.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(C9424z42.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(C9424z42.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final C8006tm1 b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C9424z42(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Semaphore should have at least 1 permit, but had ", i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(AbstractC6494o8.j("The number of acquired permits should be in 0..", i).toString());
        }
        B42 b42 = new B42(0L, null, 2);
        this.head$volatile = b42;
        this.tail$volatile = b42;
        this._availablePermits$volatile = i - i2;
        this.b = new C8006tm1(this, 25);
    }

    public final Object a(InterfaceC4174fU interfaceC4174fU) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.a;
        } while (andDecrement > i);
        UG2 ug2 = UG2.a;
        if (andDecrement > 0) {
            return ug2;
        }
        C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(interfaceC4174fU));
        try {
            if (!b(c2181UzB)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i) {
                        if (andDecrement2 > 0) {
                            c2181UzB.v(ug2, this.b);
                            break;
                        }
                        if (b(c2181UzB)) {
                            break;
                        }
                    }
                }
            }
            Object objU = c2181UzB.u();
            XU xu = XU.O;
            if (objU != xu) {
                objU = ug2;
            }
            return objU == xu ? objU : ug2;
        } catch (Throwable th) {
            c2181UzB.E();
            throw th;
        }
    }

    public final boolean b(XP2 xp2) {
        Object objI;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        B42 b42 = (B42) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        C8888x42 c8888x42 = C8888x42.W;
        long j = andIncrement / ((long) A42.f);
        loop0: while (true) {
            objI = AbstractC8746wY2.i(b42, j, c8888x42);
            if (!Hh3.e(objI)) {
                B22 b22D = Hh3.d(objI);
                while (true) {
                    B22 b22 = (B22) atomicReferenceFieldUpdater.get(this);
                    if (b22.Q >= b22D.Q) {
                        break loop0;
                    }
                    if (!b22D.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, b22, b22D)) {
                            if (!b22.f()) {
                                break loop0;
                            }
                            b22.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == b22);
                    if (b22D.f()) {
                        b22D.e();
                    }
                }
            } else {
                break;
            }
        }
        B42 b43 = (B42) Hh3.d(objI);
        int i = (int) (andIncrement % ((long) A42.f));
        AtomicReferenceArray atomicReferenceArray = b43.S;
        while (!atomicReferenceArray.compareAndSet(i, null, xp2)) {
            if (atomicReferenceArray.get(i) != null) {
                C2659Zo1 c2659Zo1 = A42.b;
                C2659Zo1 c2659Zo2 = A42.c;
                while (!atomicReferenceArray.compareAndSet(i, c2659Zo1, c2659Zo2)) {
                    if (atomicReferenceArray.get(i) != c2659Zo1) {
                        return false;
                    }
                }
                ((InterfaceC2077Tz) xp2).v(UG2.a, this.b);
                return true;
            }
        }
        xp2.a(b43, i);
        return true;
    }

    public final void c() {
        int i;
        Object objI;
        boolean z;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            B42 b42 = (B42) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j = andIncrement2 / ((long) A42.f);
            C9156y42 c9156y42 = C9156y42.W;
            while (true) {
                objI = AbstractC8746wY2.i(b42, j, c9156y42);
                if (!Hh3.e(objI)) {
                    B22 b22D = Hh3.d(objI);
                    while (true) {
                        B22 b22 = (B22) atomicReferenceFieldUpdater.get(this);
                        if (b22.Q >= b22D.Q) {
                            break;
                        }
                        if (!b22D.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, b22, b22D)) {
                                if (!b22.f()) {
                                    break;
                                }
                                b22.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == b22);
                        if (b22D.f()) {
                            b22D.e();
                        }
                    }
                } else {
                    break;
                }
            }
            B42 b43 = (B42) Hh3.d(objI);
            b43.a();
            z = false;
            if (b43.Q <= j) {
                int i3 = (int) (andIncrement2 % ((long) A42.f));
                C2659Zo1 c2659Zo1 = A42.b;
                AtomicReferenceArray atomicReferenceArray = b43.S;
                Object andSet = atomicReferenceArray.getAndSet(i3, c2659Zo1);
                if (andSet == null) {
                    int i4 = A42.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            C2659Zo1 c2659Zo2 = A42.b;
                            C2659Zo1 c2659Zo3 = A42.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, c2659Zo2, c2659Zo3)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == c2659Zo2);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == A42.c) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != A42.e) {
                    boolean z2 = andSet instanceof InterfaceC2077Tz;
                    UG2 ug2 = UG2.a;
                    if (z2) {
                        InterfaceC2077Tz interfaceC2077Tz = (InterfaceC2077Tz) andSet;
                        C2659Zo1 c2659Zo1T = interfaceC2077Tz.t(ug2, this.b);
                        if (c2659Zo1T != null) {
                            interfaceC2077Tz.J(c2659Zo1T);
                            z = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof I22)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((H22) ((I22) andSet)).h(this, ug2) == 0) {
                            z = true;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (!z);
    }
}
