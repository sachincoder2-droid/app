package defpackage;

/* JADX INFO: renamed from: Zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2609Zc extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ C2505Yc U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2609Zc(Object obj, C2505Yc c2505Yc, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = obj;
        this.U = c2505Yc;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2609Zc) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2609Zc(this.T, this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C2505Yc c2505Yc = this.U;
        if (i == 0) {
            Gg3.i(obj);
            if (!AbstractC2894ag3.b(this.T, c2505Yc.e.getValue())) {
                C0149Bk2 c0149Bk2 = AbstractC3143bd.a;
                InterfaceC9302yd interfaceC9302yd = (InterfaceC9302yd) this.V.getValue();
                this.S = 1;
                if (C2505Yc.c(this.U, this.T, interfaceC9302yd, null, this, 12) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C0149Bk2 c0149Bk3 = AbstractC3143bd.a;
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.W.getValue();
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(c2505Yc.d());
        }
        return UG2.a;
    }
}
