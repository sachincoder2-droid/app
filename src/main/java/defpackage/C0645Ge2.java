package defpackage;

/* JADX INFO: renamed from: Ge2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0645Ge2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0853Ie2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0645Ge2(C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0645Ge2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0645Ge2 c0645Ge2 = new C0645Ge2(this.U, interfaceC4174fU);
        c0645Ge2.T = obj;
        return c0645Ge2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C7057qE0 c7057qE0 = C0853Ie2.I;
                C0853Ie2 c0853Ie2 = this.U;
                c0853Ie2.G();
                if (((Number) c0853Ie2.z.g().getValue()).intValue() > 0) {
                    this.S = 1;
                    Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7434re2(c0853Ie2, null), this);
                    if (objH != xu) {
                        objH = ug2;
                    }
                    if (objH == xu) {
                        return xu;
                    }
                }
                return ug2;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        } catch (Throwable unused) {
        }
        return ug2;
    }
}
