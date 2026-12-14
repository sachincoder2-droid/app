package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5124j2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U1(C5124j2 c5124j2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5124j2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((U1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new U1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        JSONObject jSONObjectPut = new JSONObject().put("email", AbstractC5868ln2.s0(this.T).toString());
        C5124j2 c5124j2 = this.S;
        C5911ly1 c5911ly1L = c5124j2.l("/auth/forgot-password", null, c5124j2.e(), jSONObjectPut);
        int iIntValue = ((Number) c5911ly1L.O).intValue();
        JSONObject jSONObject = (JSONObject) c5911ly1L.P;
        return jSONObject == null ? new OU1(new NU1(new PN0(Eh3.e(iIntValue, false)))) : new OU1(new Q1(jSONObject.optBoolean("sent", false), jSONObject.optInt("expires_in", 900)));
    }
}
