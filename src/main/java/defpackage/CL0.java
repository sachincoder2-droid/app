package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class CL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2801aL0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CL0(C2801aL0 c2801aL0, long j, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2801aL0;
        this.U = j;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CL0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        C2801aL0 c2801aL0 = this.T;
        c2801aL0.getClass();
        if (AbstractC5030if3.h(AbstractC5651l00.b, new RK0(c2801aL0, this.U, null), this) == xu) {
            return xu;
        }
        C3639dU c3639dU = MW0.a;
        this.S = 2;
        if (MW0.c(this.V, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
