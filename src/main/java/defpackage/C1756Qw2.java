package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Qw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1756Qw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C0717Gw2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1756Qw2(Context context, C0717Gw2 c0717Gw2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c0717Gw2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1756Qw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1756Qw2 c1756Qw2 = new C1756Qw2(this.U, this.V, interfaceC4174fU);
        c1756Qw2.T = obj;
        return c1756Qw2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Context context = this.U;
                C0717Gw2 c0717Gw2 = this.V;
                C0509Ew2 c0509Ew2 = C0509Ew2.a;
                Context applicationContext = context.getApplicationContext();
                QO0 qo0C = C0509Ew2.c(c0717Gw2);
                this.S = 1;
                if (c0509Ew2.a(this, qo0C, applicationContext) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("TERMINAL history save failed: ", thA);
        }
        return ug2;
    }
}
