package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ZB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3724dn T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZB1(C3724dn c3724dn, InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.T = c3724dn;
        this.U = interfaceC6123mk1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZB1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZB1(this.T, interfaceC4174fU, this.U, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                Set set = AbstractC0366Dn.a;
                C3724dn c3724dn = this.T;
                boolean zAdd = AbstractC0366Dn.a.add(c3724dn.a);
                String str = c3724dn.a;
                if (zAdd) {
                    File file = AbstractC3806e6.a;
                    PU1.f("AVATAR self-heal refetch ", str);
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    YB1 yb1 = new YB1(c3724dn, null, this.V);
                    this.S = 1;
                    if (AbstractC5030if3.h(executorC8203uX, yb1, this) == xu) {
                        return xu;
                    }
                } else {
                    AbstractC0366Dn.b.add(str);
                    File file2 = AbstractC3806e6.a;
                    AbstractC0094Ax.v("AVATAR self-heal gave up ", str, " -> orb");
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        interfaceC6123mk1.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
