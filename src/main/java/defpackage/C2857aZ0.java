package defpackage;

/* JADX INFO: renamed from: aZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2857aZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C3454cm1 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2857aZ0(InterfaceC4174fU interfaceC4174fU, WU wu, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1, C3454cm1 c3454cm1, String str) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c3454cm1;
        this.V = interfaceC6123mk1;
        this.W = wu;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2857aZ0 c2857aZ0 = (C2857aZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2857aZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.V;
        String str = this.T;
        C2857aZ0 c2857aZ0 = new C2857aZ0(interfaceC4174fU, this.W, this.X, interfaceC6123mk1, this.U, str);
        c2857aZ0.S = obj;
        return c2857aZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue();
        UG2 ug2 = UG2.a;
        if (zBooleanValue) {
            String str = this.T;
            if (!AbstractC2894ag3.b(str, "scanner")) {
                C3454cm1 c3454cm1 = this.U;
                if (c3454cm1.f() != null) {
                    try {
                        U7.n(this.W, str, c3454cm1, this.X, "scanner");
                        nu1 = ug2;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    OU1.a(nu1);
                }
            }
        }
        return ug2;
    }
}
