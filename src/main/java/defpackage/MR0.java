package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2505Yc U;
    public final /* synthetic */ int V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MR0(C2505Yc c2505Yc, int i, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2505Yc;
        this.V = i;
        this.W = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MR0 mr0 = new MR0(this.U, this.V, this.W, interfaceC4174fU);
        mr0.T = obj;
        return mr0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC5030if3.f((WU) this.T, null, 0, new LR0(this.W, null), 3);
            int i2 = this.V;
            Float f = new Float(i2);
            RF2 rf2H = Ea3.h(i2, 0, AbstractC6207n40.d, 2);
            this.S = 1;
            if (C2505Yc.c(this.U, f, rf2H, null, this, 12) == xu) {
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
