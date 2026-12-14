package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class IM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IM2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, Context context) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = interfaceC6123mk1;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        IM2 im2 = new IM2(interfaceC4174fU, this.V, this.U, this.W);
        im2.T = obj;
        return im2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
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
            WU wu = (WU) this.T;
            S72 s72 = this.U;
            String strD = s72.D("agentic_llm_key_hint");
            if (strD == null) {
                strD = "";
            }
            if (strD.length() == 0) {
                String strD2 = s72.D("agentic_llm_api_key");
                strD = AbstractC5868ln2.q0(4, strD2 != null ? strD2 : "");
            }
            ArrayList arrayList = AbstractC6827pN2.a;
            this.V.setValue(strD);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            HM2 hm2 = new HM2(this.W, null);
            this.T = wu;
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, hm2, this);
            if (obj == xu) {
                return xu;
            }
            if (((Boolean) obj).booleanValue()) {
                Context context = this.W;
                C7833t8 c7833t8 = C7833t8.a;
                this.T = null;
                this.S = 2;
                obj = C7833t8.g(3, 12, 0L, this, context, false);
                if (obj == xu) {
                    return xu;
                }
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
