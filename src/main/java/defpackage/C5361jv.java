package defpackage;

/* JADX INFO: renamed from: jv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5361jv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7504rv U;
    public final /* synthetic */ C5592kl2 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5361jv(C7504rv c7504rv, C5592kl2 c5592kl2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7504rv;
        this.V = c5592kl2;
        this.W = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5361jv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5361jv c5361jv = new C5361jv(this.U, this.V, this.W, interfaceC4174fU);
        c5361jv.T = obj;
        return c5361jv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        C7504rv c7504rv = this.U;
        if (i != 0) {
            if (i == 1) {
                wu = (WU) this.T;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        }
        Gg3.i(obj);
        wu = (WU) this.T;
        c7504rv.getClass();
        try {
            nu1 = Boolean.valueOf(c7504rv.c.getMode() == 2);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (((Boolean) nu1).booleanValue()) {
            AbstractC3806e6.c("CALL announce skipped — call already connected");
            return ug2;
        }
        C0673Gl2 c0673Gl2 = C0673Gl2.a;
        this.T = wu;
        this.S = 1;
        obj = C0673Gl2.j(c7504rv.a, this.V, 6000L, this);
        if (obj == xu) {
            return xu;
        }
        ((Boolean) obj).getClass();
        if (!AbstractC8746wY2.j(wu)) {
            return ug2;
        }
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        C1303Mn1 c1303Mn1 = C1303Mn1.P;
        c6946pp0.getClass();
        PU puB = AbstractC1743Qt1.b(c6946pp0, c1303Mn1);
        C5093iv c5093iv = new C5093iv(c7504rv, this.W, null);
        this.T = null;
        this.S = 2;
        return AbstractC5030if3.h(puB, c5093iv, this) == xu ? xu : ug2;
    }
}
