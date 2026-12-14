package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ZJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0555Fi0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZJ1(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZJ1) r((InterfaceC4174fU) obj2, (C3179bk1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        ZJ1 zj1 = new ZJ1(this.U, interfaceC4174fU);
        zj1.T = obj;
        return zj1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3179bk1 c3179bk1 = (C3179bk1) this.T;
            this.S = 1;
            obj = this.U.j(c3179bk1, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3179bk1 c3179bk2 = (C3179bk1) obj;
        ((AtomicBoolean) c3179bk2.b.P).set(true);
        return c3179bk2;
    }
}
