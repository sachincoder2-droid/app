package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class H22 implements InterfaceC1453Nz, I22, XP2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(H22.class, Object.class, "state$volatile");
    public final PU O;
    public Object Q;
    private volatile /* synthetic */ Object state$volatile = AbstractC7827t63.a;
    public ArrayList P = new ArrayList(2);
    public int R = -1;
    public Object S = AbstractC7827t63.d;

    public H22(PU pu) {
        this.O = pu;
    }

    @Override // defpackage.XP2
    public final void a(B22 b22, int i) {
        this.Q = b22;
        this.R = i;
    }

    @Override // defpackage.InterfaceC1453Nz
    public final void b(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC7827t63.b) {
                return;
            }
            C2659Zo1 c2659Zo1 = AbstractC7827t63.c;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c2659Zo1)) {
                    ArrayList arrayList = this.P;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((F22) it.next()).a();
                    }
                    this.S = AbstractC7827t63.d;
                    this.P = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final Object c(InterfaceC4174fU interfaceC4174fU) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
        F22 f22 = (F22) atomicReferenceFieldUpdater.get(this);
        Object obj = this.S;
        ArrayList<F22> arrayList = this.P;
        if (arrayList != null) {
            for (F22 f23 : arrayList) {
                if (f23 != f22) {
                    f23.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC7827t63.b);
            this.S = AbstractC7827t63.d;
            this.P = null;
        }
        Object obj2 = f22.a;
        InterfaceC0659Gi0 interfaceC0659Gi0 = f22.c;
        Object obj3 = f22.d;
        Object objI = interfaceC0659Gi0.i(obj2, obj3, obj);
        C2659Zo1 c2659Zo1 = AbstractC7827t63.e;
        Object obj4 = f22.e;
        return obj3 == c2659Zo1 ? ((InterfaceC0139Bi0) obj4).k(interfaceC4174fU) : ((InterfaceC0555Fi0) obj4).j(objI, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        G22 g22;
        Object obj;
        H22 h22;
        if (interfaceC4174fU instanceof G22) {
            g22 = (G22) interfaceC4174fU;
            int i = g22.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                g22.U = i - Integer.MIN_VALUE;
            } else {
                g22 = new G22(this, interfaceC4174fU);
            }
        } else {
            g22 = new G22(this, interfaceC4174fU);
        }
        Object objC = g22.S;
        XU xu = XU.O;
        int i2 = g22.U;
        if (i2 != 0) {
            if (i2 == 1) {
                h22 = g22.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objC);
            }
        }
        Gg3.i(objC);
        g22.R = this;
        g22.U = 1;
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(g22));
        c2181Uz.w();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C2659Zo1 c2659Zo1 = AbstractC7827t63.a;
            obj = UG2.a;
            if (obj2 == c2659Zo1) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2181Uz)) {
                        AbstractC3697dg3.c(c2181Uz, this);
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            } else {
                if (!(obj2 instanceof List)) {
                    if (!(obj2 instanceof F22)) {
                        throw new IllegalStateException(("unexpected state: " + obj2).toString());
                    }
                    F22 f22 = (F22) obj2;
                    Object obj3 = this.S;
                    InterfaceC0659Gi0 interfaceC0659Gi0 = f22.f;
                    c2181Uz.v(obj, interfaceC0659Gi0 != null ? (InterfaceC0139Bi0) interfaceC0659Gi0.i(this, f22.d, obj3) : null);
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2659Zo1)) {
                        Iterator it = ((Iterable) obj2).iterator();
                        while (it.hasNext()) {
                            F22 f22E = e(it.next());
                            f22E.g = null;
                            f22E.h = -1;
                            g(f22E, true);
                        }
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        Object objU = c2181Uz.u();
        if (objU == xu) {
            obj = objU;
        }
        if (obj == xu) {
            return xu;
        }
        h22 = this;
        g22.R = null;
        g22.U = 2;
        objC = h22.c(g22);
        return objC == xu ? xu : objC;
    }

    public final F22 e(Object obj) {
        ArrayList arrayList = this.P;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((F22) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        F22 f22 = (F22) obj2;
        if (f22 != null) {
            return f22;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(C5410k52 c5410k52, InterfaceC0555Fi0 interfaceC0555Fi0) {
        AbstractC2352Wp2 abstractC2352Wp2 = (AbstractC2352Wp2) interfaceC0555Fi0;
        g(new F22(this, c5410k52.O, (InterfaceC0659Gi0) c5410k52.P, (InterfaceC0659Gi0) c5410k52.Q, null, abstractC2352Wp2, (InterfaceC0659Gi0) c5410k52.R), false);
    }

    public final void g(F22 f22, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
        if (atomicReferenceFieldUpdater.get(this) instanceof F22) {
            return;
        }
        Object obj = f22.a;
        if (!z) {
            ArrayList arrayList = this.P;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((F22) it.next()).a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        f22.b.i(obj, this, f22.d);
        if (this.S != AbstractC7827t63.d) {
            atomicReferenceFieldUpdater.set(this, f22);
            return;
        }
        if (!z) {
            this.P.add(f22);
        }
        f22.g = this.Q;
        f22.h = this.R;
        this.Q = null;
        this.R = -1;
    }

    public final int h(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z = false;
            if (obj3 instanceof InterfaceC2077Tz) {
                F22 f22E = e(obj);
                if (f22E != null) {
                    InterfaceC0659Gi0 interfaceC0659Gi0 = f22E.f;
                    InterfaceC0139Bi0 interfaceC0139Bi0 = interfaceC0659Gi0 != null ? (InterfaceC0139Bi0) interfaceC0659Gi0.i(this, f22E.d, obj2) : null;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, f22E)) {
                            InterfaceC2077Tz interfaceC2077Tz = (InterfaceC2077Tz) obj3;
                            this.S = obj2;
                            C2659Zo1 c2659Zo1T = interfaceC2077Tz.t(UG2.a, interfaceC0139Bi0);
                            if (c2659Zo1T == null) {
                                this.S = AbstractC7827t63.d;
                                return 2;
                            }
                            interfaceC2077Tz.J(c2659Zo1T);
                            return 0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    continue;
                }
            } else {
                if (AbstractC2894ag3.b(obj3, AbstractC7827t63.b) ? true : obj3 instanceof F22) {
                    return 3;
                }
                if (AbstractC2894ag3.b(obj3, AbstractC7827t63.c)) {
                    return 2;
                }
                if (AbstractC2894ag3.b(obj3, AbstractC7827t63.a)) {
                    List listSingletonList = Collections.singletonList(obj);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, listSingletonList)) {
                            z = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    ArrayList arrayListD0 = AbstractC6552oM.d0(obj, (Collection) obj3);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListD0)) {
                            z = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z) {
                        return 1;
                    }
                }
            }
        }
    }
}
