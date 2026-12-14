package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ C3454cm1 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XY0(InterfaceC4174fU interfaceC4174fU, WU wu, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1, C3454cm1 c3454cm1, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = interfaceC6123mk1;
        this.V = c3454cm1;
        this.W = wu;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3454cm1 c3454cm1 = this.V;
        return new XY0(interfaceC4174fU, this.W, this.X, (InterfaceC6123mk1) this.U, c3454cm1, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        String str = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (AbstractC8517vg3.c(str, ((Boolean) ((InterfaceC6123mk1) this.U).getValue()).booleanValue(), false) != 3) {
                return ug2;
            }
            this.S = 1;
            if (R03.b(400L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        U7.m(this.W, this.X, this.V, str);
        return ug2;
    }
}
