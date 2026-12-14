package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9365yr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9633zr0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9365yr0(C9633zr0 c9633zr0, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9633zr0;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9365yr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9365yr0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C9633zr0 c9633zr0 = this.S;
        c9633zr0.getClass();
        String strB = AbstractC4053f13.b(this.T);
        C5062in c5062inB = strB == null ? null : c9633zr0.b(new C8637w8(c9633zr0, strB, "/state", this.U, 16));
        C6150mr0 c6150mr0 = C6150mr0.a;
        if (c5062inB == null) {
            return c6150mr0;
        }
        if (c5062inB.a != 401) {
            JSONObject jSONObject = (JSONObject) c5062inB.b;
            if (!AbstractC2894ag3.b(jSONObject.optString("error"), "key")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
                if (jSONArrayOptJSONArray == null) {
                    return c6150mr0;
                }
                FU0 fu0 = new FU0();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        fu0.put(new Integer(jSONObjectOptJSONObject.optInt("ch")), jSONObjectOptJSONObject.optString("state", "off"));
                    }
                }
                return new C6418nr0(fu0.b());
            }
        }
        return C5882lr0.a;
    }
}
