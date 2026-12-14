package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Tt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2053Tt implements InterfaceC8659wD {
    public static final /* synthetic */ AtomicLongFieldUpdater R = AtomicLongFieldUpdater.newUpdater(C2053Tt.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater S = AtomicLongFieldUpdater.newUpdater(C2053Tt.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater T = AtomicLongFieldUpdater.newUpdater(C2053Tt.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater U = AtomicLongFieldUpdater.newUpdater(C2053Tt.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(C2053Tt.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(C2053Tt.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(C2053Tt.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(C2053Tt.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Z = AtomicReferenceFieldUpdater.newUpdater(C2053Tt.class, Object.class, "closeHandler$volatile");
    public final int O;
    public final InterfaceC0139Bi0 P;
    public final C3410cd Q;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C2053Tt(int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = i;
        this.P = interfaceC0139Bi0;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Invalid channel capacity: ", i, ", should be >=0").toString());
        }
        MD md = AbstractC2261Vt.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = T.get(this);
        MD md2 = new MD(0L, null, this, 3);
        this.sendSegment$volatile = md2;
        this.receiveSegment$volatile = md2;
        this.bufferEndSegment$volatile = B() ? AbstractC2261Vt.a : md2;
        this.Q = interfaceC0139Bi0 != null ? new C3410cd(this, 1) : null;
        this._closeCause$volatile = AbstractC2261Vt.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object E(C2053Tt c2053Tt, InterfaceC4174fU interfaceC4174fU) {
        C1845Rt c1845Rt;
        Object objF;
        if (interfaceC4174fU instanceof C1845Rt) {
            c1845Rt = (C1845Rt) interfaceC4174fU;
            int i = c1845Rt.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1845Rt.T = i - Integer.MIN_VALUE;
            } else {
                c1845Rt = new C1845Rt(c2053Tt, interfaceC4174fU);
            }
        } else {
            c1845Rt = new C1845Rt(c2053Tt, interfaceC4174fU);
        }
        C1845Rt c1845Rt2 = c1845Rt;
        Object obj = c1845Rt2.R;
        Object obj2 = XU.O;
        int i2 = c1845Rt2.T;
        if (i2 == 0) {
            Gg3.i(obj);
            MD md = (MD) W.get(c2053Tt);
            while (!c2053Tt.z()) {
                long andIncrement = S.getAndIncrement(c2053Tt);
                int i3 = AbstractC2261Vt.b;
                long j = andIncrement / ((long) i3);
                int i4 = (int) (andIncrement % ((long) i3));
                if (md.Q != j) {
                    MD mdM = c2053Tt.m(j, md);
                    if (mdM == null) {
                        continue;
                    } else {
                        md = mdM;
                    }
                }
                Object objJ = c2053Tt.J(md, i4, andIncrement, null);
                if (objJ == AbstractC2261Vt.m) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (objJ == AbstractC2261Vt.o) {
                    if (andIncrement < c2053Tt.w()) {
                        md.a();
                    }
                } else {
                    if (objJ != AbstractC2261Vt.n) {
                        md.a();
                        return objJ;
                    }
                    c1845Rt2.T = 1;
                    objF = c2053Tt.F(md, i4, andIncrement, c1845Rt2);
                    if (objF == obj2) {
                        return obj2;
                    }
                }
            }
            return new JD(c2053Tt.o());
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        objF = ((LD) obj).a;
        return objF;
    }

    public static final MD c(C2053Tt c2053Tt, long j, MD md) {
        Object objI;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        c2053Tt.getClass();
        MD md2 = AbstractC2261Vt.a;
        C2157Ut c2157Ut = C2157Ut.W;
        loop0: while (true) {
            objI = AbstractC8746wY2.i(md, j, c2157Ut);
            if (!Hh3.e(objI)) {
                B22 b22D = Hh3.d(objI);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
                    B22 b22 = (B22) atomicReferenceFieldUpdater.get(c2053Tt);
                    if (b22.Q >= b22D.Q) {
                        break loop0;
                    }
                    if (!b22D.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c2053Tt, b22, b22D)) {
                            if (!b22.f()) {
                                break loop0;
                            }
                            b22.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c2053Tt) == b22);
                    if (b22D.f()) {
                        b22D.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = Hh3.e(objI);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = S;
        if (zE) {
            c2053Tt.u();
            if (md.Q * ((long) AbstractC2261Vt.b) >= atomicLongFieldUpdater2.get(c2053Tt)) {
                return null;
            }
            md.a();
            return null;
        }
        MD md3 = (MD) Hh3.d(objI);
        long j4 = md3.Q;
        if (j4 <= j) {
            return md3;
        }
        long j5 = ((long) AbstractC2261Vt.b) * j4;
        do {
            atomicLongFieldUpdater = R;
            j2 = atomicLongFieldUpdater.get(c2053Tt);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(c2053Tt, j2, j3 + (((long) ((int) (j2 >> 60))) << 60)));
        if (j4 * ((long) AbstractC2261Vt.b) >= atomicLongFieldUpdater2.get(c2053Tt)) {
            return null;
        }
        md3.a();
        return null;
    }

    public static final void d(C2053Tt c2053Tt, Object obj, C2181Uz c2181Uz) {
        C6288nN c6288nNJ;
        InterfaceC0139Bi0 interfaceC0139Bi0 = c2053Tt.P;
        if (interfaceC0139Bi0 != null && (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj, null)) != null) {
            AbstractC6327nW2.d(c2181Uz.S, c6288nNJ);
        }
        c2181Uz.l(new NU1(c2053Tt.v()));
    }

    public static final int e(C2053Tt c2053Tt, MD md, int i, Object obj, long j, Object obj2, boolean z) {
        c2053Tt.getClass();
        md.n(i, obj);
        if (z) {
            return c2053Tt.K(md, i, obj, j, obj2, z);
        }
        Object objL = md.l(i);
        if (objL == null) {
            if (c2053Tt.f(j)) {
                if (md.k(i, null, AbstractC2261Vt.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (md.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof XP2) {
            md.n(i, null);
            if (c2053Tt.H(objL, obj)) {
                md.o(i, AbstractC2261Vt.i);
                return 0;
            }
            C2659Zo1 c2659Zo1 = AbstractC2261Vt.k;
            if (md.T.getAndSet((i * 2) + 1, c2659Zo1) != c2659Zo1) {
                md.m(i, true);
            }
            return 5;
        }
        return c2053Tt.K(md, i, obj, j, obj2, z);
    }

    public static void x(C2053Tt c2053Tt) {
        c2053Tt.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = U;
        if ((atomicLongFieldUpdater.addAndGet(c2053Tt, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c2053Tt) & 4611686018427387904L) != 0) {
            }
        }
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long j = T.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final void C(long j, MD md) {
        MD md2;
        MD md3;
        while (md.Q < j && (md3 = (MD) md.c()) != null) {
            md = md3;
        }
        while (true) {
            if (!md.d() || (md2 = (MD) md.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
                    B22 b22 = (B22) atomicReferenceFieldUpdater.get(this);
                    if (b22.Q >= md.Q) {
                        return;
                    }
                    if (!md.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, b22, md)) {
                            if (b22.f()) {
                                b22.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == b22);
                    if (md.f()) {
                        md.e();
                    }
                }
            } else {
                md = md2;
            }
        }
    }

    public final Object D(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6288nN c6288nNJ;
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
        if (interfaceC0139Bi0 == null || (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj, null)) == null) {
            c2181Uz.l(new NU1(v()));
        } else {
            AbstractC4887i73.a(c6288nNJ, v());
            c2181Uz.l(new NU1(c6288nNJ));
        }
        Object objU = c2181Uz.u();
        return objU == XU.O ? objU : UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object F(MD md, int i, long j, InterfaceC4174fU interfaceC4174fU) {
        C1949St c1949St;
        LD ld;
        C7081qK0 c7081qK0;
        MD md2;
        if (interfaceC4174fU instanceof C1949St) {
            c1949St = (C1949St) interfaceC4174fU;
            int i2 = c1949St.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1949St.T = i2 - Integer.MIN_VALUE;
            } else {
                c1949St = new C1949St(this, interfaceC4174fU);
            }
        } else {
            c1949St = new C1949St(this, interfaceC4174fU);
        }
        Object objU = c1949St.R;
        XU xu = XU.O;
        int i3 = c1949St.T;
        if (i3 == 0) {
            Gg3.i(objU);
            c1949St.getClass();
            c1949St.getClass();
            c1949St.T = 1;
            C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(c1949St));
            try {
                C9509zO1 c9509zO1 = new C9509zO1(c2181UzB);
                Object objJ = J(md, i, j, c9509zO1);
                if (objJ != AbstractC2261Vt.m) {
                    Object obj = AbstractC2261Vt.o;
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
                    PU pu = c2181UzB.S;
                    if (objJ == obj) {
                        if (j < w()) {
                            md.a();
                        }
                        MD md3 = (MD) W.get(this);
                        while (true) {
                            if (z()) {
                                c2181UzB.l(new LD(new JD(o())));
                                break;
                            }
                            long andIncrement = S.getAndIncrement(this);
                            long j2 = AbstractC2261Vt.b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (md3.Q != j3) {
                                MD mdM = m(j3, md3);
                                if (mdM != null) {
                                    md2 = mdM;
                                }
                            } else {
                                md2 = md3;
                            }
                            MD md4 = md2;
                            Object objJ2 = J(md2, i4, andIncrement, c9509zO1);
                            if (objJ2 == AbstractC2261Vt.m) {
                                c9509zO1.a(md4, i4);
                                break;
                            }
                            if (objJ2 == AbstractC2261Vt.o) {
                                if (andIncrement < w()) {
                                    md4.a();
                                }
                                md3 = md4;
                            } else {
                                if (objJ2 == AbstractC2261Vt.n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                md4.a();
                                ld = new LD(objJ2);
                                c7081qK0 = interfaceC0139Bi0 != null ? new C7081qK0(interfaceC0139Bi0, objJ2, pu, 15) : null;
                            }
                        }
                    } else {
                        md.a();
                        ld = new LD(objJ);
                        c7081qK0 = interfaceC0139Bi0 != null ? new C7081qK0(interfaceC0139Bi0, objJ, pu, 15) : null;
                    }
                    c2181UzB.v(ld, c7081qK0);
                    break;
                }
                c9509zO1.a(md, i);
                objU = c2181UzB.u();
                if (objU == xu) {
                    return xu;
                }
            } catch (Throwable th) {
                c2181UzB.E();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objU);
        }
        return ((LD) objU).a;
    }

    public final void G(XP2 xp2, boolean z) {
        if (xp2 instanceof InterfaceC2077Tz) {
            ((InterfaceC4174fU) xp2).l(new NU1(z ? t() : v()));
            return;
        }
        if (xp2 instanceof C9509zO1) {
            ((C9509zO1) xp2).O.l(new LD(new JD(o())));
            return;
        }
        if (!(xp2 instanceof C1533Ot)) {
            if (xp2 instanceof I22) {
                ((H22) ((I22) xp2)).h(this, AbstractC2261Vt.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + xp2).toString());
            }
        }
        C1533Ot c1533Ot = (C1533Ot) xp2;
        C2181Uz c2181Uz = c1533Ot.P;
        c1533Ot.P = null;
        c1533Ot.O = AbstractC2261Vt.l;
        Throwable thO = c1533Ot.Q.o();
        if (thO == null) {
            c2181Uz.l(Boolean.FALSE);
        } else {
            c2181Uz.l(new NU1(thO));
        }
    }

    public final boolean H(Object obj, Object obj2) {
        if (obj instanceof I22) {
            return ((H22) ((I22) obj)).h(this, obj2) == 0;
        }
        boolean z = obj instanceof C9509zO1;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
        if (z) {
            C2181Uz c2181Uz = ((C9509zO1) obj).O;
            return AbstractC2261Vt.a(c2181Uz, new LD(obj2), interfaceC0139Bi0 != null ? new C7081qK0(interfaceC0139Bi0, obj2, c2181Uz.S, 15) : null);
        }
        if (!(obj instanceof C1533Ot)) {
            if (obj instanceof InterfaceC2077Tz) {
                InterfaceC2077Tz interfaceC2077Tz = (InterfaceC2077Tz) obj;
                return AbstractC2261Vt.a(interfaceC2077Tz, obj2, interfaceC0139Bi0 != null ? new C7081qK0(interfaceC0139Bi0, obj2, interfaceC2077Tz.h(), 15) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C1533Ot c1533Ot = (C1533Ot) obj;
        C2181Uz c2181Uz2 = c1533Ot.P;
        c1533Ot.P = null;
        c1533Ot.O = obj2;
        Boolean bool = Boolean.TRUE;
        InterfaceC0139Bi0 interfaceC0139Bi1 = c1533Ot.Q.P;
        return AbstractC2261Vt.a(c2181Uz2, bool, interfaceC0139Bi1 != null ? new C7081qK0(interfaceC0139Bi1, obj2, c2181Uz2.S, 15) : null);
    }

    public final boolean I(Object obj, MD md, int i) {
        char c;
        boolean z = obj instanceof InterfaceC2077Tz;
        UG2 ug2 = UG2.a;
        if (z) {
            return AbstractC2261Vt.a((InterfaceC2077Tz) obj, ug2, null);
        }
        if (!(obj instanceof I22)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iH = ((H22) obj).h(this, ug2);
        if (iH == 0) {
            c = 1;
        } else if (iH != 1) {
            c = 3;
            if (iH != 2) {
                if (iH != 3) {
                    throw new IllegalStateException(("Unexpected internal result: " + iH).toString());
                }
                c = 4;
            }
        } else {
            c = 2;
        }
        if (c == 2) {
            md.n(i, null);
        }
        return c == 1;
    }

    public final Object J(MD md, int i, long j, Object obj) {
        Object objL = md.l(i);
        AtomicReferenceArray atomicReferenceArray = md.T;
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        if (objL == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC2261Vt.n;
                }
                if (md.k(i, objL, obj)) {
                    l();
                    return AbstractC2261Vt.m;
                }
            }
        } else if (objL == AbstractC2261Vt.d && md.k(i, objL, AbstractC2261Vt.i)) {
            l();
            Object obj2 = atomicReferenceArray.get(i * 2);
            md.n(i, null);
            return obj2;
        }
        while (true) {
            Object objL2 = md.l(i);
            if (objL2 == null || objL2 == AbstractC2261Vt.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (md.k(i, objL2, AbstractC2261Vt.h)) {
                        l();
                        return AbstractC2261Vt.o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC2261Vt.n;
                    }
                    if (md.k(i, objL2, obj)) {
                        l();
                        return AbstractC2261Vt.m;
                    }
                }
            } else {
                if (objL2 != AbstractC2261Vt.d) {
                    C2659Zo1 c2659Zo1 = AbstractC2261Vt.j;
                    if (objL2 != c2659Zo1 && objL2 != AbstractC2261Vt.h) {
                        if (objL2 == AbstractC2261Vt.l) {
                            l();
                            return AbstractC2261Vt.o;
                        }
                        if (objL2 != AbstractC2261Vt.g && md.k(i, objL2, AbstractC2261Vt.f)) {
                            boolean z = objL2 instanceof YP2;
                            if (z) {
                                objL2 = ((YP2) objL2).a;
                            }
                            if (I(objL2, md, i)) {
                                md.o(i, AbstractC2261Vt.i);
                                l();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                md.n(i, null);
                                return obj3;
                            }
                            md.o(i, c2659Zo1);
                            md.i();
                            if (z) {
                                l();
                            }
                            return AbstractC2261Vt.o;
                        }
                    }
                    return AbstractC2261Vt.o;
                }
                if (md.k(i, objL2, AbstractC2261Vt.i)) {
                    l();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    md.n(i, null);
                    return obj4;
                }
            }
        }
    }

    public final int K(MD md, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objL = md.l(i);
            if (objL == null) {
                if (!f(j) || z) {
                    if (z) {
                        if (md.k(i, null, AbstractC2261Vt.j)) {
                            md.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (md.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (md.k(i, null, AbstractC2261Vt.d)) {
                    return 1;
                }
            } else {
                if (objL != AbstractC2261Vt.e) {
                    C2659Zo1 c2659Zo1 = AbstractC2261Vt.k;
                    if (objL == c2659Zo1) {
                        md.n(i, null);
                        return 5;
                    }
                    if (objL == AbstractC2261Vt.h) {
                        md.n(i, null);
                        return 5;
                    }
                    if (objL == AbstractC2261Vt.l) {
                        md.n(i, null);
                        u();
                        return 4;
                    }
                    md.n(i, null);
                    if (objL instanceof YP2) {
                        objL = ((YP2) objL).a;
                    }
                    if (H(objL, obj)) {
                        md.o(i, AbstractC2261Vt.i);
                        return 0;
                    }
                    if (md.T.getAndSet((i * 2) + 1, c2659Zo1) == c2659Zo1) {
                        return 5;
                    }
                    md.m(i, true);
                    return 5;
                }
                if (md.k(i, objL, AbstractC2261Vt.d)) {
                    return 1;
                }
            }
        }
    }

    public final void L(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (B()) {
            return;
        }
        do {
            atomicLongFieldUpdater = T;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = AbstractC2261Vt.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = U;
            if (i2 >= i) {
                do {
                    j2 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(this);
                    long j5 = atomicLongFieldUpdater2.get(this);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j5, j6 + 4611686018427387904L);
                    }
                }
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, j3 & 4611686018427387903L));
                return;
            }
            long j7 = atomicLongFieldUpdater.get(this);
            if (j7 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j7 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.AO1
    public final Object a(InterfaceC4174fU interfaceC4174fU) {
        return E(this, interfaceC4174fU);
    }

    @Override // defpackage.C42
    public final boolean b(Throwable th) {
        return h(th, false);
    }

    public final boolean f(long j) {
        return j < T.get(this) || j < S.get(this) + ((long) this.O);
    }

    @Override // defpackage.AO1
    public final void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    public final boolean h(Throwable th, boolean z) {
        boolean z2;
        long j;
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                MD md = AbstractC2261Vt.a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 1) << 60) + (j5 & 1152921504606846975L)));
        }
        C2659Zo1 c2659Zo1 = AbstractC2261Vt.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c2659Zo1, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c2659Zo1) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, (((long) 3) << 60) + (j4 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    j3 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, (j3 << 60) + j2));
        }
        u();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Z;
                obj = atomicReferenceFieldUpdater2.get(this);
                C2659Zo1 c2659Zo2 = obj == null ? AbstractC2261Vt.q : AbstractC2261Vt.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c2659Zo2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                ZF2.d(1, obj);
                ((InterfaceC0139Bi0) obj).k(o());
            }
        }
        return z2;
    }

    public final MD i(long j) {
        Object objB;
        long j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = X.get(this);
        MD md = (MD) V.get(this);
        if (md.Q > ((MD) obj).Q) {
            obj = md;
        }
        MD md2 = (MD) W.get(this);
        if (md2.Q > ((MD) obj).Q) {
            obj = md2;
        }
        JQ jq = (JQ) obj;
        loop0: while (true) {
            jq.getClass();
            Object obj2 = JQ.O.get(jq);
            C2659Zo1 c2659Zo1 = AbstractC8746wY2.a;
            objB = null;
            if (obj2 == c2659Zo1) {
                break;
            }
            JQ jq2 = (JQ) obj2;
            if (jq2 == null) {
                do {
                    atomicReferenceFieldUpdater = JQ.O;
                    if (atomicReferenceFieldUpdater.compareAndSet(jq, null, c2659Zo1)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(jq) == null);
            } else {
                jq = jq2;
            }
        }
        MD md3 = (MD) jq;
        if (A()) {
            MD md4 = md3;
            loop2: while (true) {
                int i = AbstractC2261Vt.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (md4.Q * ((long) AbstractC2261Vt.b)) + ((long) i);
                        if (j2 >= S.get(this)) {
                            while (true) {
                                Object objL = md4.l(i);
                                if (objL != null && objL != AbstractC2261Vt.e) {
                                    if (objL != AbstractC2261Vt.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (md4.k(i, objL, AbstractC2261Vt.l)) {
                                    md4.i();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        md4 = (MD) ((JQ) JQ.P.get(md4));
                        if (md4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                j(j2);
            }
        }
        loop5: for (MD md5 = md3; md5 != null; md5 = (MD) ((JQ) JQ.P.get(md5))) {
            for (int i2 = AbstractC2261Vt.b - 1; -1 < i2; i2--) {
                if ((md5.Q * ((long) AbstractC2261Vt.b)) + ((long) i2) < j) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = md5.l(i2);
                    if (objL2 != null && objL2 != AbstractC2261Vt.e) {
                        if (!(objL2 instanceof YP2)) {
                            if (!(objL2 instanceof XP2)) {
                                break;
                            }
                            if (md5.k(i2, objL2, AbstractC2261Vt.l)) {
                                objB = Df3.b(objB, objL2);
                                md5.m(i2, true);
                                break;
                            }
                        } else {
                            if (md5.k(i2, objL2, AbstractC2261Vt.l)) {
                                objB = Df3.b(objB, ((YP2) objL2).a);
                                md5.m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (md5.k(i2, objL2, AbstractC2261Vt.l)) {
                            md5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    G((XP2) arrayList.get(size), true);
                }
            } else {
                G((XP2) objB, true);
            }
        }
        return md3;
    }

    @Override // defpackage.AO1
    public final C1533Ot iterator() {
        return new C1533Ot(this);
    }

    public final void j(long j) {
        C6288nN c6288nNJ;
        MD md = (MD) W.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = S;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.O) + j2, T.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                long j3 = AbstractC2261Vt.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (md.Q != j4) {
                    MD mdM = m(j4, md);
                    if (mdM == null) {
                        continue;
                    } else {
                        md = mdM;
                    }
                }
                Object objJ = J(md, i, j2, null);
                if (objJ != AbstractC2261Vt.o) {
                    md.a();
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
                    if (interfaceC0139Bi0 != null && (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, objJ, null)) != null) {
                        throw c6288nNJ;
                    }
                } else if (j2 < w()) {
                    md.a();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [Uz] */
    @Override // defpackage.C42
    public Object k(InterfaceC4174fU interfaceC4174fU, Object obj) throws Throwable {
        MD md;
        Object objD;
        ?? r2;
        C2181Uz c2181Uz;
        MD md2;
        C2181Uz c2181Uz2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        MD md3 = (MD) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = R;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zY = y(andIncrement, false);
            int i = AbstractC2261Vt.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = md3.Q;
            UG2 ug2 = UG2.a;
            XU xu = XU.O;
            if (j4 != j3) {
                MD mdC = c(this, j3, md3);
                if (mdC != null) {
                    md = mdC;
                } else if (zY) {
                    objD = D(interfaceC4174fU, obj);
                    if (objD == xu) {
                        break;
                    }
                    return ug2;
                }
            } else {
                md = md3;
            }
            UG2 ug3 = ug2;
            int iE = e(this, md, i2, obj, j, null, zY);
            if (iE == 0) {
                md.a();
                return ug3;
            }
            if (iE != 1) {
                if (iE == 2) {
                    if (!zY) {
                        return ug3;
                    }
                    md.i();
                    objD = D(interfaceC4174fU, obj);
                    if (objD == xu) {
                        break;
                    }
                    return ug3;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = S;
                if (iE == 3) {
                    C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(interfaceC4174fU));
                    MD md4 = md;
                    try {
                        int iE2 = e(this, md4, i2, obj, j, c2181UzB, false);
                        try {
                            if (iE2 != 0) {
                                if (iE2 == 1) {
                                    c2181Uz = c2181UzB;
                                    ug3 = ug3;
                                    c2181Uz.l(ug3);
                                } else if (iE2 == 2) {
                                    c2181Uz = c2181UzB;
                                    ug3 = ug3;
                                    c2181Uz.a(md, i2 + i);
                                } else {
                                    if (iE2 != 4) {
                                        if (iE2 != 5) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        md.a();
                                        MD md5 = (MD) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zY2 = y(andIncrement2, false);
                                            int i3 = AbstractC2261Vt.b;
                                            long j6 = i3;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            if (md5.Q != j7) {
                                                try {
                                                    MD mdC2 = c(this, j7, md5);
                                                    if (mdC2 != null) {
                                                        md2 = mdC2;
                                                    } else if (zY2) {
                                                        c2181Uz2 = c2181UzB;
                                                        try {
                                                            d(this, obj, c2181Uz2);
                                                            c2181Uz = c2181Uz2;
                                                            ug3 = ug3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r2 = c2181Uz2;
                                                            r2.E();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c2181Uz2 = c2181UzB;
                                                }
                                            } else {
                                                md2 = md5;
                                            }
                                            c2181UzB = c2181UzB;
                                            MD md6 = md2;
                                            int iE3 = e(this, md2, i4, obj, j5, c2181UzB, zY2);
                                            if (iE3 == 0) {
                                                c2181Uz = c2181UzB;
                                                md6.a();
                                            } else if (iE3 != 1) {
                                                if (iE3 == 2) {
                                                    c2181Uz = c2181UzB;
                                                    if (zY2) {
                                                        md6.i();
                                                    } else {
                                                        c2181Uz.a(md6, i4 + i3);
                                                    }
                                                    ug3 = ug3;
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected".toString());
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            md6.a();
                                                        }
                                                        md5 = md6;
                                                    } else {
                                                        if (j5 < atomicLongFieldUpdater2.get(this)) {
                                                            md6.a();
                                                        }
                                                        c2181Uz = c2181UzB;
                                                    }
                                                }
                                                d(this, obj, c2181Uz);
                                                ug3 = ug3;
                                            } else {
                                                c2181Uz = c2181UzB;
                                                ug3 = ug3;
                                                c2181Uz.l(ug3);
                                            }
                                        }
                                        r2.E();
                                        throw th;
                                    }
                                    c2181Uz = c2181UzB;
                                    ug3 = ug3;
                                    if (j < atomicLongFieldUpdater2.get(this)) {
                                        md.a();
                                    }
                                    d(this, obj, c2181Uz);
                                }
                                objD = c2181Uz.u();
                                if (objD != xu) {
                                    objD = ug3;
                                }
                                if (objD != xu) {
                                    break;
                                }
                                return ug3;
                            }
                            c2181Uz = c2181UzB;
                            md.a();
                            c2181Uz.l(ug3);
                            objD = c2181Uz.u();
                            if (objD != xu) {
                                objD = ug3;
                            }
                            if (objD != xu) {
                                break;
                            }
                            return ug3;
                        } catch (Throwable th3) {
                            th = th3;
                            r2 = md4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = c2181UzB;
                    }
                } else if (iE != 4) {
                    if (iE == 5) {
                        md.a();
                    }
                    md3 = md;
                } else {
                    if (j < atomicLongFieldUpdater2.get(this)) {
                        md.a();
                    }
                    Object objD2 = D(interfaceC4174fU, obj);
                    if (objD2 == xu) {
                        return objD2;
                    }
                }
            }
            return ug3;
        }
        return objD;
    }

    public final void l() {
        Object objI;
        if (B()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
        MD md = (MD) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = T.getAndIncrement(this);
            long j = andIncrement / ((long) AbstractC2261Vt.b);
            if (w() <= andIncrement) {
                if (md.Q < j && md.c() != null) {
                    C(j, md);
                }
                x(this);
                return;
            }
            if (md.Q != j) {
                C2157Ut c2157Ut = C2157Ut.W;
                while (true) {
                    objI = AbstractC8746wY2.i(md, j, c2157Ut);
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
                MD md2 = null;
                if (Hh3.e(objI)) {
                    u();
                    C(j, md);
                    x(this);
                } else {
                    MD md3 = (MD) Hh3.d(objI);
                    long j2 = md3.Q;
                    if (j2 > j) {
                        long j3 = j2 * ((long) AbstractC2261Vt.b);
                        if (T.compareAndSet(this, andIncrement + 1, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = U;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            x(this);
                        }
                    } else {
                        md2 = md3;
                    }
                }
                if (md2 == null) {
                    continue;
                } else {
                    md = md2;
                }
            }
            int i = (int) (andIncrement % ((long) AbstractC2261Vt.b));
            Object objL = md.l(i);
            boolean z = objL instanceof XP2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = S;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !md.k(i, objL, AbstractC2261Vt.g)) {
                while (true) {
                    Object objL2 = md.l(i);
                    if (objL2 instanceof XP2) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (md.k(i, objL2, new YP2((XP2) objL2))) {
                                x(this);
                                return;
                            }
                        } else if (md.k(i, objL2, AbstractC2261Vt.g)) {
                            if (!I(objL2, md, i)) {
                                md.o(i, AbstractC2261Vt.j);
                                md.i();
                                break;
                            } else {
                                md.o(i, AbstractC2261Vt.d);
                                x(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == AbstractC2261Vt.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (md.k(i, objL2, AbstractC2261Vt.e)) {
                                x(this);
                                return;
                            }
                        } else if (objL2 == AbstractC2261Vt.d || objL2 == AbstractC2261Vt.h || objL2 == AbstractC2261Vt.i || objL2 == AbstractC2261Vt.k || objL2 == AbstractC2261Vt.l) {
                            x(this);
                            return;
                        } else if (objL2 != AbstractC2261Vt.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                x(this);
            } else if (I(objL, md, i)) {
                md.o(i, AbstractC2261Vt.d);
                x(this);
                return;
            } else {
                md.o(i, AbstractC2261Vt.j);
                md.i();
                x(this);
            }
        }
    }

    public final MD m(long j, MD md) {
        Object objI;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        MD md2 = AbstractC2261Vt.a;
        C2157Ut c2157Ut = C2157Ut.W;
        loop0: while (true) {
            objI = AbstractC8746wY2.i(md, j, c2157Ut);
            if (!Hh3.e(objI)) {
                B22 b22D = Hh3.d(objI);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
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
        if (Hh3.e(objI)) {
            u();
            if (md.Q * ((long) AbstractC2261Vt.b) >= w()) {
                return null;
            }
            md.a();
            return null;
        }
        MD md3 = (MD) Hh3.d(objI);
        boolean zB = B();
        long j3 = md3.Q;
        if (!zB && j <= T.get(this) / ((long) AbstractC2261Vt.b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = X;
                B22 b23 = (B22) atomicReferenceFieldUpdater2.get(this);
                if (b23.Q >= j3 || !md3.j()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, b23, md3)) {
                        if (!b23.f()) {
                            break loop3;
                        }
                        b23.e();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == b23);
                if (md3.f()) {
                    md3.e();
                }
            }
        }
        if (j3 <= j) {
            return md3;
        }
        long j4 = ((long) AbstractC2261Vt.b) * j3;
        do {
            atomicLongFieldUpdater = S;
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j4) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j4));
        if (j3 * ((long) AbstractC2261Vt.b) >= w()) {
            return null;
        }
        md3.a();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [Uz] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [Tt, java.lang.Object] */
    @Override // defpackage.AO1
    public final Object n(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        MD md;
        ?? r14;
        C2181Uz c2181Uz;
        C7081qK0 c7081qK0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
        MD md2 = (MD) atomicReferenceFieldUpdater.get(this);
        while (!z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = S;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = AbstractC2261Vt.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (md2.Q != j2) {
                MD mdM = m(j2, md2);
                if (mdM == null) {
                    continue;
                } else {
                    md = mdM;
                }
            } else {
                md = md2;
            }
            Object objJ = J(md, i, andIncrement, null);
            C2659Zo1 c2659Zo1 = AbstractC2261Vt.m;
            if (objJ == c2659Zo1) {
                throw new IllegalStateException("unexpected".toString());
            }
            C2659Zo1 c2659Zo2 = AbstractC2261Vt.o;
            if (objJ == c2659Zo2) {
                if (andIncrement < w()) {
                    md.a();
                }
                md2 = md;
            } else {
                if (objJ != AbstractC2261Vt.n) {
                    md.a();
                    return objJ;
                }
                C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(interfaceC4174fU));
                try {
                    Object objJ2 = J(md, i, andIncrement, c2181UzB);
                    try {
                        if (objJ2 != c2659Zo1) {
                            c2181Uz = c2181UzB;
                            InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
                            PU pu = c2181Uz.S;
                            if (objJ2 == c2659Zo2) {
                                if (andIncrement < w()) {
                                    md.a();
                                }
                                MD md3 = (MD) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (z()) {
                                        c2181Uz.l(new NU1(t()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j3 = AbstractC2261Vt.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (md3.Q != j4) {
                                        MD mdM2 = m(j4, md3);
                                        if (mdM2 != null) {
                                            md3 = mdM2;
                                        }
                                    }
                                    PU pu2 = pu;
                                    InterfaceC0139Bi0 interfaceC0139Bi1 = interfaceC0139Bi0;
                                    objJ2 = J(md3, i2, andIncrement2, c2181Uz);
                                    if (objJ2 == AbstractC2261Vt.m) {
                                        c2181Uz.a(md3, i2);
                                        break;
                                    }
                                    if (objJ2 == AbstractC2261Vt.o) {
                                        if (andIncrement2 < w()) {
                                            md3.a();
                                        }
                                        pu = pu2;
                                        interfaceC0139Bi0 = interfaceC0139Bi1;
                                    } else {
                                        if (objJ2 == AbstractC2261Vt.n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        md3.a();
                                        c7081qK0 = interfaceC0139Bi1 != null ? new C7081qK0(interfaceC0139Bi1, objJ2, pu2, 15) : null;
                                    }
                                }
                            } else {
                                md.a();
                                c7081qK0 = interfaceC0139Bi0 != null ? new C7081qK0(interfaceC0139Bi0, objJ2, pu, 15) : null;
                            }
                            c2181Uz.v(objJ2, c7081qK0);
                            break;
                        }
                        c2181Uz = c2181UzB;
                        c2181Uz.a(md, i);
                        return c2181Uz.u();
                    } catch (Throwable th) {
                        th = th;
                        r14 = c2659Zo1;
                        r14.E();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r14 = c2181UzB;
                }
            }
        }
        Throwable thT = t();
        int i3 = AbstractC0357Dk2.a;
        throw thT;
    }

    public final Throwable o() {
        return (Throwable) Y.get(this);
    }

    public final C5410k52 p() {
        C1637Pt c1637Pt = C1637Pt.W;
        ZF2.d(3, c1637Pt);
        C1741Qt c1741Qt = C1741Qt.W;
        ZF2.d(3, c1741Qt);
        return new C5410k52(this, c1637Pt, c1741Qt, this.Q);
    }

    @Override // defpackage.C42
    public final void q(MG0 mg0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = Z;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, mg0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C2659Zo1 c2659Zo1 = AbstractC2261Vt.q;
            if (obj != c2659Zo1) {
                if (obj == AbstractC2261Vt.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C2659Zo1 c2659Zo2 = AbstractC2261Vt.r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, c2659Zo1, c2659Zo2)) {
                    mg0.k(o());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == c2659Zo1);
        }
    }

    @Override // defpackage.AO1
    public final Object r() {
        MD md;
        AtomicLongFieldUpdater atomicLongFieldUpdater = S;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = R.get(this);
        if (y(j2, true)) {
            return new JD(o());
        }
        long j3 = j2 & 1152921504606846975L;
        Object obj = LD.b;
        if (j >= j3) {
            return obj;
        }
        Object obj2 = AbstractC2261Vt.k;
        MD md2 = (MD) W.get(this);
        while (!z()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = AbstractC2261Vt.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (md2.Q != j5) {
                MD mdM = m(j5, md2);
                if (mdM == null) {
                    continue;
                } else {
                    md = mdM;
                }
            } else {
                md = md2;
            }
            Object objJ = J(md, i, andIncrement, obj2);
            if (objJ == AbstractC2261Vt.m) {
                XP2 xp2 = obj2 instanceof XP2 ? (XP2) obj2 : null;
                if (xp2 != null) {
                    xp2.a(md, i);
                }
                L(andIncrement);
                md.i();
            } else if (objJ == AbstractC2261Vt.o) {
                if (andIncrement < w()) {
                    md.a();
                }
                md2 = md;
            } else {
                if (objJ == AbstractC2261Vt.n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                md.a();
                obj = objJ;
            }
            return obj;
        }
        return new JD(o());
    }

    @Override // defpackage.C42
    public Object s(Object obj) {
        MD md;
        MD md2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        long j = atomicLongFieldUpdater.get(this);
        boolean z = y(j, false) ? false : !f(j & 1152921504606846975L);
        KD kd = LD.b;
        if (z) {
            return kd;
        }
        ES1 es1 = AbstractC2261Vt.j;
        MD md3 = (MD) V.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zY = y(andIncrement, false);
            int i = AbstractC2261Vt.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (md3.Q != j4) {
                MD mdC = c(this, j4, md3);
                if (mdC != null) {
                    md = mdC;
                } else if (zY) {
                    return new JD(v());
                }
            } else {
                md = md3;
            }
            MD md4 = md;
            int iE = e(this, md, i2, obj, j2, es1, zY);
            UG2 ug2 = UG2.a;
            if (iE == 0) {
                md4.a();
            } else if (iE != 1) {
                if (iE == 2) {
                    if (zY) {
                        md4.i();
                        return new JD(v());
                    }
                    XP2 xp2 = es1 instanceof XP2 ? (XP2) es1 : null;
                    if (xp2 != null) {
                        md2 = md4;
                        xp2.a(md2, i2 + i);
                    } else {
                        md2 = md4;
                    }
                    md2.i();
                    return kd;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iE == 4) {
                    if (j2 < S.get(this)) {
                        md4.a();
                    }
                    return new JD(v());
                }
                if (iE == 5) {
                    md4.a();
                }
                md3 = md4;
            }
            return ug2;
        }
    }

    public final Throwable t() {
        Throwable thO = o();
        return thO == null ? new C8143uI("Channel was closed") : thO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i = (int) (R.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.O + ',');
        sb.append("data=[");
        int i2 = 0;
        List listI = AbstractC6820pM.i(W.get(this), V.get(this), X.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((MD) obj) != AbstractC2261Vt.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((MD) next).Q;
            do {
                Object next2 = it.next();
                long j2 = ((MD) next2).Q;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        MD md = (MD) next;
        long j3 = S.get(this);
        long jW = w();
        loop2: while (true) {
            int i3 = AbstractC2261Vt.b;
            for (int i4 = i2; i4 < i3; i4++) {
                long j4 = (md.Q * ((long) AbstractC2261Vt.b)) + ((long) i4);
                if (j4 >= jW && j4 >= j3) {
                    break loop2;
                }
                Object objL = md.l(i4);
                Object obj2 = md.T.get(i4 * 2);
                if (objL instanceof InterfaceC2077Tz) {
                    string = (j4 >= j3 || j4 < jW) ? (j4 >= jW || j4 < j3) ? "cont" : "send" : "receive";
                } else if (objL instanceof I22) {
                    string = (j4 >= j3 || j4 < jW) ? (j4 >= jW || j4 < j3) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof C9509zO1) {
                    string = "receiveCatching";
                } else if (objL instanceof YP2) {
                    string = "EB(" + objL + ')';
                } else if (AbstractC2894ag3.b(objL, AbstractC2261Vt.f) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objL == null ? true : objL.equals(AbstractC2261Vt.e) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.i) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.h) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.k) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.j) ? true : AbstractC2894ag3.b(objL, AbstractC2261Vt.l))) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            md = (MD) md.c();
            if (md == null) {
                break;
            }
            i2 = 0;
        }
        if (AbstractC5868ln2.N(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // defpackage.C42
    public final boolean u() {
        return y(R.get(this), false);
    }

    public final Throwable v() {
        Throwable thO = o();
        return thO == null ? new C8411vI("Channel was closed") : thO;
    }

    public final long w() {
        return R.get(this) & 1152921504606846975L;
    }

    public final boolean y(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = S;
        if (i == 2) {
            i(j & 1152921504606846975L);
            if (z) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
                    MD mdM = (MD) atomicReferenceFieldUpdater.get(this);
                    long j2 = atomicLongFieldUpdater.get(this);
                    if (w() <= j2) {
                        break;
                    }
                    long j3 = AbstractC2261Vt.b;
                    long j4 = j2 / j3;
                    if (mdM.Q != j4 && (mdM = m(j4, mdM)) == null) {
                        if (((MD) atomicReferenceFieldUpdater.get(this)).Q < j4) {
                            break;
                        }
                    } else {
                        mdM.a();
                        int i2 = (int) (j2 % j3);
                        while (true) {
                            Object objL = mdM.l(i2);
                            if (objL != null && objL != AbstractC2261Vt.e) {
                                if (objL != AbstractC2261Vt.d) {
                                    if (objL != AbstractC2261Vt.j && objL != AbstractC2261Vt.l && objL != AbstractC2261Vt.i && objL != AbstractC2261Vt.h) {
                                        if (objL != AbstractC2261Vt.g) {
                                            if (objL == AbstractC2261Vt.f || j2 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (mdM.k(i2, objL, AbstractC2261Vt.h)) {
                                l();
                                break;
                            }
                        }
                        S.compareAndSet(this, j2, j2 + 1);
                    }
                }
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException(AbstractC6494o8.j("unexpected close status: ", i).toString());
            }
            MD mdI = i(j & 1152921504606846975L);
            C6288nN c6288nNJ = null;
            Object objB = null;
            loop0: do {
                for (int i3 = AbstractC2261Vt.b - 1; -1 < i3; i3--) {
                    long j5 = (mdI.Q * ((long) AbstractC2261Vt.b)) + ((long) i3);
                    while (true) {
                        Object objL2 = mdI.l(i3);
                        if (objL2 == AbstractC2261Vt.i) {
                            break loop0;
                        }
                        C2659Zo1 c2659Zo1 = AbstractC2261Vt.d;
                        AtomicReferenceArray atomicReferenceArray = mdI.T;
                        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
                        if (objL2 != c2659Zo1) {
                            if (objL2 != AbstractC2261Vt.e && objL2 != null) {
                                if (!(objL2 instanceof XP2) && !(objL2 instanceof YP2)) {
                                    C2659Zo1 c2659Zo2 = AbstractC2261Vt.g;
                                    if (objL2 == c2659Zo2 || objL2 == AbstractC2261Vt.f) {
                                        break loop0;
                                    }
                                    if (objL2 != c2659Zo2) {
                                        break;
                                    }
                                } else {
                                    if (j5 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    XP2 xp2 = objL2 instanceof YP2 ? ((YP2) objL2).a : (XP2) objL2;
                                    if (mdI.k(i3, objL2, AbstractC2261Vt.l)) {
                                        if (interfaceC0139Bi0 != null) {
                                            c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, atomicReferenceArray.get(i3 * 2), c6288nNJ);
                                        }
                                        objB = Df3.b(objB, xp2);
                                        mdI.n(i3, null);
                                        mdI.i();
                                        break;
                                    }
                                }
                            } else if (mdI.k(i3, objL2, AbstractC2261Vt.l)) {
                                mdI.i();
                                break;
                            }
                        } else {
                            if (j5 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mdI.k(i3, objL2, AbstractC2261Vt.l)) {
                                if (interfaceC0139Bi0 != null) {
                                    c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, atomicReferenceArray.get(i3 * 2), c6288nNJ);
                                }
                                mdI.n(i3, null);
                                mdI.i();
                                break;
                            }
                        }
                    }
                }
                mdI = (MD) ((JQ) JQ.P.get(mdI));
            } while (mdI != null);
            if (objB != null) {
                if (objB instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objB;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        G((XP2) arrayList.get(size), false);
                    }
                } else {
                    G((XP2) objB, false);
                }
            }
            if (c6288nNJ != null) {
                throw c6288nNJ;
            }
        }
        return true;
    }

    public final boolean z() {
        return y(R.get(this), true);
    }
}
