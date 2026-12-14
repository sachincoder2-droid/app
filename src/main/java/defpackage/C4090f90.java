package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: f90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4090f90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C8124uD0 U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4090f90(Context context, C8124uD0 c8124uD0, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c8124uD0;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4090f90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4090f90(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3822e90 c3822e90 = new C3822e90(this.T, this.U, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c3822e90, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC6494o8.o(1, this.V);
        return UG2.a;
    }
}
