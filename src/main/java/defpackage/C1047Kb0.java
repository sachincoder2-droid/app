package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Kb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1047Kb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1404Nm2 T;
    public final /* synthetic */ C9465zD1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ C2628Zg2 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047Kb0(C1404Nm2 c1404Nm2, C9465zD1 c9465zD1, C3639dU c3639dU, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1404Nm2;
        this.U = c9465zD1;
        this.V = c3639dU;
        this.W = c2628Zg2;
        this.X = context;
        this.Y = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1047Kb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2628Zg2 c2628Zg2 = this.W;
        return new C1047Kb0(this.T, this.U, (C3639dU) this.V, c2628Zg2, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0943Jb0 c0943Jb0 = new C0943Jb0(this.T, this.U, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c0943Jb0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC2190Vb0.e(this.V, this.W, this.X, this.Y);
        return UG2.a;
    }
}
