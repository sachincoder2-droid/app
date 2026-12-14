package defpackage;

/* JADX INFO: renamed from: yC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9193yC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C8682wI2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9193yC1(C8682wI2 c8682wI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8682wI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9193yC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9193yC1 c9193yC1 = new C9193yC1(this.U, interfaceC4174fU);
        c9193yC1.T = obj;
        return c9193yC1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C8682wI2 c8682wI2 = this.U;
                this.S = 1;
                obj = c8682wI2.d(true, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (C4665hI2) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
