package defpackage;

/* JADX INFO: renamed from: Ee1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0436Ee1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0436Ee1(InterfaceC0659Gi0 interfaceC0659Gi0, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0659Gi0;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0436Ee1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0436Ee1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            LQ1 lq1 = G00.a;
            String strI = AbstractC1329Mu.i(this.V, "]\n", AbstractC5868ln2.p0(12000, G00.b(this.W)), new StringBuilder("["));
            this.S = 1;
            obj = this.T.i(this.U, strI, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
