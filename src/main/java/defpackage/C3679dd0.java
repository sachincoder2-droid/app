package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3679dd0 {
    public final String a;
    public final C4273fq1 b;

    public C3679dd0(String str) {
        this.a = str;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(20L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 120L, timeUnit, c4005eq1);
    }

    public final AbstractC2402Xc0 a(String str, boolean z) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Iterator it = AbstractC9487zJ.a.iterator();
        String strG = "Jawab nahi mil paya — thodi der baad try karo.";
        while (it.hasNext()) {
            AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b((String) it.next(), str, this.a, this.b);
            if (abstractC9291ya3B instanceof C7997tk0) {
                C7997tk0 c7997tk0 = (C7997tk0) abstractC9291ya3B;
                return new C2194Vc0(AbstractC6106mg3.d(c7997tk0.a, c7997tk0.b));
            }
            if (abstractC9291ya3B instanceof C8265uk0) {
                strG = "Request failed.";
            } else if (abstractC9291ya3B instanceof C8533vk0) {
                C8533vk0 c8533vk0 = (C8533vk0) abstractC9291ya3B;
                String str2 = c8533vk0.b;
                int i = c8533vk0.a;
                if (200 > i || i >= 300) {
                    if (z && i == 400) {
                        String lowerCase = str2.toLowerCase(Locale.ROOT);
                        if (AbstractC5868ln2.x(lowerCase, "mime", false) || AbstractC5868ln2.x(lowerCase, "unsupported", false) || AbstractC5868ln2.x(lowerCase, "not supported", false) || AbstractC5868ln2.x(lowerCase, "unable to process input image", false)) {
                            return new C2194Vc0("MEDIA_REJECTED");
                        }
                    }
                    strG = AbstractC1329Mu.g("Request failed (HTTP ", i, ").");
                } else {
                    String string = "";
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("candidates");
                        JSONArray jSONArrayOptJSONArray2 = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject2.optJSONArray("parts");
                        StringBuilder sb = new StringBuilder();
                        int length = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            String strOptString = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : null;
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            sb.append(strOptString);
                        }
                        string = sb.toString();
                    } catch (Exception unused) {
                    }
                    if (!AbstractC8011tn2.o(string)) {
                        return new C2298Wc0(AbstractC5868ln2.s0(string).toString());
                    }
                    strG = "Model ne khaali jawab diya.";
                }
            } else {
                continue;
            }
        }
        return new C2194Vc0(strG);
    }
}
