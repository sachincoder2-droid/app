package defpackage;

/* JADX INFO: renamed from: hc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4747hc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5281jc2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4747hc2(C5281jc2 c5281jc2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5281jc2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4747hc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4747hc2 c4747hc2 = new C4747hc2(this.T, interfaceC4174fU);
        c4747hc2.S = obj;
        return c4747hc2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Q50 q50 = Q50.O;
        Gg3.i(obj);
        C5281jc2 c5281jc2 = this.T;
        try {
            nu1 = c5281jc2.c.exists() ? C5281jc2.h(AbstractC3946ed0.m(c5281jc2.c)) : q50;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? q50 : nu1;
    }
}
