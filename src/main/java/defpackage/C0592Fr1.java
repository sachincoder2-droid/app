package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Fr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0592Fr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0592Fr1(Context context, String str, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0592Fr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0592Fr1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        String str = this.U;
        try {
            if (i != 0) {
                try {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                } catch (Throwable th) {
                    C0696Gr1.c.set(false);
                    throw th;
                }
            } else {
                Gg3.i(obj);
                C0696Gr1 c0696Gr1 = C0696Gr1.a;
                Context context = this.T;
                long j = this.V;
                this.S = 1;
                if (C0696Gr1.a(context, str, j, this) == xu) {
                    return xu;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th2) {
            C0696Gr1 c0696Gr2 = C0696Gr1.a;
            try {
                AbstractC3806e6.c("TTS-LOCAL speed auto (" + str + ") threw " + th2.getClass().getSimpleName());
            } catch (Throwable unused) {
            }
        }
        C0696Gr1.c.set(false);
        return UG2.a;
    }
}
