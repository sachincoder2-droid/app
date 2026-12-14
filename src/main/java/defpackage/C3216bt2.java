package defpackage;

/* JADX INFO: renamed from: bt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3216bt2 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ C5766lQ1 V;
    public final /* synthetic */ C9493zK1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3216bt2(WU wu, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, C5766lQ1 c5766lQ1, C9493zK1 c9493zK1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = wu;
        this.T = interfaceC0139Bi0;
        this.U = interfaceC0139Bi1;
        this.V = c5766lQ1;
        this.W = c9493zK1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3216bt2) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3216bt2 c3216bt2 = new C3216bt2(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
        c3216bt2.R = obj;
        return c3216bt2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.Q;
        if (i == 0) {
            Gg3.i(obj);
            C3204bq2 c3204bq2 = (C3204bq2) this.R;
            this.Q = 1;
            obj = AbstractC4286ft2.e(c3204bq2, EnumC7881tJ1.P, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
        UG2 ug2 = UG2.a;
        WU wu = this.S;
        C9493zK1 c9493zK1 = this.W;
        if (c9489zJ1 != null) {
            c9489zJ1.a();
            AbstractC5030if3.f(wu, null, 0, new C2676Zs2(c9493zK1, null), 3);
            this.T.k(new C1935Sp1(c9489zJ1.c));
            return ug2;
        }
        AbstractC5030if3.f(wu, null, 0, new C2948at2(c9493zK1, null), 3);
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.U;
        if (interfaceC0139Bi0 == null) {
            return null;
        }
        interfaceC0139Bi0.k(new C1935Sp1(((C9489zJ1) this.V.O).c));
        return ug2;
    }
}
