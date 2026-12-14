package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P02 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC9302yd V;
    public final /* synthetic */ C4964iQ1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P02(float f, InterfaceC9302yd interfaceC9302yd, C4964iQ1 c4964iQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = f;
        this.V = interfaceC9302yd;
        this.W = c4964iQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((P02) r((InterfaceC4174fU) obj2, (T02) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        P02 p02 = new P02(this.U, this.V, this.W, interfaceC4174fU);
        p02.T = obj;
        return p02;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int i2 = 1;
            GA1 ga1 = new GA1(i2, this.W, (T02) this.T);
            this.S = 1;
            if (AbstractC3013b73.c(0.0f, this.U, this.V, ga1, this, 4) == xu) {
                return xu;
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
