package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class H02 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ J02 T;
    public final /* synthetic */ C9136y02 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H02(J02 j02, C9136y02 c9136y02, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j02;
        this.U = c9136y02;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((H02) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new H02(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C9136y02 c9136y02 = this.U;
        J02 j02 = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.S = 1;
                if (J02.a(j02, c9136y02, this) == xu) {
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
        } catch (Exception e2) {
            File file = AbstractC3806e6.a;
            PU1.f("SCRIPT crashed: ", e2.getMessage());
            C8770wd3 c8770wd3 = C8770wd3.b0;
            String strH = AbstractC1329Mu.h("Script likhte likhte kuch toot gaya: ", e2.getMessage());
            synchronized (c8770wd3) {
                C8770wd3.h0 = strH;
                C8770wd3.c0 = "failed";
                j02.i.i(Boolean.FALSE, c9136y02.a, null);
            }
        }
        return UG2.a;
    }
}
