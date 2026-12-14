package defpackage;

/* JADX INFO: renamed from: l7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5685l7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ F6 V;
    public final /* synthetic */ H7 W;
    public final /* synthetic */ SD0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5685l7(C4883i7 c4883i7, F6 f6, H7 h7, SD0 sd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c4883i7;
        this.V = f6;
        this.W = h7;
        this.X = sd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5685l7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5685l7 c5685l7 = new C5685l7((C4883i7) this.U, this.V, this.W, this.X, interfaceC4174fU);
        c5685l7.T = obj;
        return c5685l7;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        SD0 sd0;
        Throwable th;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f((WU) this.T, null, 0, new C5417k7(this.V, this.W, this.X, null), 3);
            try {
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.U;
                this.T = c2020Tk2F;
                this.S = 1;
                Object objK = interfaceC0139Bi0.k(this);
                if (objK == xu) {
                    return xu;
                }
                sd0 = c2020Tk2F;
                obj = objK;
            } catch (Throwable th2) {
                sd0 = c2020Tk2F;
                th = th2;
                sd0.g(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sd0 = (SD0) this.T;
            try {
                Gg3.i(obj);
            } catch (Throwable th3) {
                th = th3;
                sd0.g(null);
                throw th;
            }
        }
        AbstractC0660Gi1 abstractC0660Gi1 = (AbstractC0660Gi1) obj;
        sd0.g(null);
        return abstractC0660Gi1;
    }
}
