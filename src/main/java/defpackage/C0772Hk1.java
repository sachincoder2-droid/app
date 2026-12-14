package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Hk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0772Hk1 extends C9424z42 implements InterfaceC0460Ek1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C0772Hk1.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C0772Hk1(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : AbstractC9162y53.a;
    }

    public final Object d(InterfaceC4174fU interfaceC4174fU, Object obj) {
        boolean zE = e(obj);
        UG2 ug2 = UG2.a;
        if (zE) {
            return ug2;
        }
        C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(interfaceC4174fU));
        try {
            C0668Gk1 c0668Gk1 = new C0668Gk1(this, c2181UzB, obj);
            while (true) {
                int andDecrement = C9424z42.g.getAndDecrement(this);
                if (andDecrement <= this.a) {
                    if (andDecrement > 0) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                        Object obj2 = c0668Gk1.P;
                        C0772Hk1 c0772Hk1 = c0668Gk1.Q;
                        atomicReferenceFieldUpdater.set(c0772Hk1, obj2);
                        c0668Gk1.O.v(ug2, new C0564Fk1(c0772Hk1, c0668Gk1, 0));
                        break;
                    }
                    if (b(c0668Gk1)) {
                        break;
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

    public final boolean e(Object obj) {
        int i;
        char c;
        char c2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C9424z42.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                if (i2 <= 0) {
                    if (obj != null) {
                        while (true) {
                            if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                                c2 = 0;
                                break;
                            }
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != AbstractC9162y53.a) {
                                if (obj2 != obj) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 1;
                                break;
                            }
                        }
                        if (c2 == 1) {
                            c = 2;
                            break;
                        }
                        if (c2 != 2) {
                        }
                    }
                    c = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c = 0;
                    break;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c == 1) {
            return false;
        }
        if (c != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final void f(Object obj) {
        while (Math.max(C9424z42.g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C2659Zo1 c2659Zo1 = AbstractC9162y53.a;
            if (obj2 != c2659Zo1) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2659Zo1)) {
                        c();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(WW.f(this));
        sb.append("[isLocked=");
        sb.append(Math.max(C9424z42.g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
