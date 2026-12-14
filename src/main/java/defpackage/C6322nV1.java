package defpackage;

import android.os.SystemClock;

/* JADX INFO: renamed from: nV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6322nV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8590vy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6322nV1(C8590vy1 c8590vy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8590vy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6322nV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6322nV1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        do {
            this.T.i(SystemClock.elapsedRealtime());
            this.S = 1;
        } while (R03.b(500L, this) != xu);
        return xu;
    }
}
