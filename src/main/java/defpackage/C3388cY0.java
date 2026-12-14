package defpackage;

/* JADX INFO: renamed from: cY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3388cY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3388cY0(C5730lH1 c5730lH1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3388cY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3388cY0(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = this.U.R(this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        C6806pI1 c6806pI1 = (C6806pI1) obj;
        if (c6806pI1 == null) {
            EQ eq = AbstractC4191fY0.a;
            c6806pI1 = (C6806pI1) interfaceC6123mk2.getValue();
        }
        EQ eq2 = AbstractC4191fY0.a;
        interfaceC6123mk1.setValue(c6806pI1);
        return UG2.a;
    }
}
