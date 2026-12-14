package defpackage;

/* JADX INFO: renamed from: aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2808aN extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WV1 T;
    public final /* synthetic */ C3076bN U;
    public final /* synthetic */ BK1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2808aN(WV1 wv1, C3076bN c3076bN, BK1 bk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wv1;
        this.U = c3076bN;
        this.V = bk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2808aN) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2808aN(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        BK1 bk1 = this.V;
        C3076bN c3076bN = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WV1 wv1 = this.T;
                this.S = 1;
                if (wv1.a(this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c3076bN.l0.g(bk1);
            B53.a(c3076bN);
            return UG2.a;
        } catch (Throwable th) {
            c3076bN.l0.g(bk1);
            B53.a(c3076bN);
            throw th;
        }
    }
}
