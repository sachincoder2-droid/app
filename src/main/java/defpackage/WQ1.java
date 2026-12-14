package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class WQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NR1 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQ1(NR1 nr1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = nr1;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WQ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WQ1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (NR1.b(this.T, this.U, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
