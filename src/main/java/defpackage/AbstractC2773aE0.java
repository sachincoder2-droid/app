package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: aE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2773aE0 extends RQ0 implements InterfaceC7584sC0, InterfaceC8062u00, InterfaceC1766Qz0 {
    public C5181jE0 R;

    @Override // defpackage.InterfaceC8062u00
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 == null) {
            c5181jE0 = null;
        }
        while (true) {
            Object objZ = c5181jE0.Z();
            if (objZ instanceof AbstractC2773aE0) {
                if (objZ != this) {
                    return;
                }
                L50 l50 = AbstractC5659l13.g;
                do {
                    atomicReferenceFieldUpdater2 = C5181jE0.O;
                    if (atomicReferenceFieldUpdater2.compareAndSet(c5181jE0, objZ, l50)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(c5181jE0) == objZ);
            } else {
                if (!(objZ instanceof InterfaceC1766Qz0) || ((InterfaceC1766Qz0) objZ).e() == null) {
                    return;
                }
                while (true) {
                    Object objH = h();
                    if (objH instanceof MS1) {
                        RQ0 rq0 = ((MS1) objH).a;
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    RQ0 rq1 = (RQ0) objH;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = RQ0.Q;
                    MS1 ms1 = (MS1) atomicReferenceFieldUpdater3.get(rq1);
                    if (ms1 == null) {
                        ms1 = new MS1(rq1);
                        atomicReferenceFieldUpdater3.set(rq1, ms1);
                    }
                    do {
                        atomicReferenceFieldUpdater = RQ0.O;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objH, ms1)) {
                            rq1.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objH);
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1766Qz0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.InterfaceC1766Qz0
    public final C0680Gn1 e() {
        return null;
    }

    @Override // defpackage.RQ0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(WW.f(this));
        sb.append("[job@");
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 == null) {
            c5181jE0 = null;
        }
        sb.append(WW.f(c5181jE0));
        sb.append(']');
        return sb.toString();
    }
}
