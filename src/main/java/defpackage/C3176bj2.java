package defpackage;

/* JADX INFO: renamed from: bj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3176bj2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6887pc0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ WU d0;
    public final /* synthetic */ C2628Zg2 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3176bj2(C6887pc0 c6887pc0, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6887pc0;
        this.U = str;
        this.V = str2;
        this.W = i;
        this.X = z;
        this.Y = z2;
        this.Z = z3;
        this.a0 = z4;
        this.b0 = interfaceC6123mk1;
        this.c0 = interfaceC6123mk2;
        this.d0 = wu;
        this.e0 = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3176bj2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3176bj2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2908aj2 c2908aj2 = new C2908aj2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c2908aj2, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.b0.setValue(Boolean.FALSE);
        this.c0.setValue(null);
        AbstractC4321g13.g(this.d0, this.e0, this.T);
        return UG2.a;
    }
}
