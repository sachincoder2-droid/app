package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class K00 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7398rW2 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K00(C7398rW2 c7398rW2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7398rW2;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((K00) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new K00(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        C8533vk0 c8533vk0;
        int i;
        String string;
        Gg3.i(obj);
        C7398rW2 c7398rW2 = this.S;
        if (AbstractC8011tn2.o((String) c7398rW2.P)) {
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (!C8648wA0.a()) {
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("role", "user");
        jSONObjectJ.put("parts", new JSONArray().put(new JSONObject().put("text", this.T)));
        jSONObject.put("contents", jSONArray.put(jSONObjectJ));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("temperature", 0.5d);
        jSONObject2.put("maxOutputTokens", 8192);
        jSONObject.put("generationConfig", jSONObject2);
        String string2 = jSONObject.toString();
        Iterator it = ((List) c7398rW2.Q).iterator();
        while (it.hasNext()) {
            AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b((String) it.next(), string2, (String) c7398rW2.P, (C4273fq1) c7398rW2.R);
            if (abstractC9291ya3B instanceof C7997tk0) {
                String str = ((C7997tk0) abstractC9291ya3B).a;
                return null;
            }
            if (!(abstractC9291ya3B instanceof C8265uk0) && (abstractC9291ya3B instanceof C8533vk0) && 200 <= (i = (c8533vk0 = (C8533vk0) abstractC9291ya3B).a) && i < 300) {
                try {
                    JSONArray jSONArray2 = new JSONObject(c8533vk0.b).getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts");
                    StringBuilder sb = new StringBuilder();
                    int length = jSONArray2.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        sb.append(jSONArray2.getJSONObject(i2).optString("text"));
                    }
                    string = AbstractC5868ln2.s0(sb.toString()).toString();
                    if (string.length() == 0) {
                        string = null;
                    }
                } catch (Exception unused) {
                }
                if (string != null) {
                    return string;
                }
            }
        }
        return null;
    }
}
