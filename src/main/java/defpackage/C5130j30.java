package defpackage;

/* JADX INFO: renamed from: j30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5130j30 extends AbstractC2352Wp2 implements InterfaceC0763Hi0 {
    public int S;
    public /* synthetic */ D9 T;
    public /* synthetic */ IU0 U;
    public /* synthetic */ EnumC5666l30 V;
    public final /* synthetic */ C5398k30 W;
    public final /* synthetic */ float X;
    public final /* synthetic */ InterfaceC9302yd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5130j30(C5398k30 c5398k30, float f, InterfaceC9302yd interfaceC9302yd, InterfaceC4174fU interfaceC4174fU) {
        super(4, interfaceC4174fU);
        this.W = c5398k30;
        this.X = f;
        this.Y = interfaceC9302yd;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C5130j30 c5130j30 = new C5130j30(this.W, this.X, this.Y, (InterfaceC4174fU) obj4);
        c5130j30.T = (D9) obj;
        c5130j30.U = (IU0) obj2;
        c5130j30.V = (EnumC5666l30) obj3;
        return c5130j30.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            D9 d9 = this.T;
            float fD = this.U.d(this.V);
            if (!Float.isNaN(fD)) {
                C4964iQ1 c4964iQ1 = new C4964iQ1();
                C5398k30 c5398k30 = this.W;
                float fH = Float.isNaN(((C8054ty1) c5398k30.a.j).h()) ? 0.0f : ((C8054ty1) c5398k30.a.j).h();
                c4964iQ1.O = fH;
                C7302r9 c7302r9 = new C7302r9(d9, c4964iQ1, 1);
                this.T = null;
                this.U = null;
                this.S = 1;
                if (AbstractC3013b73.a(fH, fD, this.X, this.Y, c7302r9, this) == xu) {
                    return xu;
                }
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
