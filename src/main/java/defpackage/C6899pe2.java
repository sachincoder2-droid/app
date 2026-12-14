package defpackage;

/* JADX INFO: renamed from: pe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6899pe2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0853Ie2 U;
    public final /* synthetic */ C5286jd2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6899pe2(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0853Ie2;
        this.V = c5286jd2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6899pe2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6899pe2 c6899pe2 = new C6899pe2(this.U, this.V, interfaceC4174fU);
        c6899pe2.T = obj;
        return c6899pe2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0853Ie2 c0853Ie2 = this.U;
                C5286jd2 c5286jd2 = this.V;
                this.S = 1;
                if (C0853Ie2.c(c0853Ie2, c5286jd2, this) == xu) {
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
