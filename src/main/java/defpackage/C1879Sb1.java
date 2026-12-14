package defpackage;

/* JADX INFO: renamed from: Sb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1879Sb1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2191Vb1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879Sb1(C2191Vb1 c2191Vb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2191Vb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1879Sb1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1879Sb1 c1879Sb1 = new C1879Sb1(this.U, interfaceC4174fU);
        c1879Sb1.T = obj;
        return c1879Sb1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C8682wI2 c8682wI2K = C8682wI2.m.k(this.U.a);
                this.S = 1;
                obj = c8682wI2K.d(true, this);
                if (obj == xu) {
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
