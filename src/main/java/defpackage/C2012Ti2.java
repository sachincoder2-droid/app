package defpackage;

/* JADX INFO: renamed from: Ti2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2012Ti2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ C2628Zg2 X;
    public final /* synthetic */ C6887pc0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2012Ti2(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, C2628Zg2 c2628Zg2, C6887pc0 c6887pc0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = interfaceC6123mk1;
        this.W = c3639dU;
        this.X = c2628Zg2;
        this.Y = c6887pc0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2012Ti2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2012Ti2(this.U, this.V, (C3639dU) this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk2 = this.V;
            this.S = interfaceC6123mk2;
            this.T = 1;
            Object objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(S72.g, this.U.a).P).d(), 10), this);
            if (objD == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = objD;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((String) obj);
        AbstractC4321g13.g(this.W, this.X, this.Y);
        return UG2.a;
    }
}
