package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class X5 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2736a6 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X5(C2736a6 c2736a6, String str, String str2, List list, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2736a6;
        this.U = str;
        this.V = str2;
        this.W = list;
        this.X = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((X5) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new X5(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            try {
                try {
                    if (i == 0) {
                        Gg3.i(obj);
                        C2736a6 c2736a6 = this.T;
                        String str = this.U;
                        String str2 = this.V;
                        List list = this.W;
                        String str3 = this.X;
                        this.S = 1;
                        Set set = C2736a6.l;
                        if (c2736a6.v(str, str2, list, str3, this) == xu) {
                            return xu;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                } catch (Exception e) {
                    C2736a6 c2736a7 = this.T;
                    C3004b6 c3004b6 = c2736a7.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                    }
                    C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 5, "Error: " + e.getMessage(), null, null, 51);
                    c2736a7.i = c3004b6A;
                    MayaForegroundService.T6.i(c3004b6A);
                    this.T.g.j(Boolean.FALSE, "Task beech me ruk gaya: " + e.getMessage());
                }
                this.T.j = null;
                return UG2.a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            this.T.j = null;
            throw th;
        }
    }
}
