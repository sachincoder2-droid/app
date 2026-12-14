package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C3971ei0 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CF1(C5730lH1 c5730lH1, String str, C3971ei0 c3971ei0, String str2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
        this.U = str;
        this.V = c3971ei0;
        this.W = str2;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CF1(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3971ei0 c3971ei0 = this.V;
            String str = c3971ei0 != null ? c3971ei0.b : null;
            if (str == null) {
                str = "";
            }
            XI1 xi1 = new XI1(this.U, str);
            this.S = 1;
            C7592sE0 c7592sE0 = C5730lH1.Y;
            obj = this.T.I(xi1, this.W, null, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        SF1 sf1 = (SF1) obj;
        this.X.setValue((sf1 instanceof QF1) ^ true ? sf1 : null);
        return UG2.a;
    }
}
