package defpackage;

/* JADX INFO: renamed from: vi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8524vi0 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S = 1;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5730lH1 V;
    public final /* synthetic */ C3971ei0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8524vi0(C5730lH1 c5730lH1, C3971ei0 c3971ei0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.V = c5730lH1;
        this.W = c3971ei0;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C8524vi0(this.V, this.W, this.U, interfaceC4174fU).u(UG2.a);
            default:
                return new C8524vi0(this.U, this.V, this.W, interfaceC4174fU).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5730lH1 c5730lH1 = this.V;
        C3971ei0 c3971ei0 = this.W;
        String str = this.U;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    XI1 xi1 = new XI1(c3971ei0.a, c3971ei0.b);
                    this.T = 1;
                    C7592sE0 c7592sE0 = C5730lH1.Y;
                    obj = c5730lH1.I(xi1, str, null, this);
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
                    if (AbstractC2894ag3.b(str, "block")) {
                        XI1 xi2 = new XI1(c3971ei0.a, c3971ei0.b);
                        this.T = 1;
                        obj = c5730lH1.g(xi2, this);
                        if (obj == xu) {
                            return xu;
                        }
                    } else {
                        String str2 = c3971ei0.a;
                        this.T = 2;
                        obj = c5730lH1.D(str2, this);
                        if (obj == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i2 != 1 && i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return (SF1) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8524vi0(String str, C5730lH1 c5730lH1, C3971ei0 c3971ei0, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.U = str;
        this.V = c5730lH1;
        this.W = c3971ei0;
    }
}
