package defpackage;

/* JADX INFO: renamed from: Wa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2291Wa1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3937eb1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2291Wa1(C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2291Wa1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2291Wa1(this.T, interfaceC4174fU);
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
            C3937eb1 c3937eb1 = this.T;
            if (System.currentTimeMillis() >= c3937eb1.p.g && !c3937eb1.g0.i0()) {
                return UG2.a;
            }
            this.S = 1;
        } while (R03.b(100L, this) != xu);
        return xu;
    }
}
