package defpackage;

/* JADX INFO: renamed from: Pi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1595Pi1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C2323Wi1 T;
    public int U;
    public final /* synthetic */ C2323Wi1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1595Pi1(C2323Wi1 c2323Wi1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c2323Wi1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1595Pi1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1595Pi1(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        C2323Wi1 c2323Wi1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C2323Wi1 c2323Wi2 = this.V;
            c0772Hk1 = c2323Wi2.X;
            this.S = c0772Hk1;
            this.T = c2323Wi2;
            this.U = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            c2323Wi1 = c2323Wi2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2323Wi1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            if (!c2323Wi1.Z) {
                c2323Wi1.k();
            }
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
