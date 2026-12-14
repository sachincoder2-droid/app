package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: xw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9116xw extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC0714Gw U;
    public final /* synthetic */ InterfaceC0035Ai0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9116xw(Context context, EnumC0714Gw enumC0714Gw, QA0 qa0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = enumC0714Gw;
        this.V = qa0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9116xw) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9116xw(this.T, this.U, (QA0) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0402Dw c0402Dw = C0402Dw.a;
                Context context = this.T;
                EnumC0714Gw enumC0714Gw = this.U;
                boolean zF = C0402Dw.f(context);
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
                this.S = 1;
                obj = c0402Dw.l(context, enumC0714Gw, zF, 700L, interfaceC0035Ai0, ", dialled", this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return (MZ) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("CALL speaker NOT on — the attempt itself failed (dialled): ", th);
            return IZ.a;
        }
    }
}
