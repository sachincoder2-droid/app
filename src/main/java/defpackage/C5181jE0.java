package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: jE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C5181jE0 implements SD0, ZG, InterfaceC0100Ay1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(C5181jE0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(C5181jE0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C5181jE0(boolean z) {
        this._state$volatile = z ? AbstractC5659l13.g : AbstractC5659l13.f;
    }

    public static YG n0(RQ0 rq0) {
        while (rq0.j()) {
            RQ0 rq0F = rq0.f();
            if (rq0F == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = RQ0.P;
                Object obj = atomicReferenceFieldUpdater.get(rq0);
                while (true) {
                    rq0 = (RQ0) obj;
                    if (!rq0.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(rq0);
                }
            } else {
                rq0 = rq0F;
            }
        }
        while (true) {
            rq0 = rq0.i();
            if (!rq0.j()) {
                if (rq0 instanceof YG) {
                    return (YG) rq0;
                }
                if (rq0 instanceof C0680Gn1) {
                    return null;
                }
            }
        }
    }

    public static String t0(Object obj) {
        if (!(obj instanceof C3576dE0)) {
            if (obj instanceof InterfaceC1766Qz0) {
                return ((InterfaceC1766Qz0) obj).c() ? "Active" : "New";
            }
            return obj instanceof C5752lN ? "Cancelled" : "Completed";
        }
        C3576dE0 c3576dE0 = (C3576dE0) obj;
        if (c3576dE0.d()) {
            return "Cancelling";
        }
        return c3576dE0.f() ? "Completing" : "Active";
    }

    public final Object A(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        Object objZ;
        do {
            objZ = Z();
            if (!(objZ instanceof InterfaceC1766Qz0)) {
                if (objZ instanceof C5752lN) {
                    throw ((C5752lN) objZ).a;
                }
                return AbstractC5659l13.f(objZ);
            }
        } while (s0(objZ) < 0);
        C3041bE0 c3041bE0 = new C3041bE0(AbstractC3162bg3.d(interfaceC4174fU), this);
        c3041bE0.w();
        AbstractC3697dg3.c(c3041bE0, new C1349Mz(AbstractC7981tg3.k(this, false, new C8598w00(c3041bE0, 2), 3), 2));
        return c3041bE0.u();
    }

    public final boolean B(Object obj) {
        C2659Zo1 c2659Zo1;
        Object objU0 = AbstractC5659l13.a;
        if (X()) {
            do {
                Object objZ = Z();
                if (!(objZ instanceof InterfaceC1766Qz0) || ((objZ instanceof C3576dE0) && ((C3576dE0) objZ).f())) {
                    objU0 = AbstractC5659l13.a;
                    break;
                }
                objU0 = u0(objZ, new C5752lN(M(obj), false));
            } while (objU0 == AbstractC5659l13.c);
            if (objU0 == AbstractC5659l13.b) {
                return true;
            }
        }
        if (objU0 == AbstractC5659l13.a) {
            Throwable thM = null;
            loop1: while (true) {
                Object objZ2 = Z();
                if (objZ2 instanceof C3576dE0) {
                    synchronized (objZ2) {
                        try {
                            C3576dE0 c3576dE0 = (C3576dE0) objZ2;
                            c3576dE0.getClass();
                            if (C3576dE0.R.get(c3576dE0) == AbstractC5659l13.e) {
                                c2659Zo1 = AbstractC5659l13.d;
                            } else {
                                boolean zD = ((C3576dE0) objZ2).d();
                                if (obj != null || !zD) {
                                    if (thM == null) {
                                        thM = M(obj);
                                    }
                                    ((C3576dE0) objZ2).a(thM);
                                }
                                Throwable thB = zD ^ true ? ((C3576dE0) objZ2).b() : null;
                                if (thB != null) {
                                    o0(((C3576dE0) objZ2).O, thB);
                                }
                                c2659Zo1 = AbstractC5659l13.a;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objZ2 instanceof InterfaceC1766Qz0) {
                    if (thM == null) {
                        thM = M(obj);
                    }
                    InterfaceC1766Qz0 interfaceC1766Qz0 = (InterfaceC1766Qz0) objZ2;
                    if (interfaceC1766Qz0.c()) {
                        C0680Gn1 c0680Gn1Y = Y(interfaceC1766Qz0);
                        if (c0680Gn1Y == null) {
                            continue;
                        } else {
                            C3576dE0 c3576dE1 = new C3576dE0(c0680Gn1Y, thM);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1766Qz0, c3576dE1)) {
                                    o0(c0680Gn1Y, thM);
                                    c2659Zo1 = AbstractC5659l13.a;
                                } else if (atomicReferenceFieldUpdater.get(this) != interfaceC1766Qz0) {
                                }
                            }
                        }
                    } else {
                        Object objU1 = u0(objZ2, new C5752lN(thM, false));
                        if (objU1 == AbstractC5659l13.a) {
                            throw new IllegalStateException(("Cannot happen in " + objZ2).toString());
                        }
                        if (objU1 != AbstractC5659l13.c) {
                            objU0 = objU1;
                            break;
                        }
                    }
                } else {
                    c2659Zo1 = AbstractC5659l13.d;
                }
                objU0 = c2659Zo1;
                break;
            }
        }
        if (objU0 != AbstractC5659l13.a && objU0 != AbstractC5659l13.b) {
            if (objU0 == AbstractC5659l13.d) {
                return false;
            }
            x(objU0);
        }
        return true;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(obj, this);
    }

    public void E(CancellationException cancellationException) {
        B(cancellationException);
    }

    @Override // defpackage.SD0
    public final XG F(C5181jE0 c5181jE0) {
        return (XG) AbstractC7981tg3.k(this, true, new YG(c5181jE0), 2);
    }

    public final boolean G(Throwable th) {
        if (i0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        XG xg = (XG) P.get(this);
        if (xg == null || xg == C1407Nn1.O) {
            return z;
        }
        return xg.d(th) || z;
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        return AbstractC1743Qt1.b(this, pu);
    }

    public String I() {
        return "Job was cancelled";
    }

    public boolean K(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return B(th) && T();
    }

    public final void L(InterfaceC1766Qz0 interfaceC1766Qz0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
        XG xg = (XG) atomicReferenceFieldUpdater.get(this);
        if (xg != null) {
            xg.a();
            atomicReferenceFieldUpdater.set(this, C1407Nn1.O);
        }
        C6288nN c6288nN = null;
        C5752lN c5752lN = obj instanceof C5752lN ? (C5752lN) obj : null;
        Throwable th = c5752lN != null ? c5752lN.a : null;
        if (interfaceC1766Qz0 instanceof AbstractC2773aE0) {
            try {
                ((AbstractC2773aE0) interfaceC1766Qz0).b(th);
                return;
            } catch (Throwable th2) {
                b0(new C6288nN("Exception in completion handler " + interfaceC1766Qz0 + " for " + this, th2));
                return;
            }
        }
        C0680Gn1 c0680Gn1E = interfaceC1766Qz0.e();
        if (c0680Gn1E != null) {
            for (RQ0 rq0I = (RQ0) c0680Gn1E.h(); !rq0I.equals(c0680Gn1E); rq0I = rq0I.i()) {
                if (rq0I instanceof AbstractC2773aE0) {
                    AbstractC2773aE0 abstractC2773aE0 = (AbstractC2773aE0) rq0I;
                    try {
                        abstractC2773aE0.b(th);
                    } catch (Throwable th3) {
                        if (c6288nN != null) {
                            AbstractC4887i73.a(c6288nN, th3);
                        } else {
                            c6288nN = new C6288nN("Exception in completion handler " + abstractC2773aE0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c6288nN != null) {
                b0(c6288nN);
            }
        }
    }

    public final Throwable M(Object obj) {
        Throwable thB;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new UD0(I(), null, this) : th;
        }
        C5181jE0 c5181jE0 = (C5181jE0) ((InterfaceC0100Ay1) obj);
        Object objZ = c5181jE0.Z();
        if (objZ instanceof C3576dE0) {
            thB = ((C3576dE0) objZ).b();
        } else if (objZ instanceof C5752lN) {
            thB = ((C5752lN) objZ).a;
        } else {
            if (objZ instanceof InterfaceC1766Qz0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objZ).toString());
            }
            thB = null;
        }
        CancellationException ud0 = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (ud0 == null) {
            ud0 = new UD0("Parent job is ".concat(t0(objZ)), thB, c5181jE0);
        }
        return ud0;
    }

    @Override // defpackage.PU
    public final NU N(OU ou) {
        return UN1.b(this, ou);
    }

    @Override // defpackage.SD0
    public final Object O(InterfaceC4174fU interfaceC4174fU) {
        boolean z;
        while (true) {
            Object objZ = Z();
            if (!(objZ instanceof InterfaceC1766Qz0)) {
                z = false;
                break;
            }
            if (s0(objZ) >= 0) {
                z = true;
                break;
            }
        }
        UG2 ug2 = UG2.a;
        if (!z) {
            AbstractC7981tg3.g(interfaceC4174fU.h());
            return ug2;
        }
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        AbstractC3697dg3.c(c2181Uz, new C1349Mz(AbstractC7981tg3.k(this, false, new C8598w00(c2181Uz, 3), 3), 2));
        Object objU = c2181Uz.u();
        XU xu = XU.O;
        if (objU != xu) {
            objU = ug2;
        }
        return objU == xu ? objU : ug2;
    }

    public final Object P(C3576dE0 c3576dE0, Object obj) {
        Throwable thS;
        C5752lN c5752lN = obj instanceof C5752lN ? (C5752lN) obj : null;
        Throwable th = c5752lN != null ? c5752lN.a : null;
        synchronized (c3576dE0) {
            c3576dE0.d();
            ArrayList<Throwable> arrayListG = c3576dE0.g(th);
            thS = S(c3576dE0, arrayListG);
            if (thS != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != thS && th2 != thS && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC4887i73.a(thS, th2);
                    }
                }
            }
        }
        if (thS != null && thS != th) {
            obj = new C5752lN(thS, false);
        }
        if (thS != null && (G(thS) || a0(thS))) {
            C5752lN c5752lN2 = (C5752lN) obj;
            c5752lN2.getClass();
            C5752lN.b.compareAndSet(c5752lN2, 0, 1);
        }
        p0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
        Object c1870Rz0 = obj instanceof InterfaceC1766Qz0 ? new C1870Rz0((InterfaceC1766Qz0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c3576dE0, c1870Rz0) && atomicReferenceFieldUpdater.get(this) == c3576dE0) {
        }
        L(c3576dE0, obj);
        return obj;
    }

    public final Object R() throws Throwable {
        Object objZ = Z();
        if (!(!(objZ instanceof InterfaceC1766Qz0))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objZ instanceof C5752lN) {
            throw ((C5752lN) objZ).a;
        }
        return AbstractC5659l13.f(objZ);
    }

    public final Throwable S(C3576dE0 c3576dE0, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (c3576dE0.d()) {
                return new UD0(I(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof QB2) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof QB2)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean T() {
        return true;
    }

    @Override // defpackage.SD0
    public final InterfaceC8062u00 U(InterfaceC0139Bi0 interfaceC0139Bi0) {
        return d0(false, true, new C7316rC0(interfaceC0139Bi0));
    }

    @Override // defpackage.SD0
    public final CancellationException V() {
        CancellationException cancellationException;
        Object objZ = Z();
        if (!(objZ instanceof C3576dE0)) {
            if (objZ instanceof InterfaceC1766Qz0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objZ instanceof C5752lN)) {
                return new UD0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C5752lN) objZ).a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new UD0(I(), th, this) : cancellationException;
        }
        Throwable thB = ((C3576dE0) objZ).b();
        if (thB == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = I();
        }
        return new UD0(strConcat, thB, this);
    }

    public Object W(InterfaceC4174fU interfaceC4174fU) {
        return A(interfaceC4174fU);
    }

    public boolean X() {
        return this instanceof C4682hN;
    }

    public final C0680Gn1 Y(InterfaceC1766Qz0 interfaceC1766Qz0) {
        C0680Gn1 c0680Gn1E = interfaceC1766Qz0.e();
        if (c0680Gn1E != null) {
            return c0680Gn1E;
        }
        if (interfaceC1766Qz0 instanceof L50) {
            return new C0680Gn1();
        }
        if (interfaceC1766Qz0 instanceof AbstractC2773aE0) {
            r0((AbstractC2773aE0) interfaceC1766Qz0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC1766Qz0).toString());
    }

    public final Object Z() {
        while (true) {
            Object obj = O.get(this);
            if (!(obj instanceof AbstractC1327Mt1)) {
                return obj;
            }
            ((AbstractC1327Mt1) obj).a(this);
        }
    }

    public boolean a0(Throwable th) {
        return false;
    }

    public void b0(C6288nN c6288nN) {
        throw c6288nN;
    }

    @Override // defpackage.SD0
    public boolean c() {
        Object objZ = Z();
        return (objZ instanceof InterfaceC1766Qz0) && ((InterfaceC1766Qz0) objZ).c();
    }

    public final void c0(SD0 sd0) {
        C1407Nn1 c1407Nn1 = C1407Nn1.O;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
        if (sd0 == null) {
            atomicReferenceFieldUpdater.set(this, c1407Nn1);
            return;
        }
        sd0.d();
        XG xgF = sd0.F(this);
        atomicReferenceFieldUpdater.set(this, xgF);
        if (h0()) {
            xgF.a();
            atomicReferenceFieldUpdater.set(this, c1407Nn1);
        }
    }

    @Override // defpackage.SD0
    public final boolean d() {
        int iS0;
        do {
            iS0 = s0(Z());
            if (iS0 == 0) {
                return false;
            }
        } while (iS0 != 1);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c1 A[SYNTHETIC] */
    public final InterfaceC8062u00 d0(boolean z, boolean z2, InterfaceC7584sC0 interfaceC7584sC0) {
        AbstractC2773aE0 c8598w00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thB;
        if (z) {
            c8598w00 = interfaceC7584sC0 instanceof VD0 ? (VD0) interfaceC7584sC0 : null;
            if (c8598w00 == null) {
                c8598w00 = new ID0(interfaceC7584sC0);
            }
        } else {
            c8598w00 = interfaceC7584sC0 instanceof AbstractC2773aE0 ? (AbstractC2773aE0) interfaceC7584sC0 : null;
            if (c8598w00 == null) {
                c8598w00 = new C8598w00(interfaceC7584sC0, 1);
            }
        }
        c8598w00.R = this;
        while (true) {
            Object objZ = Z();
            if (objZ instanceof L50) {
                L50 l50 = (L50) objZ;
                if (l50.O) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = O;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objZ, c8598w00)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objZ) {
                        }
                    }
                    return c8598w00;
                }
                C0680Gn1 c0680Gn1 = new C0680Gn1();
                InterfaceC1766Qz0 c1558Oz0 = l50.O ? c0680Gn1 : new C1558Oz0(c0680Gn1);
                do {
                    atomicReferenceFieldUpdater = O;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, l50, c1558Oz0)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == l50);
            } else {
                if (!(objZ instanceof InterfaceC1766Qz0)) {
                    if (z2) {
                        C5752lN c5752lN = objZ instanceof C5752lN ? (C5752lN) objZ : null;
                        interfaceC7584sC0.b(c5752lN != null ? c5752lN.a : null);
                    }
                    return C1407Nn1.O;
                }
                C0680Gn1 c0680Gn1E = ((InterfaceC1766Qz0) objZ).e();
                if (c0680Gn1E == null) {
                    r0((AbstractC2773aE0) objZ);
                } else {
                    InterfaceC8062u00 interfaceC8062u00 = C1407Nn1.O;
                    if (z && (objZ instanceof C3576dE0)) {
                        synchronized (objZ) {
                            try {
                                thB = ((C3576dE0) objZ).b();
                                if (thB == null || ((interfaceC7584sC0 instanceof YG) && !((C3576dE0) objZ).f())) {
                                    if (w((InterfaceC1766Qz0) objZ, c0680Gn1E, c8598w00)) {
                                        if (thB == null) {
                                            return c8598w00;
                                        }
                                        interfaceC8062u00 = c8598w00;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thB != null) {
                            if (z2) {
                                interfaceC7584sC0.b(thB);
                            }
                            return interfaceC8062u00;
                        }
                        if (w((InterfaceC1766Qz0) objZ, c0680Gn1E, c8598w00)) {
                            return c8598w00;
                        }
                    } else {
                        thB = null;
                        if (thB != null) {
                            if (z2) {
                                interfaceC7584sC0.b(thB);
                            }
                            return interfaceC8062u00;
                        }
                        if (w((InterfaceC1766Qz0) objZ, c0680Gn1E, c8598w00)) {
                            return c8598w00;
                        }
                    }
                }
            }
        }
    }

    public final boolean e0() {
        Object objZ = Z();
        return (objZ instanceof C5752lN) || ((objZ instanceof C3576dE0) && ((C3576dE0) objZ).d());
    }

    @Override // defpackage.PU
    public final PU f0(OU ou) {
        return UN1.c(this, ou);
    }

    @Override // defpackage.SD0
    public void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new UD0(I(), null, this);
        }
        E(cancellationException);
    }

    @Override // defpackage.NU
    public final OU getKey() {
        return Rg3.X;
    }

    @Override // defpackage.SD0
    public final SD0 getParent() {
        XG xg = (XG) P.get(this);
        if (xg != null) {
            return xg.getParent();
        }
        return null;
    }

    public final boolean h0() {
        return !(Z() instanceof InterfaceC1766Qz0);
    }

    public boolean i0() {
        return this instanceof C1417Nq;
    }

    public final boolean j0(Object obj) {
        Object objU0;
        do {
            objU0 = u0(Z(), obj);
            if (objU0 == AbstractC5659l13.a) {
                return false;
            }
            if (objU0 == AbstractC5659l13.b) {
                return true;
            }
        } while (objU0 == AbstractC5659l13.c);
        x(objU0);
        return true;
    }

    public final Object l0(Object obj) {
        Object objU0;
        do {
            objU0 = u0(Z(), obj);
            if (objU0 == AbstractC5659l13.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C5752lN c5752lN = obj instanceof C5752lN ? (C5752lN) obj : null;
                throw new IllegalStateException(str, c5752lN != null ? c5752lN.a : null);
            }
        } while (objU0 == AbstractC5659l13.c);
        return objU0;
    }

    public Object m() {
        return R();
    }

    public String m0() {
        return getClass().getSimpleName();
    }

    public final void o0(C0680Gn1 c0680Gn1, Throwable th) {
        C6288nN c6288nN = null;
        for (RQ0 rq0I = (RQ0) c0680Gn1.h(); !rq0I.equals(c0680Gn1); rq0I = rq0I.i()) {
            if (rq0I instanceof VD0) {
                AbstractC2773aE0 abstractC2773aE0 = (AbstractC2773aE0) rq0I;
                try {
                    abstractC2773aE0.b(th);
                } catch (Throwable th2) {
                    if (c6288nN != null) {
                        AbstractC4887i73.a(c6288nN, th2);
                    } else {
                        c6288nN = new C6288nN("Exception in completion handler " + abstractC2773aE0 + " for " + this, th2);
                    }
                }
            }
        }
        if (c6288nN != null) {
            b0(c6288nN);
        }
        G(th);
    }

    public void p0(Object obj) {
    }

    public void q0() {
    }

    public final void r0(AbstractC2773aE0 abstractC2773aE0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0680Gn1 c0680Gn1 = new C0680Gn1();
        abstractC2773aE0.getClass();
        RQ0.P.set(c0680Gn1, abstractC2773aE0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = RQ0.O;
        atomicReferenceFieldUpdater2.set(c0680Gn1, abstractC2773aE0);
        loop0: while (abstractC2773aE0.h() == abstractC2773aE0) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(abstractC2773aE0, abstractC2773aE0, c0680Gn1)) {
                    c0680Gn1.g(abstractC2773aE0);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(abstractC2773aE0) == abstractC2773aE0);
        }
        RQ0 rq0I = abstractC2773aE0.i();
        do {
            atomicReferenceFieldUpdater = O;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC2773aE0, rq0I)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC2773aE0);
    }

    public final int s0(Object obj) {
        boolean z = obj instanceof L50;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
        if (z) {
            if (((L50) obj).O) {
                return 0;
            }
            L50 l50 = AbstractC5659l13.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, l50)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            q0();
            return 1;
        }
        if (!(obj instanceof C1558Oz0)) {
            return 0;
        }
        C0680Gn1 c0680Gn1 = ((C1558Oz0) obj).O;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0680Gn1)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        q0();
        return 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m0() + '{' + t0(Z()) + '}');
        sb.append('@');
        sb.append(WW.f(this));
        return sb.toString();
    }

    public final Object u0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC1766Qz0)) {
            return AbstractC5659l13.a;
        }
        if (((obj instanceof L50) || (obj instanceof AbstractC2773aE0)) && !(obj instanceof YG) && !(obj2 instanceof C5752lN)) {
            InterfaceC1766Qz0 interfaceC1766Qz0 = (InterfaceC1766Qz0) obj;
            Object c1870Rz0 = obj2 instanceof InterfaceC1766Qz0 ? new C1870Rz0((InterfaceC1766Qz0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = O;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1766Qz0, c1870Rz0)) {
                    p0(obj2);
                    L(interfaceC1766Qz0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC1766Qz0);
            return AbstractC5659l13.c;
        }
        InterfaceC1766Qz0 interfaceC1766Qz1 = (InterfaceC1766Qz0) obj;
        C0680Gn1 c0680Gn1Y = Y(interfaceC1766Qz1);
        if (c0680Gn1Y == null) {
            return AbstractC5659l13.c;
        }
        YG ygN0 = null;
        C3576dE0 c3576dE0 = interfaceC1766Qz1 instanceof C3576dE0 ? (C3576dE0) interfaceC1766Qz1 : null;
        if (c3576dE0 == null) {
            c3576dE0 = new C3576dE0(c0680Gn1Y, null);
        }
        synchronized (c3576dE0) {
            try {
                if (c3576dE0.f()) {
                    return AbstractC5659l13.a;
                }
                C3576dE0.P.set(c3576dE0, 1);
                if (c3576dE0 != interfaceC1766Qz1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = O;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC1766Qz1, c3576dE0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC1766Qz1) {
                            return AbstractC5659l13.c;
                        }
                    }
                }
                boolean zD = c3576dE0.d();
                C5752lN c5752lN = obj2 instanceof C5752lN ? (C5752lN) obj2 : null;
                if (c5752lN != null) {
                    c3576dE0.a(c5752lN.a);
                }
                Throwable thB = c3576dE0.b();
                if (!(!zD)) {
                    thB = null;
                }
                if (thB != null) {
                    o0(c0680Gn1Y, thB);
                }
                YG yg = interfaceC1766Qz1 instanceof YG ? (YG) interfaceC1766Qz1 : null;
                if (yg == null) {
                    C0680Gn1 c0680Gn1E = interfaceC1766Qz1.e();
                    if (c0680Gn1E != null) {
                        ygN0 = n0(c0680Gn1E);
                    }
                } else {
                    ygN0 = yg;
                }
                if (ygN0 != null) {
                    while (AbstractC7981tg3.k(ygN0.S, false, new C3308cE0(this, c3576dE0, ygN0, obj2), 1) == C1407Nn1.O) {
                        ygN0 = n0(ygN0);
                        if (ygN0 == null) {
                        }
                    }
                    return AbstractC5659l13.b;
                }
                return P(c3576dE0, obj2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean w(InterfaceC1766Qz0 interfaceC1766Qz0, C0680Gn1 c0680Gn1, AbstractC2773aE0 abstractC2773aE0) {
        char c;
        C4111fE0 c4111fE0 = new C4111fE0(abstractC2773aE0, this, interfaceC1766Qz0);
        do {
            RQ0 rq0F = c0680Gn1.f();
            if (rq0F == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = RQ0.P;
                Object obj = atomicReferenceFieldUpdater.get(c0680Gn1);
                while (true) {
                    rq0F = (RQ0) obj;
                    if (!rq0F.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(rq0F);
                }
            }
            RQ0.P.set(abstractC2773aE0, rq0F);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = RQ0.O;
            atomicReferenceFieldUpdater2.set(abstractC2773aE0, c0680Gn1);
            c4111fE0.c = c0680Gn1;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(rq0F, c0680Gn1, c4111fE0)) {
                    if (c4111fE0.a(rq0F) != null) {
                        c = 2;
                        break;
                    }
                    c = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(rq0F) != c0680Gn1) {
                    c = 0;
                    break;
                }
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    public void x(Object obj) {
    }

    @Override // defpackage.SD0
    public final InterfaceC8062u00 y(boolean z, boolean z2, C3663da c3663da) {
        return d0(z, z2, new C7316rC0(c3663da));
    }

    public void z(Object obj) {
        x(obj);
    }
}
