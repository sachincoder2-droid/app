package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Fk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0564Fk1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0772Hk1 Q;
    public final /* synthetic */ C0668Gk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0564Fk1(C0772Hk1 c0772Hk1, C0668Gk1 c0668Gk1, int i) {
        super(1);
        this.P = i;
        this.Q = c0772Hk1;
        this.R = c0668Gk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.f(this.R.P);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0772Hk1.h;
                C0668Gk1 c0668Gk1 = this.R;
                Object obj2 = c0668Gk1.P;
                C0772Hk1 c0772Hk1 = this.Q;
                atomicReferenceFieldUpdater.set(c0772Hk1, obj2);
                c0772Hk1.f(c0668Gk1.P);
                break;
        }
        return UG2.a;
    }
}
