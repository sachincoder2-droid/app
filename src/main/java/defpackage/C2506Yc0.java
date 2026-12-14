package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Yc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2506Yc0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3679dd0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ byte[] V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2506Yc0(C3679dd0 c3679dd0, String str, String str2, byte[] bArr, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3679dd0;
        this.T = str;
        this.U = str2;
        this.V = bArr;
        this.W = str3;
        this.X = str4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2506Yc0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2506Yc0(this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        C3679dd0 c3679dd0 = this.S;
        if (AbstractC8011tn2.o(c3679dd0.a)) {
            return new C2194Vc0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray jSONArray = new JSONArray();
        String str = this.T;
        if (str != null) {
            jSONArray.put(new JSONObject().put("text", AbstractC1329Mu.i(this.U, "\" (content below):\n\n", str, new StringBuilder("FILE \""))));
        } else {
            byte[] bArr = this.V;
            if (bArr == null) {
                return new C2194Vc0("File is empty.");
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mime_type", this.X);
            jSONObject2.put("data", Base64.encodeToString(bArr, 2));
            jSONObject.put("inline_data", jSONObject2);
            jSONArray.put(jSONObject);
        }
        String str2 = this.W;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "Is file ka short, clear summary do.";
        }
        jSONArray.put(new JSONObject().put("text", "Tum Maya ho — user ki pyaari Hinglish AI companion. User ne upar wali file bheji hai aur ye poochha hai: \"" + str2 + "\". Hinglish me friendly aur seedha jawab do. Agar user ne code/list/draft maanga hai to wo hissa clean text me do taaki copy ho sake. Faaltu formality mat karo."));
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("role", "user");
        jSONObject4.put("parts", jSONArray);
        jSONObject3.put("contents", jSONArray2.put(jSONObject4));
        jSONObject3.put("generationConfig", new JSONObject().put("maxOutputTokens", 8192));
        return c3679dd0.a(jSONObject3.toString(), false);
    }
}
