package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: tC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7854tC2 {
    public static final C7854tC2 a = new C7854tC2();

    public static JSONObject a(String str) throws JSONException {
        String str2;
        String str3;
        C3302cC2 c3302cC2 = C3302cC2.a;
        String str4 = (String) C3302cC2.e.get(str);
        if (str4 == null) {
            return new JSONObject().put("name", str).put("_missing", true);
        }
        JSONObject jSONObject = new JSONObject(str4);
        String str5 = (String) C3302cC2.c.get(str);
        if (str5 != null && (str3 = (String) C3302cC2.g.get(str5)) != null) {
            E03.a(str3, jSONObject);
        }
        String str6 = (String) C3302cC2.d.get(str);
        if (str6 != null && (str2 = (String) C3302cC2.g.get(str6)) != null) {
            E03.a(str2, jSONObject);
        }
        return jSONObject;
    }

    public static JSONObject b(String str, String str2, boolean z) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str, z);
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            jSONObjectR.put("_reason", str2);
        }
        return jSONObjectR;
    }

    public static /* synthetic */ JSONObject c(C7854tC2 c7854tC2, boolean z, String str) {
        c7854tC2.getClass();
        return b(str, null, z);
    }
}
