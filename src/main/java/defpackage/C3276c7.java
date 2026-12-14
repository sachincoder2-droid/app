package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3276c7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ AtomicBoolean T;
    public final /* synthetic */ InterfaceC4950iN U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3276c7(AtomicBoolean atomicBoolean, XD0 xd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = atomicBoolean;
        this.U = xd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3276c7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3276c7(this.T, (XD0) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(15000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.T.set(true);
        ((C5181jE0) this.U).g(null);
        return UG2.a;
    }
}
