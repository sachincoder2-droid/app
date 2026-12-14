package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public SF1 S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LG1(C5730lH1 c5730lH1, String str, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = str;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LG1(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objI;
        SF1 sf1;
        C5730lH1 c5730lH1;
        Object objH;
        C7185qi0 c7185qi0;
        XU xu = XU.O;
        int i = this.T;
        int i2 = this.W;
        String str = this.V;
        C5730lH1 c5730lH2 = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                objI = obj;
            } else if (i == 2) {
                sf1 = this.S;
                Gg3.i(obj);
                objH = obj;
                c5730lH1 = c5730lH2;
                AbstractC6065mY0 abstractC6065mY0 = (AbstractC6065mY0) objH;
                if ((sf1 instanceof QF1) && (abstractC6065mY0 instanceof C4727hY0)) {
                    c7185qi0 = new C7185qi0(c5730lH1, 7);
                    this.S = null;
                    this.T = 3;
                    C7592sE0 c7592sE0 = C5730lH1.Y;
                    if (c5730lH1.y(c7185qi0, this) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        C9209yG1 c9209yG1 = new C9209yG1(str, i2, 2);
        this.T = 1;
        objI = C5730lH1.i(this.U, 0L, c9209yG1, this, 3);
        if (objI == xu) {
            return xu;
        }
        sf1 = (SF1) objI;
        C7592sE0 c7592sE1 = C5730lH1.Y;
        c5730lH2.getClass();
        c5730lH1 = c5730lH2;
        C8941xG1 c8941xG1 = new C8941xG1(c5730lH2, str, C5730lH1.s(sf1), i2, 1);
        this.S = sf1;
        this.T = 2;
        objH = AbstractC5030if3.h(c5730lH1.u, new GG1(c8941xG1, null), this);
        if (objH == xu) {
            return xu;
        }
        AbstractC6065mY0 abstractC6065mY1 = (AbstractC6065mY0) objH;
        if (sf1 instanceof QF1) {
            c7185qi0 = new C7185qi0(c5730lH1, 7);
            this.S = null;
            this.T = 3;
            C7592sE0 c7592sE2 = C5730lH1.Y;
            if (c5730lH1.y(c7185qi0, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
