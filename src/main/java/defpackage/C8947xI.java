package defpackage;

import android.util.Base64;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: xI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8947xI implements InterfaceC8398vE2 {
    public final String O;
    public final C4273fq1 P;

    public C8947xI(int i) {
        switch (i) {
            case 1:
                this.O = "models/gemini-flash-latest";
                C4005eq1 c4005eq1 = new C4005eq1();
                c4005eq1.a(10L, TimeUnit.SECONDS);
                this.P = new C4273fq1(c4005eq1);
                break;
            default:
                this.O = "models/gemini-flash-latest";
                C4005eq1 c4005eq2 = new C4005eq1();
                c4005eq2.a(12L, TimeUnit.SECONDS);
                this.P = new C4273fq1(c4005eq2);
                break;
        }
    }

    public C6245nC0 a(String str, String str2) {
        int i;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        String str3 = "";
        if (AbstractC8011tn2.o("") || AbstractC8011tn2.o(str)) {
            return null;
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("interjectionPrompt", new C5911ly1("assistantName", str2), new C5911ly1("ambient", str));
        String strG = strC != null ? AbstractC6136mn2.g(strC) : null;
        if (strG == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("parts", new JSONArray().put(new JSONObject().put("text", strG)));
            jSONObject.put("contents", jSONArray.put(jSONObject2));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("responseMimeType", "application/json");
            jSONObject3.put("maxOutputTokens", 200);
            jSONObject3.put("temperature", 0);
            jSONObject.put("generationConfig", jSONObject3);
            AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b(this.O, jSONObject.toString(), "", this.P);
            if (!(abstractC9291ya3B instanceof C8533vk0) || 200 > (i = ((C8533vk0) abstractC9291ya3B).a) || i >= 300) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray2 = new JSONObject(((C8533vk0) abstractC9291ya3B).b).optJSONArray("candidates");
            String strOptString = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("parts")) == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject3.optString("text");
            if (strOptString != null) {
                str3 = strOptString;
            }
            if (AbstractC8011tn2.o(str3)) {
                return null;
            }
            JSONObject jSONObject4 = new JSONObject(str3);
            String strOptString2 = jSONObject4.optString("category");
            if (C6513oC0.d.contains(strOptString2)) {
                return new C6245nC0((float) jSONObject4.optDouble("score", 0.0d), strOptString2, jSONObject4.optString("reason"), AbstractC5868ln2.s0(jSONObject4.optString("utterance")).toString());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // defpackage.InterfaceC8398vE2
    public String i(short[] sArr) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        String string;
        if (AbstractC8011tn2.o("") || sArr.length < 8000) {
            return null;
        }
        try {
            String strEncodeToString = Base64.encodeToString(C1799Rh1.m(sArr), 2);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("text", "Transcribe this background speech verbatim, in the language spoken. Reply with the transcript only, or \"-\" if there is no clear speech."));
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mime_type", "audio/wav");
            jSONObject4.put("data", strEncodeToString);
            jSONObject2.put("parts", jSONArrayPut.put(jSONObject3.put("inline_data", jSONObject4)));
            jSONObject.put("contents", jSONArray.put(jSONObject2));
            jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 120));
            AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b(this.O, jSONObject.toString(), "", this.P);
            if (abstractC9291ya3B instanceof C7997tk0) {
                String str = ((C7997tk0) abstractC9291ya3B).a;
                return null;
            }
            if (abstractC9291ya3B instanceof C8265uk0) {
                return null;
            }
            if (!(abstractC9291ya3B instanceof C8533vk0)) {
                throw new C6288nN();
            }
            int i = ((C8533vk0) abstractC9291ya3B).a;
            if (200 > i || i >= 300) {
                int i2 = ((C8533vk0) abstractC9291ya3B).a;
                return null;
            }
            JSONArray jSONArrayOptJSONArray2 = new JSONObject(((C8533vk0) abstractC9291ya3B).b).optJSONArray("candidates");
            if (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("parts")) == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) == null || (strOptString = jSONObjectOptJSONObject3.optString("text")) == null || (string = AbstractC5868ln2.s0(strOptString).toString()) == null || string.length() <= 0 || string.equals("-")) {
                return null;
            }
            return string;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // defpackage.InterfaceC8398vE2
    public boolean m() {
        return true;
    }
}
