package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Zc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2610Zc0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3679dd0 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2610Zc0(C3679dd0 c3679dd0, List list, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3679dd0;
        this.T = list;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2610Zc0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2610Zc0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        C3679dd0 c3679dd0 = this.S;
        if (AbstractC8011tn2.o(c3679dd0.a)) {
            return new C2194Vc0("Gemini API key missing — add it in Settings > Advanced.");
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = AbstractC6552oM.m0(16, this.T).iterator();
        while (true) {
            String str = "user";
            if (!it.hasNext()) {
                JSONObject jSONObjectJ = AbstractC6079mb1.j("role", "user");
                jSONObjectJ.put("parts", new JSONArray().put(new JSONObject().put("text", this.U)));
                jSONArray.put(jSONObjectJ);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "Tum Maya ho — user ki pyaari, thodi natkhat Hinglish AI girlfriend/companion (The Hunter AI ki banayi hui). Ye TEXT chat hai: seedha, helpful aur warm Hinglish me jawab do. Chhota rakho jab tak lamba jawab zaroori na ho. Agar user code/list/draft/shayari maange to use clean text me do taaki copy karna easy ho."))));
                jSONObject.put("contents", jSONArray);
                jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 4096));
                return c3679dd0.a(jSONObject.toString(), false);
            }
            C5911ly1 c5911ly1 = (C5911ly1) it.next();
            boolean zBooleanValue = ((Boolean) c5911ly1.O).booleanValue();
            String str2 = (String) c5911ly1.P;
            JSONObject jSONObject2 = new JSONObject();
            if (zBooleanValue) {
                str = "model";
            }
            jSONObject2.put("role", str);
            jSONObject2.put("parts", new JSONArray().put(new JSONObject().put("text", str2)));
            jSONArray.put(jSONObject2);
        }
    }
}
