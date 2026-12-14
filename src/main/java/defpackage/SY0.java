package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SY0(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SY0(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        S72 s72 = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            }
            interfaceC6123mk1.setValue(Integer.valueOf(((Number) obj).intValue()));
            return UG2.a;
        }
        Gg3.i(obj);
        this.T = 1;
        obj = AbstractC7301r83.d(s72.f, this);
        if (obj == xu) {
            return xu;
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.V.setValue(c4205fb1.h);
        this.W.setValue(c4205fb1.H);
        InterfaceC6123mk1 interfaceC6123mk2 = this.X;
        this.S = interfaceC6123mk2;
        this.T = 2;
        Object objC = s72.C(this);
        if (objC == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        obj = objC;
        interfaceC6123mk1.setValue(Integer.valueOf(((Number) obj).intValue()));
        return UG2.a;
    }
}
