package defpackage;

import androidx.work.CoroutineWorker;

/* JADX INFO: loaded from: classes.dex */
public final class ZU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public ZD0 S;
    public int T;
    public final /* synthetic */ ZD0 U;
    public final /* synthetic */ CoroutineWorker V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZU(ZD0 zd0, CoroutineWorker coroutineWorker, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = zd0;
        this.V = coroutineWorker;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ZU zu = (ZU) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        zu.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZU(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.S = this.U;
            this.T = 1;
            this.V.getClass();
            throw new IllegalStateException("Not implemented");
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ZD0 zd0 = this.S;
        Gg3.i(obj);
        zd0.O.j(obj);
        return UG2.a;
    }
}
