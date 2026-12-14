package defpackage;

/* JADX INFO: renamed from: xi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9060xi0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public String T;
    public int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9060xi0(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
        this.W = interfaceC0139Bi0;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9060xi0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9060xi0(this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        String str;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            interfaceC6123mk1 = this.X;
            this.S = interfaceC6123mk1;
            String str2 = this.V;
            this.T = str2;
            this.U = 1;
            Object objK = this.W.k(this);
            if (objK == xu) {
                return xu;
            }
            str = str2;
            obj = objK;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.T;
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue(new C5911ly1(str, obj));
        return UG2.a;
    }
}
