package defpackage;

/* JADX INFO: renamed from: Lv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1231Lv1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9114xv1 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C8054ty1 V;
    public final /* synthetic */ EnumC0400Dv1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231Lv1(C9114xv1 c9114xv1, int i, C8054ty1 c8054ty1, EnumC0400Dv1 enumC0400Dv1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9114xv1;
        this.U = i;
        this.V = c8054ty1;
        this.W = enumC0400Dv1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C1231Lv1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1231Lv1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        QY qy;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        do {
            qy = new QY(this.T, this.U, this.V, this.W);
            this.S = 1;
        } while (X53.a(h()).k0(qy, this) != xu);
        return xu;
    }
}
