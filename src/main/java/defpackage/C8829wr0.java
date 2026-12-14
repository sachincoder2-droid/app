package defpackage;

import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8829wr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9633zr0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8829wr0(C9633zr0 c9633zr0, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9633zr0;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8829wr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8829wr0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        JSONObject jSONObjectPut = new JSONObject().put("password", this.U);
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C5062in c5062inC = this.S.c(this.T, "/pair", "", jSONObjectPut);
        C4544gr0 c4544gr0 = C4544gr0.a;
        if (c5062inC == null) {
            return c4544gr0;
        }
        JSONObject jSONObject = (JSONObject) c5062inC.b;
        String lowerCase = AbstractC0094Ax.j("key", jSONObject).toLowerCase(Locale.ROOT);
        if (jSONObject.optBoolean("ok", false)) {
            LQ1 lq1 = AbstractC2950au0.a;
            if (AbstractC2950au0.a.e(lowerCase)) {
                return new C5079ir0(lowerCase, jSONObject.optBoolean("default", false));
            }
        }
        if (AbstractC2894ag3.b(jSONObject.optString("error"), "wrong")) {
            return C5346jr0.a;
        }
        return AbstractC2894ag3.b(jSONObject.optString("error"), "locked") ? new C4812hr0(jSONObject.optInt("retry_after", 60)) : c4544gr0;
    }
}
