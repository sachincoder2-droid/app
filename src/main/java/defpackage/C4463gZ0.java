package defpackage;

/* JADX INFO: renamed from: gZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4463gZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3454cm1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4463gZ0(C3454cm1 c3454cm1, WU wu, String str, C5398k30 c5398k30, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3454cm1;
        this.V = wu;
        this.W = str;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        ((C4463gZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4463gZ0 c4463gZ0 = new C4463gZ0(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c4463gZ0.T = obj;
        return c4463gZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        C3398ca2 c3398ca2 = C2276Vw2.n;
        GD gd = new GD(this.U, wu, this.V, this.W, this.X);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, gd, this);
        return xu;
    }
}
