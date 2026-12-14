package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class R72 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ S72 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R72(S72 s72, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R72) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        R72 r72 = new R72(this.U, interfaceC4174fU);
        r72.T = obj;
        return r72;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s72 = this.U;
                C4273fq1 c4273fq1 = PQ.a;
                Context context = s72.a;
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new OQ(context, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            ((Boolean) obj).getClass();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
