package defpackage;

/* JADX INFO: renamed from: am2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2920am2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ TR T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC9302yd V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2920am2(TR tr, float f, RF2 rf2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = tr;
        this.U = f;
        this.V = rf2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2920am2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2920am2(this.T, this.U, (RF2) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2505Yc c2505Yc = (C2505Yc) this.T.c;
            Float f = new Float(this.U);
            this.S = 1;
            if (C2505Yc.c(c2505Yc, f, this.V, null, this, 12) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
