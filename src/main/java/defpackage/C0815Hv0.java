package defpackage;

/* JADX INFO: renamed from: Hv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0815Hv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C1750Qv0 T;
    public long U;
    public int V;
    public final /* synthetic */ C1750Qv0 W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0815Hv0(C1750Qv0 c1750Qv0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c1750Qv0;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0815Hv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0815Hv0(this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        C1750Qv0 c1750Qv0;
        long j;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C1750Qv0 c1750Qv1 = this.W;
            c0772Hk1 = c1750Qv1.j;
            this.S = c0772Hk1;
            this.T = c1750Qv1;
            long j2 = this.X;
            this.U = j2;
            this.V = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            c1750Qv0 = c1750Qv1;
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.U;
            c1750Qv0 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            C1750Qv0.b(c1750Qv0);
            boolean zC = C1750Qv0.c(c1750Qv0, j);
            c1750Qv0.f();
            return Boolean.valueOf(zC);
        } finally {
            c0772Hk1.f(null);
        }
    }
}
