package defpackage;

/* JADX INFO: renamed from: zG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9477zG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9477zG1(C5730lH1 c5730lH1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9477zG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9477zG1 c9477zG1 = new C9477zG1(this.U, this.V, interfaceC4174fU);
        c9477zG1.T = obj;
        return c9477zG1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C5730lH1 c5730lH1 = this.U;
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.V;
                this.S = 1;
                obj = C5730lH1.i(c5730lH1, 0L, interfaceC0139Bi0, this, 3);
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
