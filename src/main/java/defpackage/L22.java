package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2505Yc T;
    public final /* synthetic */ float U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC5173jC0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L22(C2505Yc c2505Yc, float f, boolean z, InterfaceC5173jC0 interfaceC5173jC0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2505Yc;
        this.U = f;
        this.V = z;
        this.W = interfaceC5173jC0;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((L22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new L22(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC5173jC0 interfaceC5173jC0 = this.W;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        if (i == 0) {
            Gg3.i(obj);
            C2505Yc c2505Yc = this.T;
            float f = ((K10) c2505Yc.e.getValue()).O;
            float f2 = this.U;
            if (!K10.a(f, f2)) {
                if (this.V) {
                    InterfaceC5173jC0 interfaceC5173jC1 = (InterfaceC5173jC0) interfaceC6123mk1.getValue();
                    this.S = 2;
                    if (L40.a(c2505Yc, f2, interfaceC5173jC1, interfaceC5173jC0, this) == xu) {
                        return xu;
                    }
                } else {
                    K10 k10 = new K10(f2);
                    this.S = 1;
                    if (c2505Yc.e(this, k10) == xu) {
                        return xu;
                    }
                }
            }
            return UG2.a;
        }
        if (i != 1 && i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        interfaceC6123mk1.setValue(interfaceC5173jC0);
        return UG2.a;
    }
}
