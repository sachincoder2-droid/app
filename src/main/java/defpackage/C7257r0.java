package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7257r0 extends W73 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public C7257r0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.W73
    public final boolean a(AbstractC8061u0 abstractC8061u0, C6990q0 c6990q0, C6990q0 c6990q1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC8061u0, c6990q0, c6990q1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC8061u0) == c6990q0);
        return false;
    }

    @Override // defpackage.W73
    public final boolean b(AbstractC8061u0 abstractC8061u0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC8061u0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC8061u0) == obj);
        return false;
    }

    @Override // defpackage.W73
    public final boolean c(AbstractC8061u0 abstractC8061u0, C7793t0 c7793t0, C7793t0 c7793t1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC8061u0, c7793t0, c7793t1)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC8061u0) == c7793t0);
        return false;
    }

    @Override // defpackage.W73
    public final void f(C7793t0 c7793t0, C7793t0 c7793t1) {
        this.b.lazySet(c7793t0, c7793t1);
    }

    @Override // defpackage.W73
    public final void g(C7793t0 c7793t0, Thread thread) {
        this.a.lazySet(c7793t0, thread);
    }
}
