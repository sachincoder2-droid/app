package defpackage;

/* JADX INFO: renamed from: sG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7601sG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5730lH1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7601sG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7601sG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7601sG1 c7601sG1 = new C7601sG1(this.U, interfaceC4174fU);
        c7601sG1.T = obj;
        return c7601sG1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        C5730lH1 c5730lH1 = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.S = 1;
                obj = C5730lH1.a(c5730lH1, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (XF1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = new WF1(thA.getClass().getSimpleName());
        }
        AbstractC5030if3.f(c5730lH1.v, null, 0, new C7333rG1(c5730lH1, (XF1) nu1, null), 3);
        return UG2.a;
    }
}
