package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Q71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6783pC2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q71(C6783pC2 c6783pC2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6783pC2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Q71) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Q71 q71 = new Q71(this.U, interfaceC4174fU);
        q71.T = obj;
        return q71;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            JSONObject jSONObjectPut = new JSONObject().put("command", (String) this.T).put("timeout_sec", 120);
            this.S = 1;
            List list = C6783pC2.n;
            obj = this.U.e("termux_run", jSONObjectPut, false, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        String strOptString = ((JSONObject) obj).optString("message");
        if (!AbstractC8011tn2.o(strOptString)) {
            return strOptString;
        }
        return null;
    }
}
