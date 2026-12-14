package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Gh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0655Gh0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0655Gh0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0655Gh0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0655Gh0(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C1590Ph0 c1590Ph0 = C1590Ph0.a;
                Context context = this.T;
                String str = this.U;
                this.S = 1;
                if (C1590Ph0.a(this, context, str) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            C1590Ph0 c1590Ph1 = C1590Ph0.a;
            C1590Ph0.e("AVATAR free fetch error ".concat(th.getClass().getSimpleName()));
        }
        return UG2.a;
    }
}
