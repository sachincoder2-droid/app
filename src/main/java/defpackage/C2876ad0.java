package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ad0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2876ad0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3679dd0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ byte[] U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2876ad0(C3679dd0 c3679dd0, String str, byte[] bArr, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3679dd0;
        this.T = str;
        this.U = bArr;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2876ad0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2876ad0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        C3679dd0 c3679dd0 = this.S;
        if (AbstractC8011tn2.o(c3679dd0.a)) {
            return new C2194Vc0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("inline_data", new JSONObject().put("mime_type", this.T).put("data", Base64.encodeToString(this.U, 2)))).put(new JSONObject().put("text", this.V));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", jSONArrayPut)));
        jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 8192).put("temperature", 0));
        return c3679dd0.a(jSONObject.toString(), false);
    }
}
