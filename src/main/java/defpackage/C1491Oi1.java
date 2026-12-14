package defpackage;

/* JADX INFO: renamed from: Oi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1491Oi1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C2323Wi1 T;
    public C0764Hi1 U;
    public int V;
    public final /* synthetic */ C2323Wi1 W;
    public final /* synthetic */ C0764Hi1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1491Oi1(C2323Wi1 c2323Wi1, C0764Hi1 c0764Hi1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c2323Wi1;
        this.X = c0764Hi1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1491Oi1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1491Oi1(this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2323Wi1 c2323Wi1;
        C0772Hk1 c0772Hk1;
        C0764Hi1 c0764Hi1;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c2323Wi1 = this.W;
            C0772Hk1 c0772Hk2 = c2323Wi1.X;
            C0764Hi1 c0764Hi2 = this.X;
            this.S = c0772Hk2;
            this.T = c2323Wi1;
            this.U = c0764Hi2;
            this.V = 1;
            if (c0772Hk2.d(this, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
            c0764Hi1 = c0764Hi2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0764Hi1 = this.U;
            c2323Wi1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            if (c2323Wi1.Y == c0764Hi1) {
                c2323Wi1.g(c0764Hi1);
                if (!c2323Wi1.Z) {
                    c2323Wi1.k();
                }
            }
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
