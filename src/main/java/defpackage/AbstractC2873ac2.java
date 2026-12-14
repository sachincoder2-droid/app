package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: ac2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2873ac2 {
    public static volatile String a = "";
    public static volatile Map b = R50.O;

    public static boolean a(String str) {
        try {
            if (str.length() == 0) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("index");
            String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
            if (string == null) {
                string = "";
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bodies");
            if (string.length() != 0 && jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() != 0) {
                HashMap map = new HashMap(jSONObjectOptJSONObject2.length());
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject2.optString(next, ""));
                }
                a = string;
                b = map;
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
