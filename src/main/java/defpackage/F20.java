package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F20 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C5766lQ1 V;
    public final /* synthetic */ H20 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F20(C5766lQ1 c5766lQ1, H20 h20, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5766lQ1;
        this.W = h20;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F20) r((InterfaceC4174fU) obj2, (InterfaceC0139Bi0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        F20 f20 = new F20(this.V, this.W, interfaceC4174fU);
        f20.U = obj;
        return f20;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C5766lQ1 c5766lQ1;
        Object obj2;
        AbstractC6197n20 abstractC6197n20;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            interfaceC0139Bi0 = (InterfaceC0139Bi0) this.U;
            c5766lQ1 = this.V;
            obj2 = c5766lQ1.O;
            if (!(obj2 instanceof C5929m20) || (obj2 instanceof C5125j20)) {
                return UG2.a;
            }
            abstractC6197n20 = null;
            C5393k20 c5393k20 = obj2 instanceof C5393k20 ? (C5393k20) obj2 : null;
            if (c5393k20 != null) {
                interfaceC0139Bi0.k(c5393k20);
            }
            InterfaceC8659wD interfaceC8659wD = this.W.h0;
            if (interfaceC8659wD != null) {
                this.U = interfaceC0139Bi0;
                this.S = c5766lQ1;
                this.T = 1;
                obj = interfaceC8659wD.n(this);
                if (obj == xu) {
                    return xu;
                }
            }
            c5766lQ1.O = abstractC6197n20;
            c5766lQ1 = this.V;
            obj2 = c5766lQ1.O;
            if (obj2 instanceof C5929m20) {
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5766lQ1 = this.S;
        interfaceC0139Bi0 = (InterfaceC0139Bi0) this.U;
        Gg3.i(obj);
        abstractC6197n20 = (AbstractC6197n20) obj;
        c5766lQ1.O = abstractC6197n20;
        c5766lQ1 = this.V;
        obj2 = c5766lQ1.O;
        if (obj2 instanceof C5929m20) {
        }
        return UG2.a;
    }
}
