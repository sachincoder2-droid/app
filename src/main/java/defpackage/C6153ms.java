package defpackage;

import android.content.Context;
import java.io.File;
import java.security.SecureRandom;

/* JADX INFO: renamed from: ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6153ms extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6153ms(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6153ms) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6153ms c6153ms = new C6153ms(interfaceC4174fU, this.V, this.W);
        c6153ms.U = obj;
        return c6153ms;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Context context;
        C7606sH2 c7606sH2;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.U;
            Context applicationContext = this.V.getApplicationContext();
            boolean z = !(C7833t8.c.getValue() instanceof C9214yH2);
            this.U = wu;
            this.S = applicationContext;
            this.T = 1;
            Object objG = C7833t8.g(3, 8, 0L, this, applicationContext, z);
            if (objG == xu) {
                return xu;
            }
            context = applicationContext;
            obj = objG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.S;
            wu = (WU) this.U;
            Gg3.i(obj);
        }
        AH2 ah2 = (AH2) obj;
        C9214yH2 c9214yH2 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
        if (c9214yH2 == null || (c7606sH2 = c9214yH2.a) == null) {
            return new C5349js(ah2);
        }
        C7225qs c7225qsX = C8770wd3.X(this.W, c7606sH2, new SecureRandom());
        C5082is c5082is = C5082is.a;
        if (c7225qsX == null) {
            return c5082is;
        }
        AbstractC7981tg3.g(wu.i());
        if (!S72.g.d(context).F(c7225qsX.a, c7225qsX.b)) {
            return c5082is;
        }
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.y(new StringBuilder("AGENTIC key saved sealed kid="), c7606sH2.h);
        return C5082is.b;
    }
}
