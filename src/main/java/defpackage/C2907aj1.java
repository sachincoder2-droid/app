package defpackage;

import android.util.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: aj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2907aj1 {
    public final String a;
    public final String b;
    public final C0764Hi1 c;
    public final String d;
    public volatile HS2 e;
    public volatile boolean f;
    public volatile boolean g;

    public C2907aj1(String str, String str2, C0764Hi1 c0764Hi1, String str3) {
        this.a = str;
        this.b = str2;
        this.c = c0764Hi1;
        this.d = str3;
    }

    public static final void a(C2907aj1 c2907aj1, String str) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("setupComplete")) {
                c2907aj1.g = true;
                c2907aj1.c.c.j0(Boolean.TRUE);
                return;
            }
            if (jSONObject.has("goAway")) {
                c2907aj1.c.j = true;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("serverContent");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("modelTurn");
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("parts")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject3 != null && !jSONObjectOptJSONObject3.optBoolean("thought")) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("inlineData");
                        String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("data") : null;
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        if (strOptString2.length() > 0) {
                            C0764Hi1 c0764Hi1 = c2907aj1.c;
                            byte[] bArrDecode = Base64.decode(strOptString2, 0);
                            if (!c0764Hi1.g) {
                                c0764Hi1.m.S.k(bArrDecode);
                            }
                            c0764Hi1.b.s(C0036Ai1.a);
                        }
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("outputTranscription");
            if (jSONObjectOptJSONObject5 != null && (strOptString = jSONObjectOptJSONObject5.optString("text")) != null) {
                String str2 = strOptString.length() > 0 ? strOptString : null;
                if (str2 != null) {
                    c2907aj1.c.b.s(new C0244Ci1(str2));
                }
            }
            if (jSONObjectOptJSONObject.optBoolean("generationComplete")) {
                c2907aj1.c.b.s(C0036Ai1.c);
            }
            if (jSONObjectOptJSONObject.optBoolean("turnComplete")) {
                c2907aj1.c.b.s(C0036Ai1.d);
            }
        } catch (Exception unused) {
        }
    }
}
