package defpackage;

/* JADX INFO: renamed from: g01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4314g01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ float U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ C5398k30 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4314g01(float f, WU wu, C5398k30 c5398k30, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = f;
        this.V = wu;
        this.W = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4314g01) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4314g01 c4314g01 = new C4314g01(this.U, this.V, this.W, interfaceC4174fU);
        c4314g01.T = obj;
        return c4314g01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C4964iQ1 c4964iQ1 = new C4964iQ1();
            C2650Zm0 c2650Zm0 = new C2650Zm0(c4964iQ1, 22);
            C3511d01 c3511d01 = new C3511d01(c4964iQ1, 0);
            C3511d01 c3511d02 = new C3511d01(c4964iQ1, 1);
            C4046f01 c4046f01 = new C4046f01(c4964iQ1, this.U, this.V, this.W);
            this.S = 1;
            float f = AbstractC9144y20.a;
            Object objD = B93.d(c3738dq2, new C8340v20(c2650Zm0, c4046f01, c3511d01, c3511d02, null), this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
