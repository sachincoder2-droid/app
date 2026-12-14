package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: au0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2950au0 {
    public static final LQ1 a = new LQ1("^[0-9a-f]{32}$");

    public static InterfaceC9373yt0 a(JSONObject jSONObject) {
        C8033tt0 c8033tt0 = C8033tt0.a;
        if (jSONObject == null) {
            return c8033tt0;
        }
        if (jSONObject.optBoolean("denied", false)) {
            return C7497rt0.a;
        }
        if (jSONObject.optBoolean("offline", false)) {
            return C8301ut0.a;
        }
        String lowerCase = AbstractC0094Ax.j("key", jSONObject).toLowerCase(Locale.ROOT);
        if (jSONObject.optBoolean("ok", false)) {
            return a.e(lowerCase) ? new C8569vt0(lowerCase) : c8033tt0;
        }
        String strOptString = jSONObject.optString("error");
        if (strOptString == null) {
            return c8033tt0;
        }
        int iHashCode = strOptString.hashCode();
        if (iHashCode == -1097452790) {
            return !strOptString.equals("locked") ? c8033tt0 : new C7765st0(jSONObject.optInt("retry_after", 0));
        }
        if (iHashCode != 3645304) {
            return (iHashCode == 113405357 && strOptString.equals("wrong")) ? C9105xt0.a : c8033tt0;
        }
        return !strOptString.equals("weak") ? c8033tt0 : new C8837wt0(jSONObject.optString("why"));
    }

    public static Map b(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
        if (jSONArrayOptJSONArray == null) {
            return R50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("ch", -1);
                String lowerCase = AbstractC0094Ax.j("state", jSONObjectOptJSONObject).toLowerCase(Locale.ROOT);
                if (iOptInt >= 1 && (lowerCase.equals("on") || lowerCase.equals("off"))) {
                    linkedHashMap.put(Integer.valueOf(iOptInt), lowerCase);
                }
            }
        }
        return linkedHashMap;
    }

    public static InterfaceC0287Ct0 c(Integer num, String str, String str2) {
        C0079At0 c0079At0 = C0079At0.a;
        if (num.intValue() != 200) {
            return c0079At0;
        }
        try {
            if (str == null) {
                str = "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optBoolean("ok", false) && jSONObject.has("genuine") && AbstractC8011tn2.n(jSONObject.optString("id"), str2)) {
                return jSONObject.optBoolean("genuine", false) ? C0183Bt0.a : C9641zt0.a;
            }
            return c0079At0;
        } catch (Exception unused) {
        }
        return c0079At0;
    }
}
