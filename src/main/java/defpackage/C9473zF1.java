package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;

/* JADX INFO: renamed from: zF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9473zF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;
    public final /* synthetic */ BroadcastReceiver.PendingResult W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9473zF1(Context context, String str, BroadcastReceiver.PendingResult pendingResult, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = str;
        this.W = pendingResult;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9473zF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9473zF1 c9473zF1 = new C9473zF1(this.U, this.V, this.W, interfaceC4174fU);
        c9473zF1.T = obj;
        return c9473zF1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        BroadcastReceiver.PendingResult pendingResult = this.W;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                C5730lH1 c5730lH1K = C5730lH1.Y.k(this.U);
                String str = this.V;
                this.T = wu;
                this.S = 1;
                if (c5730lH1K.e(str, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        try {
            pendingResult.finish();
        } catch (Throwable unused2) {
        }
        return UG2.a;
    }
}
