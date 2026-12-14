package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class DZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DZ0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DZ0(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1281Mi c1281Mi = C1281Mi.a;
            Context context = this.T;
            synchronized (c1281Mi) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1385Ni c1385NiE = C1281Mi.e(context);
                long j = c1385NiE.g;
                if (j == 0 || jCurrentTimeMillis - j >= 86400000 || j - jCurrentTimeMillis > 86400000) {
                    C1281Mi.f(context, C1385Ni.a(c1385NiE, 0, 0L, 0L, 0, 0, 0L, jCurrentTimeMillis, 0L, 0L, 447));
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("ASSISTANT nudge shown via=card count=" + c1385NiE.a);
                }
            }
            this.S = 1;
            if (R03.b(8000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.U.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
