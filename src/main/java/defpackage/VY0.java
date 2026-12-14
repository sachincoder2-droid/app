package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C9354yo1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VY0(C9354yo1 c9354yo1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c9354yo1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VY0 vy0 = new VY0(this.U, interfaceC4174fU);
        vy0.T = obj;
        return vy0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C9354yo1 c9354yo1 = this.U;
                this.S = 1;
                C7592sE0 c7592sE0 = C9354yo1.k;
                if (c9354yo1.b(false, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
