package defpackage;

/* JADX INFO: renamed from: z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9436z7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ H7 T;
    public final /* synthetic */ C8890x5 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ InterfaceC4414gN Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9436z7(H7 h7, C8890x5 c8890x5, String str, long j, long j2, C4682hN c4682hN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h7;
        this.U = c8890x5;
        this.V = str;
        this.W = j;
        this.X = j2;
        this.Y = c4682hN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9436z7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9436z7(this.T, this.U, this.V, this.W, this.X, (C4682hN) this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9168y7 c9168y7 = new C9168y7((C4682hN) this.Y, null);
            this.S = 1;
            obj = AbstractC6885pb3.q(400L, c9168y7, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        Float f = (Float) obj;
        if (!this.T.t0) {
            this.T.C0(this.U, this.V, this.W, this.X, false, f);
        }
        return UG2.a;
    }
}
