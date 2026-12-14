package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Hb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0735Hb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1404Nm2 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0735Hb0(C1404Nm2 c1404Nm2, C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1404Nm2;
        this.U = c3639dU;
        this.V = c2628Zg2;
        this.W = context;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0735Hb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2628Zg2 c2628Zg2 = this.V;
        return new C0735Hb0(this.T, (C3639dU) this.U, c2628Zg2, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0631Gb0 c0631Gb0 = new C0631Gb0(this.T, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c0631Gb0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC2190Vb0.e(this.U, this.V, this.W, this.X);
        return UG2.a;
    }
}
