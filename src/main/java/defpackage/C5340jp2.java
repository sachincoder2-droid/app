package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: jp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5340jp2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C4696hQ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5340jp2(Context context, C4696hQ1 c4696hQ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c4696hQ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5340jp2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5340jp2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.T;
                this.S = 1;
                obj = C0675Gm0.v(1, 10, 0L, this, context, false);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return (AbstractC5144j6) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.U.O = true;
            return null;
        }
    }
}
