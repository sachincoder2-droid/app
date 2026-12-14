package defpackage;

/* JADX INFO: renamed from: Os2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1532Os2 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ C9493zK1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1532Os2(WU wu, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0139Bi0 interfaceC0139Bi0, C9493zK1 c9493zK1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.S = wu;
        this.T = interfaceC0659Gi0;
        this.U = interfaceC0139Bi0;
        this.V = c9493zK1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1532Os2) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1532Os2 c1532Os2 = new C1532Os2(this.S, this.T, this.U, this.V, interfaceC4174fU);
        c1532Os2.R = obj;
        return c1532Os2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3204bq2 c3204bq2;
        C9489zJ1 c9489zJ1;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        XU xu = XU.O;
        int i = this.Q;
        WU wu = this.S;
        C9493zK1 c9493zK1 = this.V;
        if (i != 0) {
            if (i == 1) {
                c3204bq2 = (C3204bq2) this.R;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c9489zJ1 = (C9489zJ1) obj;
            if (c9489zJ1 == null) {
                AbstractC5030if3.f(wu, null, 0, new C1324Ms2(c9493zK1, null), 3);
            } else {
                c9489zJ1.a();
                AbstractC5030if3.f(wu, null, 0, new C1428Ns2(c9493zK1, null), 3);
                interfaceC0139Bi0 = this.U;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(new C1935Sp1(c9489zJ1.c));
                }
            }
            return UG2.a;
        }
        Gg3.i(obj);
        c3204bq2 = (C3204bq2) this.R;
        AbstractC5030if3.f(wu, null, 0, new C1117Ks2(c9493zK1, null), 3);
        this.R = c3204bq2;
        this.Q = 1;
        obj = AbstractC4286ft2.c(c3204bq2, null, this, 3);
        if (obj == xu) {
            return xu;
        }
        C9489zJ1 c9489zJ2 = (C9489zJ1) obj;
        c9489zJ2.a();
        N20 n20 = AbstractC4286ft2.a;
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.T;
        if (interfaceC0659Gi0 != n20) {
            AbstractC5030if3.f(wu, null, 0, new C1220Ls2(interfaceC0659Gi0, c9493zK1, c9489zJ2, null), 3);
        }
        this.R = null;
        this.Q = 2;
        obj = AbstractC4286ft2.e(c3204bq2, EnumC7881tJ1.P, this);
        if (obj == xu) {
            return xu;
        }
        c9489zJ1 = (C9489zJ1) obj;
        if (c9489zJ1 == null) {
            AbstractC5030if3.f(wu, null, 0, new C1324Ms2(c9493zK1, null), 3);
        } else {
            c9489zJ1.a();
            AbstractC5030if3.f(wu, null, 0, new C1428Ns2(c9493zK1, null), 3);
            interfaceC0139Bi0 = this.U;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(new C1935Sp1(c9489zJ1.c));
            }
        }
        return UG2.a;
    }
}
