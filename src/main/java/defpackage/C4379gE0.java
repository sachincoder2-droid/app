package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: gE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4379gE0 extends AbstractC1386Ni0 implements InterfaceC0659Gi0 {
    public static final C4379gE0 W = new C4379gE0(3, C5181jE0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object objZ;
        C5181jE0 c5181jE0 = (C5181jE0) obj;
        I22 i22 = (I22) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5181jE0.O;
        do {
            objZ = c5181jE0.Z();
            if (!(objZ instanceof InterfaceC1766Qz0)) {
                if (!(objZ instanceof C5752lN)) {
                    objZ = AbstractC5659l13.f(objZ);
                }
                ((H22) i22).S = objZ;
            }
            return UG2.a;
        } while (c5181jE0.s0(objZ) < 0);
        ((H22) i22).Q = AbstractC7981tg3.k(c5181jE0, false, new C3843eE0(c5181jE0, i22, 0), 3);
        return UG2.a;
    }
}
