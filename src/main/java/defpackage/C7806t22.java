package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: t22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7806t22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7806t22(InterfaceC4174fU interfaceC4174fU, S72 s72, Context context) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7806t22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7806t22(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        S72 s72 = this.T;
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
        if (Ue3.b(C3809e62.a(S72.g, s72.a), new C5147j62(2, null), this) == xu) {
            return xu;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C7538s22 c7538s22 = new C7538s22(null, s72, this.U);
        this.S = 2;
        if (AbstractC5030if3.h(executorC8203uX, c7538s22, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
