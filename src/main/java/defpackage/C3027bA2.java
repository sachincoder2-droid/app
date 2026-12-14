package defpackage;

/* JADX INFO: renamed from: bA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3027bA2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public int S;
    public /* synthetic */ C9493zK1 T;
    public /* synthetic */ long U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C1703Qj1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3027bA2(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C1703Qj1 c1703Qj1, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.V = c3639dU;
        this.W = interfaceC6123mk1;
        this.X = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j = ((C1935Sp1) obj2).a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        C3027bA2 c3027bA2 = new C3027bA2((C3639dU) this.V, interfaceC6123mk1, this.X, (InterfaceC4174fU) obj3);
        c3027bA2.T = (C9493zK1) obj;
        c3027bA2.U = j;
        return c3027bA2.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        WU wu = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C9493zK1 c9493zK1 = this.T;
            AbstractC5030if3.f(wu, null, 0, new C2704Zz2(this.W, this.U, this.X, null), 3);
            this.S = 1;
            obj = c9493zK1.c(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC5030if3.f(wu, null, 0, new C2759aA2(this.W, ((Boolean) obj).booleanValue(), this.X, null), 3);
        return UG2.a;
    }
}
