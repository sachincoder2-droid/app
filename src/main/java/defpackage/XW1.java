package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class XW1 {
    public static final List a = AbstractC6820pM.i("fp6", "int8", "fp8", "mxfp8", "fp16", "bf16", "fp32", "unknown");

    public static int a(int i, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if ((i == 400 || i == 422) && (AbstractC5868ln2.x(lowerCase, "provider", false) || AbstractC5868ln2.x(lowerCase, "quantization", false))) {
            return 3;
        }
        return (jSONObject.has("quantizations") && (i == 404 || i == 503) && (AbstractC5868ln2.x(lowerCase, "provider", false) || AbstractC5868ln2.x(lowerCase, "endpoint", false) || AbstractC5868ln2.x(lowerCase, "routing", false))) ? 2 : 0;
    }

    public static JSONObject b(int i, int i2, boolean z, boolean z2) throws JSONException {
        if (!z || i != 1 || i2 == 3) {
            return null;
        }
        JSONObject jSONObjectP = AbstractC0094Ax.p("sort", "latency");
        if (i2 == 1 && !z2) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = a.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObjectP.put("quantizations", jSONArray);
        }
        return jSONObjectP;
    }
}
