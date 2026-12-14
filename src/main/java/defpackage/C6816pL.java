package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6816pL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6816pL(ML ml, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6816pL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6816pL(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        String strQ = AbstractC6552oM.Q(this.S.e.k(), ", ", null, null, DG.g0, 30);
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(this.T, "' naam ka koi project nahi mila. ", AbstractC8011tn2.o(strQ) ? "Abhi tak koi project banaya hi nahi hai." : "Ye hain: ".concat(strQ), new StringBuilder("'")), false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR.put("_reason", "not_found");
        }
        return jSONObjectR;
    }
}
