package defpackage;

/* JADX INFO: renamed from: pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6891pd extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ OE2 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6891pd(OE2 oe2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = oe2;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6891pd) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6891pd c6891pd = new C6891pd(this.U, (InterfaceC6123mk1) this.V, interfaceC4174fU);
        c6891pd.T = obj;
        return c6891pd;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9229yL1 c9229yL1 = (C9229yL1) this.T;
            OE2 oe2 = this.U;
            C0539Fe0 c0539Fe0Q = T03.q(new C6623od(oe2, 0));
            C8642w9 c8642w9 = new C8642w9(c9229yL1, oe2, (InterfaceC6123mk1) this.V, 1);
            this.S = 1;
            if (c0539Fe0Q.b(c8642w9, this) == xu) {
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
