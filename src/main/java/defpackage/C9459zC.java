package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: zC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9459zC extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2505Yc U;
    public final /* synthetic */ C7147qa2 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ C5230jQ1 X;
    public final /* synthetic */ Set Y;
    public final /* synthetic */ InterfaceC2142Up0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9459zC(C2505Yc c2505Yc, C7147qa2 c7147qa2, List list, C5230jQ1 c5230jQ1, Set set, InterfaceC2142Up0 interfaceC2142Up0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2505Yc;
        this.V = c7147qa2;
        this.W = list;
        this.X = c5230jQ1;
        this.Y = set;
        this.Z = interfaceC2142Up0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9459zC) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9459zC c9459zC = new C9459zC(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        c9459zC.T = obj;
        return c9459zC;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC5030if3.f((WU) this.T, null, 0, new C9191yC(this.W, null), 3);
            C7147qa2 c7147qa2 = this.V;
            Float f = new Float(c7147qa2.d.size() - 1);
            int iA = (int) c7147qa2.a();
            if (iA < 1) {
                iA = 1;
            }
            RF2 rf2H = Ea3.h(iA, 0, AbstractC6207n40.d, 2);
            A1 a1 = new A1(this.X, this.Y, this.Z, 9);
            this.S = 1;
            obj = C2505Yc.c(this.U, f, rf2H, a1, this, 4);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
