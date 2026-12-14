package defpackage;

/* JADX INFO: renamed from: n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6221n7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ G6 U;
    public final /* synthetic */ C8890x5 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6221n7(G6 g6, C8890x5 c8890x5, long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = g6;
        this.V = c8890x5;
        this.W = j;
        this.X = j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6221n7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6221n7 c6221n7 = new C6221n7(this.U, this.V, this.W, this.X, interfaceC4174fU);
        c6221n7.T = obj;
        return c6221n7;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC4414gN interfaceC4414gN;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            G6 g6 = this.U;
            C4682hN c4682hN = g6.d;
            C8890x5 c8890x5 = this.V;
            long j = this.W;
            long j2 = this.X;
            try {
                InterfaceC0763Hi0 interfaceC0763Hi0 = (InterfaceC0763Hi0) c8890x5.c;
                Long l = new Long(j);
                Long l2 = new Long(j2);
                C8864x c8864x = new C8864x(g6, 2);
                this.T = c4682hN;
                this.S = 1;
                obj = interfaceC0763Hi0.q(l, l2, c8864x, this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC4414gN = c4682hN;
            } catch (Throwable th) {
                th = th;
                interfaceC4414gN = c4682hN;
                nu1 = new NU1(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4414gN = (InterfaceC4414gN) this.T;
            try {
                Gg3.i(obj);
            } catch (Throwable th2) {
                th = th2;
                nu1 = new NU1(th);
            }
        }
        nu1 = (EnumC4511gj) obj;
        EnumC4511gj enumC4511gj = EnumC4511gj.R;
        if (nu1 instanceof NU1) {
            nu1 = enumC4511gj;
        }
        ((C4682hN) interfaceC4414gN).j0(nu1);
        return UG2.a;
    }
}
