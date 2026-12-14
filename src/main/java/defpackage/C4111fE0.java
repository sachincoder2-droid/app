package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: fE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4111fE0 extends AbstractC3975ej {
    public final RQ0 b;
    public RQ0 c;
    public final /* synthetic */ C5181jE0 d;
    public final /* synthetic */ Object e;

    public C4111fE0(RQ0 rq0, C5181jE0 c5181jE0, InterfaceC1766Qz0 interfaceC1766Qz0) {
        this.d = c5181jE0;
        this.e = interfaceC1766Qz0;
        this.b = rq0;
    }

    @Override // defpackage.AbstractC3975ej
    public final void b(Object obj, Object obj2) {
        RQ0 rq0 = (RQ0) obj;
        boolean z = obj2 == null;
        RQ0 rq1 = this.b;
        RQ0 rq2 = z ? rq1 : this.c;
        if (rq2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = RQ0.O;
            while (!atomicReferenceFieldUpdater.compareAndSet(rq0, this, rq2)) {
                if (atomicReferenceFieldUpdater.get(rq0) != this) {
                    return;
                }
            }
            if (z) {
                rq1.g(this.c);
            }
        }
    }

    @Override // defpackage.AbstractC3975ej
    public final C2659Zo1 c(Object obj) {
        if (this.d.Z() == this.e) {
            return null;
        }
        return AbstractC8606w13.a;
    }
}
