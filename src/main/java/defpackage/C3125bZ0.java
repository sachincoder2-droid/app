package defpackage;

/* JADX INFO: renamed from: bZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3125bZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ C3454cm1 W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3125bZ0(String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, C3454cm1 c3454cm1, C5398k30 c5398k30, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = wu;
        this.W = c3454cm1;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3125bZ0 c3125bZ0 = (C3125bZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3125bZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        WU wu = this.V;
        return new C3125bZ0(this.S, (InterfaceC6123mk1) this.T, this.U, wu, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
        int iIntValue = ((Number) interfaceC6123mk1.getValue()).intValue();
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        boolean z = iIntValue > ((Number) interfaceC6123mk2.getValue()).intValue();
        interfaceC6123mk2.setValue(Integer.valueOf(((Number) interfaceC6123mk1.getValue()).intValue()));
        if (z) {
            String str = this.S;
            if (AbstractC2894ag3.b(str, "scanner")) {
                U7.n(this.V, str, this.W, this.X, "home");
            }
        }
        return UG2.a;
    }
}
