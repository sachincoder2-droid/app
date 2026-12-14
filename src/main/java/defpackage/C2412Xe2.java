package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Xe2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2412Xe2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7739sm2 U;
    public final /* synthetic */ C2505Yc V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2412Xe2(C7739sm2 c7739sm2, C2505Yc c2505Yc, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7739sm2;
        this.V = c2505Yc;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2412Xe2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2412Xe2 c2412Xe2 = new C2412Xe2(this.U, this.V, this.W, interfaceC4174fU);
        c2412Xe2.T = obj;
        return c2412Xe2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C7190qj0.b(C7190qj0.a, EnumC8377v92.Z, 0.0f, 6);
            AbstractC5030if3.f(wu, null, 0, new C2308We2(this.V, null), 3);
            C8289uq0 c8289uq0 = C8289uq0.n0;
            C7739sm2 c7739sm2 = this.U;
            List listC = c8289uq0.C(c7739sm2.d, c7739sm2.e);
            RF2 rf2H = Ea3.h(1200, 0, AbstractC6207n40.a, 2);
            GA1 ga1 = new GA1(6, listC, this.W);
            this.S = 1;
            if (AbstractC3013b73.c(0.0f, 1.0f, rf2H, ga1, this, 4) == xu) {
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
