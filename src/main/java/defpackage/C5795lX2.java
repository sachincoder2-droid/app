package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: lX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5795lX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5795lX2(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5795lX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5795lX2(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5527kX2 c5527kX2 = new C5527kX2(null, this.T, this.U);
            this.S = 1;
            if (AbstractC5030if3.h(executorC8203uX, c5527kX2, this) == xu) {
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
