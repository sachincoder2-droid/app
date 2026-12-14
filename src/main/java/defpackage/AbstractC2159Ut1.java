package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ut1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2159Ut1 {
    public static final List a = AbstractC6820pM.i("transcript:", "transcription:", "the speaker says:", "the speaker said:");
    public static final Set b = B52.i("", "silence", "no speech", "no clear speech", "no speech detected", "empty", "inaudible", "noise", "music", "blank", "none", "n/a", "no audio");

    public static String a(JSONObject jSONObject) {
        String string;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choices");
        JSONObject jSONObjectOptJSONObject2 = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optJSONObject("message");
        if (jSONObjectOptJSONObject2 == null) {
            return "";
        }
        Object objOpt = jSONObjectOptJSONObject2.opt("content");
        if (objOpt instanceof String) {
            string = (String) objOpt;
        } else if (objOpt instanceof JSONArray) {
            StringBuilder sb = new StringBuilder();
            JSONArray jSONArray = (JSONArray) objOpt;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                sb.append(strOptString);
            }
            string = sb.toString();
        } else {
            string = "";
        }
        String string2 = AbstractC5868ln2.s0(string).toString();
        for (String str : a) {
            if (AbstractC8011tn2.u(string2, str, true)) {
                string2 = AbstractC5868ln2.s0(string2.substring(str.length())).toString();
                break;
            }
        }
        if (string2.length() >= 2 && AbstractC5868ln2.y("\"'“”‘’", AbstractC5868ln2.E(string2)) && AbstractC5868ln2.y("\"'“”‘’", AbstractC5868ln2.N(string2))) {
            string2 = AbstractC5868ln2.s0(string2.substring(1, string2.length() - 1)).toString();
        }
        return b.contains(AbstractC5868ln2.t0(string2, '[', ']', '(', ')', '<', '>', '*', '.', ' ').toLowerCase(Locale.ROOT)) ? "" : string2;
    }

    public static final void b(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write((i >> 16) & 255);
        byteArrayOutputStream.write((i >> 24) & 255);
    }

    public static final void c(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write(0);
    }
}
