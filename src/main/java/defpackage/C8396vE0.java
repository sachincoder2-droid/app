package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: vE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8396vE0 {
    public static final C8396vE0 a = new C8396vE0();

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    public static JSONObject a(String str) {
        Object nu1;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0 || string.equals("null") || string.equals("undefined")) {
            return null;
        }
        try {
            if (AbstractC8011tn2.u(string, "{", false)) {
                nu1 = new JSONObject(string);
            } else if (AbstractC8011tn2.u(string, "\"", false)) {
                String string2 = AbstractC5868ln2.s0(new JSONArray("[" + string + "]").getString(0)).toString();
                if (AbstractC8011tn2.u(string2, "{", false)) {
                    nu1 = new JSONObject(string2);
                } else {
                    nu1 = null;
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }
}
