package defpackage;

/* JADX INFO: renamed from: Xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2489Xy extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public int T;
    public final /* synthetic */ YO1 U;
    public final /* synthetic */ C5766lQ1 V;
    public final /* synthetic */ C5109iz W;
    public final /* synthetic */ C6014mL1 X;
    public final /* synthetic */ C1865Ry Y;
    public final /* synthetic */ InterfaceC4414gN Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2489Xy(YO1 yo1, C5766lQ1 c5766lQ1, C5109iz c5109iz, C6014mL1 c6014mL1, C1865Ry c1865Ry, InterfaceC4414gN interfaceC4414gN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = yo1;
        this.V = c5766lQ1;
        this.W = c5109iz;
        this.X = c6014mL1;
        this.Y = c1865Ry;
        this.Z = interfaceC4414gN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2489Xy) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2489Xy(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5766lQ1 c5766lQ1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.U.close();
            this.W.getClass();
            C2385Wy c2385Wy = new C2385Wy(this.Z, null);
            C5766lQ1 c5766lQ2 = this.V;
            this.S = c5766lQ2;
            this.T = 1;
            obj = AbstractC6885pb3.q(4000L, c2385Wy, this);
            if (obj == xu) {
                return xu;
            }
            c5766lQ1 = c5766lQ2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5766lQ1 = this.S;
            Gg3.i(obj);
        }
        c5766lQ1.O = obj;
        this.X.e();
        this.Y.c();
        return UG2.a;
    }
}
