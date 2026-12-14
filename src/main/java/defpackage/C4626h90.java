package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: h90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4626h90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C8322uy1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4626h90(Context context, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4626h90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4626h90(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4358g90 c4358g90 = new C4358g90(this.T, null);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c4358g90, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC6494o8.o(1, this.U);
        return UG2.a;
    }
}
