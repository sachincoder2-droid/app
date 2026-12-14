package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class O32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC2142Up0 T;
    public final /* synthetic */ C2505Yc U;
    public final /* synthetic */ InterfaceC2232Vl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O32(InterfaceC2142Up0 interfaceC2142Up0, C2505Yc c2505Yc, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC2142Up0;
        this.U = c2505Yc;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((O32) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new O32(this.T, this.U, (InterfaceC6123mk1) this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Float f;
        RF2 rf2H;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorService executorService = S32.b;
            if (((C4335g42) this.V.getValue()).a == EnumC6246nC1.R) {
                ((C3046bF1) this.T).a(0);
                Float f2 = new Float(0.6f);
                this.S = 1;
                if (this.U.e(this, f2) == xu) {
                    return xu;
                }
                f = new Float(0.0f);
                rf2H = Ea3.h(450, 0, null, 6);
                this.S = 2;
                if (C2505Yc.c(this.U, f, rf2H, null, this, 12) == xu) {
                    return xu;
                }
            }
        } else if (i == 1) {
            Gg3.i(obj);
            f = new Float(0.0f);
            rf2H = Ea3.h(450, 0, null, 6);
            this.S = 2;
            if (C2505Yc.c(this.U, f, rf2H, null, this, 12) == xu) {
                return xu;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
