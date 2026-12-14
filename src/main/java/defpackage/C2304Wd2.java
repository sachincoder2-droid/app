package defpackage;

/* JADX INFO: renamed from: Wd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2304Wd2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0853Ie2 U;
    public final /* synthetic */ C5766lQ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2304Wd2(C0853Ie2 c0853Ie2, C5766lQ1 c5766lQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0853Ie2;
        this.V = c5766lQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2304Wd2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2304Wd2 c2304Wd2 = new C2304Wd2(this.U, this.V, interfaceC4174fU);
        c2304Wd2.T = obj;
        return c2304Wd2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0853Ie2 c0853Ie2 = this.U;
                C5286jd2 c5286jd2 = (C5286jd2) this.V.O;
                this.S = 1;
                C7057qE0 c7057qE0 = C0853Ie2.I;
                obj = c0853Ie2.J(c5286jd2, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
