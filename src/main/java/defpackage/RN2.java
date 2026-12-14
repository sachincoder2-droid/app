package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RN2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = context;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RN2(interfaceC4174fU, (InterfaceC6123mk1) this.U, this.W, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            if (((Map) this.U.getValue()).isEmpty()) {
                return ug2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            PN2 pn2 = new PN2(this.V, null);
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX, pn2, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        Boolean bool = (Boolean) obj;
        bool.getClass();
        interfaceC6123mk1.setValue(bool);
        return ug2;
    }
}
