package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: Tb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1982Tb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2628Zg2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1982Tb0(C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2628Zg2;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1982Tb0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1982Tb0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1878Sb0 c1878Sb0 = new C1878Sb0(this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c1878Sb0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.T.clear();
        this.T.addAll(AbstractC6552oM.k0((List) obj, B52.b(Z80.Y, Z80.Z)));
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        C9561zb0 c9561zb0 = C9561zb0.a;
        boolean z = C9561zb0.l;
        List list = AbstractC2190Vb0.b;
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
        return UG2.a;
    }
}
