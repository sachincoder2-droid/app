package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2181Uz extends AbstractC4849i00 implements InterfaceC2077Tz, YU, XP2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater T = AtomicIntegerFieldUpdater.newUpdater(C2181Uz.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(C2181Uz.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(C2181Uz.class, Object.class, "_parentHandle$volatile");
    public final InterfaceC4174fU R;
    public final PU S;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C2181Uz(int i, InterfaceC4174fU interfaceC4174fU) {
        super(i);
        this.R = interfaceC4174fU;
        this.S = interfaceC4174fU.h();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C9411z2.O;
    }

    public static void B(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object G(InterfaceC2655Zn1 interfaceC2655Zn1, Object obj, int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if ((obj instanceof C5752lN) || !AbstractC4857i13.c(i)) {
            return obj;
        }
        if (interfaceC0139Bi0 != null || (interfaceC2655Zn1 instanceof InterfaceC1453Nz)) {
            return new C5216jN(obj, interfaceC2655Zn1 instanceof InterfaceC1453Nz ? (InterfaceC1453Nz) interfaceC2655Zn1 : null, interfaceC0139Bi0, (CancellationException) null, 16);
        }
        return obj;
    }

    public final boolean A() {
        if (this.Q == 2) {
            if (C4313g00.V.get((C4313g00) this.R) != null) {
                return true;
            }
        }
        return false;
    }

    public String C() {
        return "CancellableContinuation";
    }

    @Override // defpackage.InterfaceC2077Tz
    public final C2659Zo1 D(Throwable th) {
        return H(new C5752lN(th, false), null);
    }

    public final void E() {
        InterfaceC4174fU interfaceC4174fU = this.R;
        Throwable th = null;
        C4313g00 c4313g00 = interfaceC4174fU instanceof C4313g00 ? (C4313g00) interfaceC4174fU : null;
        if (c4313g00 != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4313g00.V;
                Object obj = atomicReferenceFieldUpdater.get(c4313g00);
                C2659Zo1 c2659Zo1 = AbstractC7797t03.b;
                if (obj != c2659Zo1) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c4313g00, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c4313g00) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c4313g00, c2659Zo1, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c4313g00) == c2659Zo1);
            }
            if (th == null) {
                return;
            }
            q();
            o(th);
        }
    }

    public final void F(Object obj, int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC2655Zn1)) {
                if (obj2 instanceof C2285Vz) {
                    C2285Vz c2285Vz = (C2285Vz) obj2;
                    c2285Vz.getClass();
                    if (C2285Vz.c.compareAndSet(c2285Vz, 0, 1)) {
                        if (interfaceC0139Bi0 != null) {
                            n(interfaceC0139Bi0, c2285Vz.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objG = G((InterfaceC2655Zn1) obj2, obj, i, interfaceC0139Bi0);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objG)) {
                    if (!A()) {
                        q();
                    }
                    r(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final C2659Zo1 H(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof InterfaceC2655Zn1;
            C2659Zo1 c2659Zo1 = AbstractC6923pj1.a;
            if (!z) {
                boolean z2 = obj2 instanceof C5216jN;
                return null;
            }
            Object objG = G((InterfaceC2655Zn1) obj2, obj, this.Q, interfaceC0139Bi0);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objG)) {
                    if (!A()) {
                        q();
                    }
                    return c2659Zo1;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void J(Object obj) {
        r(this.Q);
    }

    @Override // defpackage.XP2
    public final void a(B22 b22, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = T;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        z(b22);
    }

    @Override // defpackage.AbstractC4849i00
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC2655Zn1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C5752lN) {
                return;
            }
            if (!(obj2 instanceof C5216jN)) {
                C5216jN c5216jN = new C5216jN(obj2, (InterfaceC1453Nz) null, (InterfaceC0139Bi0) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c5216jN)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C5216jN c5216jN2 = (C5216jN) obj2;
            if (!(!(c5216jN2.e != null))) {
                throw new IllegalStateException("Must be called at most once".toString());
            }
            C5216jN c5216jNA = C5216jN.a(c5216jN2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c5216jNA)) {
                    InterfaceC1453Nz interfaceC1453Nz = c5216jN2.b;
                    if (interfaceC1453Nz != null) {
                        m(interfaceC1453Nz, cancellationException);
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi0 = c5216jN2.c;
                    if (interfaceC0139Bi0 != null) {
                        n(interfaceC0139Bi0, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // defpackage.InterfaceC2077Tz
    public final boolean c() {
        return U.get(this) instanceof InterfaceC2655Zn1;
    }

    @Override // defpackage.AbstractC4849i00
    public final InterfaceC4174fU d() {
        return this.R;
    }

    @Override // defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.R;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void f(QU qu) {
        UG2 ug2 = UG2.a;
        InterfaceC4174fU interfaceC4174fU = this.R;
        C4313g00 c4313g00 = interfaceC4174fU instanceof C4313g00 ? (C4313g00) interfaceC4174fU : null;
        F(ug2, (c4313g00 != null ? c4313g00.R : null) == qu ? 4 : this.Q, null);
    }

    @Override // defpackage.AbstractC4849i00
    public final Throwable g(Object obj) {
        Throwable thG = super.g(obj);
        if (thG != null) {
            return thG;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.S;
    }

    @Override // defpackage.AbstractC4849i00
    public final Object i(Object obj) {
        return obj instanceof C5216jN ? ((C5216jN) obj).a : obj;
    }

    @Override // defpackage.AbstractC4849i00
    public final Object k() {
        return U.get(this);
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        Throwable thA = OU1.a(obj);
        if (thA != null) {
            obj = new C5752lN(thA, false);
        }
        F(obj, this.Q, null);
    }

    public final void m(InterfaceC1453Nz interfaceC1453Nz, Throwable th) {
        try {
            interfaceC1453Nz.b(th);
        } catch (Throwable th2) {
            AbstractC6327nW2.d(this.S, new C6288nN("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(InterfaceC0139Bi0 interfaceC0139Bi0, Throwable th) {
        try {
            interfaceC0139Bi0.k(th);
        } catch (Throwable th2) {
            AbstractC6327nW2.d(this.S, new C6288nN("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.InterfaceC2077Tz
    public final boolean o(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC2655Zn1)) {
                return false;
            }
            C2285Vz c2285Vz = new C2285Vz(this, th, (obj instanceof InterfaceC1453Nz) || (obj instanceof B22));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c2285Vz)) {
                    InterfaceC2655Zn1 interfaceC2655Zn1 = (InterfaceC2655Zn1) obj;
                    if (interfaceC2655Zn1 instanceof InterfaceC1453Nz) {
                        m((InterfaceC1453Nz) obj, th);
                    } else if (interfaceC2655Zn1 instanceof B22) {
                        p((B22) obj, th);
                    }
                    if (!A()) {
                        q();
                    }
                    r(this.Q);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void p(B22 b22, Throwable th) {
        PU pu = this.S;
        int i = T.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            b22.h(i, pu);
        } catch (Throwable th2) {
            AbstractC6327nW2.d(pu, new C6288nN("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        InterfaceC8062u00 interfaceC8062u00 = (InterfaceC8062u00) atomicReferenceFieldUpdater.get(this);
        if (interfaceC8062u00 == null) {
            return;
        }
        interfaceC8062u00.a();
        atomicReferenceFieldUpdater.set(this, C1407Nn1.O);
    }

    public final void r(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = T;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                boolean z = i == 4;
                InterfaceC4174fU interfaceC4174fU = this.R;
                if (z || !(interfaceC4174fU instanceof C4313g00) || AbstractC4857i13.c(i) != AbstractC4857i13.c(this.Q)) {
                    AbstractC4857i13.f(this, interfaceC4174fU, z);
                    return;
                }
                QU qu = ((C4313g00) interfaceC4174fU).R;
                PU puH = ((C4313g00) interfaceC4174fU).S.h();
                if (qu.u0()) {
                    qu.s0(puH, this);
                    return;
                }
                J70 j70A = AbstractC6511oB2.a();
                if (j70A.z0()) {
                    j70A.w0(this);
                    return;
                }
                j70A.y0(true);
                try {
                    AbstractC4857i13.f(this, interfaceC4174fU, true);
                    do {
                    } while (j70A.B0());
                } catch (Throwable th) {
                    try {
                        j(th, null);
                    } finally {
                        j70A.v0(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable s(C5181jE0 c5181jE0) {
        return c5181jE0.V();
    }

    @Override // defpackage.InterfaceC2077Tz
    public final C2659Zo1 t(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return H(obj, interfaceC0139Bi0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(C());
        sb.append('(');
        sb.append(WW.h(this.R));
        sb.append("){");
        Object obj = U.get(this);
        if (obj instanceof InterfaceC2655Zn1) {
            str = "Active";
        } else {
            str = obj instanceof C2285Vz ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(WW.f(this));
        return sb.toString();
    }

    public final Object u() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean zA = A();
        do {
            atomicIntegerFieldUpdater = T;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                if (zA) {
                    E();
                }
                Object obj = U.get(this);
                if (obj instanceof C5752lN) {
                    throw ((C5752lN) obj).a;
                }
                if (AbstractC4857i13.c(this.Q)) {
                    SD0 sd0 = (SD0) this.S.N(Rg3.X);
                    if (sd0 != null && !sd0.c()) {
                        CancellationException cancellationExceptionV = sd0.V();
                        b(obj, cancellationExceptionV);
                        throw cancellationExceptionV;
                    }
                }
                return i(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((InterfaceC8062u00) V.get(this)) == null) {
            x();
        }
        if (zA) {
            E();
        }
        return XU.O;
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void v(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        F(obj, this.Q, interfaceC0139Bi0);
    }

    public final void w() {
        InterfaceC8062u00 interfaceC8062u00X = x();
        if (interfaceC8062u00X != null && (!(U.get(this) instanceof InterfaceC2655Zn1))) {
            interfaceC8062u00X.a();
            V.set(this, C1407Nn1.O);
        }
    }

    public final InterfaceC8062u00 x() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        SD0 sd0 = (SD0) this.S.N(Rg3.X);
        if (sd0 == null) {
            return null;
        }
        InterfaceC8062u00 interfaceC8062u00K = AbstractC7981tg3.k(sd0, true, new WG(this), 2);
        do {
            atomicReferenceFieldUpdater = V;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC8062u00K)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC8062u00K;
    }

    public final void y(InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC3697dg3.c(this, new C1349Mz(interfaceC0139Bi0, 1));
    }

    public final void z(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C9411z2) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            if (obj2 instanceof InterfaceC1453Nz ? true : obj2 instanceof B22) {
                B(obj, obj2);
                throw null;
            }
            if (obj2 instanceof C5752lN) {
                C5752lN c5752lN = (C5752lN) obj2;
                c5752lN.getClass();
                if (!C5752lN.b.compareAndSet(c5752lN, 0, 1)) {
                    B(obj, obj2);
                    throw null;
                }
                if (obj2 instanceof C2285Vz) {
                    if (!(obj2 instanceof C5752lN)) {
                        c5752lN = null;
                    }
                    Throwable th = c5752lN != null ? c5752lN.a : null;
                    if (obj instanceof InterfaceC1453Nz) {
                        m((InterfaceC1453Nz) obj, th);
                        return;
                    } else {
                        p((B22) obj, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj2 instanceof C5216jN)) {
                if (obj instanceof B22) {
                    return;
                }
                C5216jN c5216jN = new C5216jN(obj2, (InterfaceC1453Nz) obj, (InterfaceC0139Bi0) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c5216jN)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C5216jN c5216jN2 = (C5216jN) obj2;
            if (c5216jN2.b != null) {
                B(obj, obj2);
                throw null;
            }
            if (obj instanceof B22) {
                return;
            }
            InterfaceC1453Nz interfaceC1453Nz = (InterfaceC1453Nz) obj;
            Throwable th2 = c5216jN2.e;
            if (th2 != null) {
                m(interfaceC1453Nz, th2);
                return;
            }
            C5216jN c5216jNA = C5216jN.a(c5216jN2, interfaceC1453Nz, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c5216jNA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                }
            }
            return;
        }
    }
}
