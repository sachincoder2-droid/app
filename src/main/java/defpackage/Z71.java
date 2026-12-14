package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Z71 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public int T;
    public /* synthetic */ String U;
    public /* synthetic */ String V;
    public final /* synthetic */ C2240Vn2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z71(C2240Vn2 c2240Vn2, InterfaceC4174fU interfaceC4174fU, int i) {
        super(3, interfaceC4174fU);
        this.S = i;
        this.W = c2240Vn2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        String str2 = (String) obj2;
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj3;
        switch (this.S) {
            case 0:
                Z71 z71 = new Z71(this.W, interfaceC4174fU, 0);
                z71.U = str;
                z71.V = str2;
                return z71.u(UG2.a);
            default:
                Z71 z72 = new Z71(this.W, interfaceC4174fU, 1);
                z72.U = str;
                z72.V = str2;
                return z72.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    String str = this.U;
                    String str2 = this.V;
                    this.U = null;
                    this.T = 1;
                    obj = C2240Vn2.q(this.W, str, str2, this);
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
            default:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    String str3 = this.U;
                    String str4 = this.V;
                    this.U = null;
                    this.T = 1;
                    obj = C2240Vn2.q(this.W, str3, str4, this);
                    if (obj == xu2) {
                        return xu2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
        }
    }
}
