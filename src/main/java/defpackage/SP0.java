package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SP0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ C8322uy1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SP0(C5730lH1 c5730lH1, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
        this.U = str;
        this.V = interfaceC0035Ai0;
        this.W = c8322uy1;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SP0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SP0(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.S;
        C5730lH1 c5730lH1 = this.T;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            int iH = this.W.h();
            this.S = 1;
            obj = c5730lH1.A(iH, this, this.U);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        NF1 nf1 = (NF1) obj;
        this.X.setValue(Boolean.FALSE);
        FW1 fw1 = (FW1) c5730lH1.i.O.getValue();
        if (fw1 == null) {
            z = false;
        } else if (fw1.h != GW1.LOBBY || ((str = nf1.b) != null && !AbstractC2894ag3.b(fw1.a, str))) {
            z = false;
        }
        SF1 sf1 = nf1.a;
        if (!(sf1 instanceof QF1) || (nf1.b == null && !z)) {
            this.Y.setValue(sf1);
        } else {
            this.V.a();
        }
        return UG2.a;
    }
}
