package defpackage;

/* JADX INFO: renamed from: aD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2770aD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3038bD1 T;
    public final /* synthetic */ C0854If U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2770aD1(C3038bD1 c3038bD1, C0854If c0854If, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3038bD1;
        this.U = c0854If;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2770aD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2770aD1 c2770aD1 = new C2770aD1(this.T, this.U, interfaceC4174fU);
        c2770aD1.S = obj;
        return c2770aD1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = Boolean.valueOf((this.T.a.getPackageManager().getApplicationInfo(this.U.a, 0).flags & 1) != 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
