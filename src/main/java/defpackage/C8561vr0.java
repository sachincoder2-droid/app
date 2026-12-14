package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: vr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8561vr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9633zr0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8561vr0(C9633zr0 c9633zr0, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9633zr0;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8561vr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8561vr0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        JSONObject jSONObject;
        Gg3.i(obj);
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C9633zr0 c9633zr0 = this.S;
        c9633zr0.getClass();
        String strB = AbstractC4053f13.b(this.T);
        C1630Pr0 c1630Pr0 = null;
        C5062in c5062inB = strB == null ? null : c9633zr0.b(new C8637w8(c9633zr0, strB, "/info", this.U, 16));
        if (c5062inB != null && (jSONObject = (JSONObject) c5062inB.b) != null) {
            String strJ = AbstractC0094Ax.j("id", jSONObject);
            if (!AbstractC8011tn2.o(strJ)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
                C3348cO0 c3348cO0 = new C3348cO0();
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            c3348cO0.add(new C2458Xq0(jSONObjectOptJSONObject.optInt("ch", i + 1), jSONObjectOptJSONObject.optInt("gpio", -1), jSONObjectOptJSONObject.optString("type", "relay"), jSONObjectOptJSONObject.optString("label", ""), jSONObjectOptJSONObject.optString("state", "")));
                        }
                    }
                }
                C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cloud");
                String strOptString = jSONObject.optString("name", strJ);
                String strOptString2 = jSONObject.optString("firmware", "");
                String strOptString3 = jSONObject.optString("model", "esp32");
                boolean zOptBoolean = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("connected", false) : false;
                int iOptInt = jSONObject.optInt("v", 0);
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("auth");
                boolean zOptBoolean2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optBoolean("default", false) : false;
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("auth");
                c1630Pr0 = new C1630Pr0(strJ, strOptString, strOptString2, strOptString3, c3348cO0C, zOptBoolean, iOptInt, zOptBoolean2, jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optBoolean("member", false) : false, AbstractC5868ln2.s0(jSONObject.optString("ble", "")).toString());
            }
        }
        return c1630Pr0;
    }
}
