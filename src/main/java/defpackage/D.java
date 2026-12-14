package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ H T;
    public final /* synthetic */ BK1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(H h, BK1 bk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h;
        this.U = bk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new D(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1703Qj1 c1703Qj1 = this.T.d0;
            if (c1703Qj1 != null) {
                CK1 ck1 = new CK1(this.U);
                this.S = 1;
                if (c1703Qj1.a(ck1, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
