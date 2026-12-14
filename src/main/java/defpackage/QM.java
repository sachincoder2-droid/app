package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class QM extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC9308ye0[] T;
    public final /* synthetic */ int U;
    public final /* synthetic */ AtomicInteger V;
    public final /* synthetic */ InterfaceC8659wD W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QM(InterfaceC9308ye0[] interfaceC9308ye0Arr, int i, AtomicInteger atomicInteger, C2053Tt c2053Tt, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC9308ye0Arr;
        this.U = i;
        this.V = atomicInteger;
        this.W = c2053Tt;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((QM) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new QM(this.T, this.U, this.V, (C2053Tt) this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        AtomicInteger atomicInteger = this.V;
        InterfaceC8659wD interfaceC8659wD = this.W;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC9308ye0[] interfaceC9308ye0Arr = this.T;
                int i2 = this.U;
                InterfaceC9308ye0 interfaceC9308ye0 = interfaceC9308ye0Arr[i2];
                PM pm = new PM((C2053Tt) interfaceC8659wD, i2);
                this.S = 1;
                if (interfaceC9308ye0.b(pm, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                interfaceC8659wD.b(null);
            }
            return UG2.a;
        } catch (Throwable th) {
            if (atomicInteger.decrementAndGet() == 0) {
                interfaceC8659wD.b(null);
            }
            throw th;
        }
    }
}
