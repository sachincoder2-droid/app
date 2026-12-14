package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: iE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4915iE0 extends AbstractC1386Ni0 implements InterfaceC0659Gi0 {
    public static final C4915iE0 W = new C4915iE0(3, C5181jE0.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C5181jE0 c5181jE0 = (C5181jE0) obj;
        I22 i22 = (I22) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5181jE0.O;
        while (true) {
            Object objZ = c5181jE0.Z();
            if (!(objZ instanceof InterfaceC1766Qz0)) {
                z = false;
                break;
            }
            if (c5181jE0.s0(objZ) >= 0) {
                z = true;
                break;
            }
        }
        UG2 ug2 = UG2.a;
        if (z) {
            ((H22) i22).Q = AbstractC7981tg3.k(c5181jE0, false, new C3843eE0(c5181jE0, i22, 1), 3);
        } else {
            ((H22) i22).S = ug2;
        }
        return ug2;
    }
}
