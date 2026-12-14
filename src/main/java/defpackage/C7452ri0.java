package defpackage;

/* JADX INFO: renamed from: ri0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7452ri0 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ ED0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7452ri0(C5730lH1 c5730lH1, ED0 ed0, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.U = c5730lH1;
        this.V = ed0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C7452ri0(this.U, this.V, interfaceC4174fU, 0).u(UG2.a);
            default:
                return new C7452ri0(this.U, this.V, interfaceC4174fU, 1).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ED0 ed0 = this.V;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    String str = ed0.a;
                    this.T = 1;
                    C7592sE0 c7592sE0 = C5730lH1.Y;
                    obj = this.U.d(str, false, 0L, this);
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
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    String str2 = ed0.a;
                    this.T = 1;
                    obj = this.U.j(str2, this);
                    if (obj == xu) {
                        return xu;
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
