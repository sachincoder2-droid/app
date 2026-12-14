package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R20 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ S20 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R20(S20 s20, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s20;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R20) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        R20 r20 = new R20(this.U, this.V, interfaceC4174fU);
        r20.T = obj;
        return r20;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            S20 s20 = this.U;
            InterfaceC0659Gi0 interfaceC0659Gi0 = s20.p0;
            boolean z = s20.q0;
            long jF = C5475kK2.f(z ? -1.0f : 1.0f, this.V);
            EnumC1855Rv1 enumC1855Rv1 = s20.m0;
            N20 n20 = O20.a;
            Float f = new Float(enumC1855Rv1 == EnumC1855Rv1.O ? C5475kK2.c(jF) : C5475kK2.b(jF));
            this.S = 1;
            if (interfaceC0659Gi0.i(wu, f, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
