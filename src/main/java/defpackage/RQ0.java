package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class RQ0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(RQ0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(RQ0.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Q = AtomicReferenceFieldUpdater.newUpdater(RQ0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final RQ0 f() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = P;
            RQ0 rq0 = (RQ0) atomicReferenceFieldUpdater2.get(this);
            RQ0 rq1 = rq0;
            while (true) {
                RQ0 rq2 = null;
                while (true) {
                    atomicReferenceFieldUpdater = O;
                    obj = atomicReferenceFieldUpdater.get(rq1);
                    if (obj == this) {
                        if (rq0 == rq1) {
                            return rq1;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, rq0, rq1)) {
                            if (atomicReferenceFieldUpdater2.get(this) != rq0) {
                                break;
                            }
                        }
                        return rq1;
                    }
                    if (j()) {
                        return null;
                    }
                    if (obj == null) {
                        return rq1;
                    }
                    if (obj instanceof AbstractC1327Mt1) {
                        ((AbstractC1327Mt1) obj).a(rq1);
                        break;
                    }
                    if (!(obj instanceof MS1)) {
                        rq2 = rq1;
                        rq1 = (RQ0) obj;
                    } else {
                        if (rq2 != null) {
                            break;
                        }
                        rq1 = (RQ0) atomicReferenceFieldUpdater2.get(rq1);
                    }
                }
                RQ0 rq3 = ((MS1) obj).a;
                while (!atomicReferenceFieldUpdater.compareAndSet(rq2, rq1, rq3)) {
                    if (atomicReferenceFieldUpdater.get(rq2) != rq1) {
                        break;
                    }
                }
                rq1 = rq2;
            }
        }
    }

    public final void g(RQ0 rq0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            RQ0 rq1 = (RQ0) atomicReferenceFieldUpdater.get(rq0);
            if (h() != rq0) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(rq0, rq1, this)) {
                    if (j()) {
                        rq0.f();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(rq0) == rq1);
        }
    }

    public final Object h() {
        while (true) {
            Object obj = O.get(this);
            if (!(obj instanceof AbstractC1327Mt1)) {
                return obj;
            }
            ((AbstractC1327Mt1) obj).a(this);
        }
    }

    public final RQ0 i() {
        RQ0 rq0;
        Object objH = h();
        MS1 ms1 = objH instanceof MS1 ? (MS1) objH : null;
        return (ms1 == null || (rq0 = ms1.a) == null) ? (RQ0) objH : rq0;
    }

    public boolean j() {
        return h() instanceof MS1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 2;
        sb.append(new C5737lJ0(1, i, WW.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        sb.append('@');
        sb.append(WW.f(this));
        return sb.toString();
    }
}
