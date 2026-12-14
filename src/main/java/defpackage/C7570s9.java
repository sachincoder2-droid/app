package defpackage;

/* JADX INFO: renamed from: s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7570s9 extends AbstractC2352Wp2 implements InterfaceC0763Hi0 {
    public int S;
    public /* synthetic */ D9 T;
    public /* synthetic */ IU0 U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C9274yW2 W;
    public final /* synthetic */ float X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7570s9(C9274yW2 c9274yW2, float f, InterfaceC4174fU interfaceC4174fU) {
        super(4, interfaceC4174fU);
        this.W = c9274yW2;
        this.X = f;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C7570s9 c7570s9 = new C7570s9(this.W, this.X, (InterfaceC4174fU) obj4);
        c7570s9.T = (D9) obj;
        c7570s9.U = (IU0) obj2;
        c7570s9.V = obj3;
        return c7570s9.u(UG2.a);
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
                C9274yW2 c9274yW2 = this.W;
                float fH = Float.isNaN(((C8054ty1) c9274yW2.j).h()) ? 0.0f : ((C8054ty1) c9274yW2.j).h();
                c4964iQ1.O = fH;
                C7302r9 c7302r9 = new C7302r9(d9, c4964iQ1, 0);
                this.T = null;
                this.U = null;
                this.S = 1;
                if (AbstractC3013b73.a(fH, fD, this.X, (InterfaceC9302yd) c9274yW2.c, c7302r9, this) == xu) {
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
