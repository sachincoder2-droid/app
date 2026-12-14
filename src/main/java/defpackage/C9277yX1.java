package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: yX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9277yX1 implements InterfaceC4174fU, YU {
    public static final AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(C9277yX1.class, Object.class, "result");
    public final InterfaceC4174fU O;
    private volatile Object result;

    public C9277yX1(InterfaceC4174fU interfaceC4174fU, Object obj) {
        this.O = interfaceC4174fU;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        XU xu = XU.P;
        XU xu2 = XU.O;
        if (obj == xu) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xu, xu2)) {
                if (atomicReferenceFieldUpdater.get(this) != xu) {
                    obj = this.result;
                }
            }
            return xu2;
        }
        if (obj == XU.Q) {
            return xu2;
        }
        if (obj instanceof NU1) {
            throw ((NU1) obj).O;
        }
        return obj;
    }

    @Override // defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.O;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.O.h();
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        while (true) {
            Object obj2 = this.result;
            XU xu = XU.P;
            if (obj2 == xu) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, xu, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != xu) {
                    }
                }
                return;
            }
            XU xu2 = XU.O;
            if (obj2 != xu2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = P;
            XU xu3 = XU.Q;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, xu2, xu3)) {
                    this.O.l(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == xu2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.O;
    }

    public C9277yX1(InterfaceC4174fU interfaceC4174fU) {
        this(interfaceC4174fU, XU.P);
    }
}
