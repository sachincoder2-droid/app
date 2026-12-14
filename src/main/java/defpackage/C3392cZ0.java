package defpackage;

/* JADX INFO: renamed from: cZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3392cZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ C3454cm1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3392cZ0(C5730lH1 c5730lH1, C3454cm1 c3454cm1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = c3454cm1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C3392cZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3392cZ0 c3392cZ0 = new C3392cZ0(this.U, this.V, interfaceC4174fU);
        c3392cZ0.T = obj;
        return c3392cZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            XN1 xn1 = this.U.q;
            C8488vb c8488vb = new C8488vb(this.V, wu);
            this.S = 1;
            if (xn1.O.b(c8488vb, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
