package defpackage;

import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: lg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5838lg3 {
    public static final Q9 a(C6613ob c6613ob) {
        Canvas canvas = R9.a;
        Q9 q9 = new Q9();
        q9.a = new Canvas(AbstractC3934ea3.a(c6613ob));
        return q9;
    }

    public static float b(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    public static float c(float f) {
        float fB = 1.0f - b(f);
        return 1.0f - ((fB * fB) * fB);
    }

    public static void d(C7856tD0 c7856tD0, int i, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            f4 = Math.min(1.4f, (f3 - f2) * 0.55f);
        }
        c7856tD0.w = i;
        c7856tD0.x = b((f - f2) / f4);
        c7856tD0.y = Float.isInfinite(f3) ? 1.0f : 1.0f - b((f - (f3 - 0.35f)) / 0.35f);
    }

    public static C4973iS2 e(JSONObject jSONObject) {
        List list;
        int iOptInt = jSONObject.optInt("id", -1);
        if (iOptInt <= 0) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        int iOptInt2 = jSONObject.optInt("maxlength", -1);
        String strD = AbstractC3697dg3.d("tag", jSONObject);
        Locale locale = Locale.ROOT;
        String lowerCase = strD.toLowerCase(locale);
        String lowerCase2 = AbstractC3697dg3.d("type", jSONObject).toLowerCase(locale);
        String lowerCase3 = AbstractC3697dg3.d("role", jSONObject).toLowerCase(locale);
        String strD2 = AbstractC3697dg3.d("label", jSONObject);
        String strD3 = AbstractC3697dg3.d("text", jSONObject);
        String strD4 = AbstractC3697dg3.d("placeholder", jSONObject);
        String strD5 = AbstractC3697dg3.d("name", jSONObject);
        String strD6 = AbstractC3697dg3.d("hid", jSONObject);
        String lowerCase4 = AbstractC3697dg3.d("ac", jSONObject).toLowerCase(locale);
        String lowerCase5 = AbstractC3697dg3.d("im", jSONObject).toLowerCase(locale);
        String strD7 = AbstractC3697dg3.d("value", jSONObject);
        boolean zOptBoolean = jSONObject.optBoolean("filled", false);
        Boolean boolValueOf = (!jSONObject.has("checked") || jSONObject.isNull("checked")) ? null : Boolean.valueOf(jSONObject.optBoolean("checked"));
        boolean zOptBoolean2 = jSONObject.optBoolean("required", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("visible", true);
        boolean zOptBoolean4 = jSONObject.optBoolean("disabled", false);
        boolean zOptBoolean5 = jSONObject.optBoolean("readonly", false);
        int i = (iOptInt2 < 0 || iOptInt2 >= 100001) ? -1 : iOptInt2;
        int iOptInt3 = jSONObject.optInt("form", -1);
        boolean zOptBoolean6 = jSONObject.optBoolean("submit", false);
        String strD8 = AbstractC3697dg3.d("href", jSONObject);
        if (jSONArrayOptJSONArray == null) {
            list = Q50.O;
        } else {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            Iterator it = zb0O.iterator();
            while (((YB0) it).Q) {
                arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it).a()));
            }
            list = arrayList;
        }
        return new C4973iS2(iOptInt, lowerCase, lowerCase2, lowerCase3, strD2, strD3, strD4, strD5, strD6, lowerCase4, lowerCase5, strD7, zOptBoolean, boolValueOf, zOptBoolean2, zOptBoolean3, zOptBoolean4, zOptBoolean5, i, iOptInt3, zOptBoolean6, strD8, list, jSONObject.optInt("sel", -1), jSONObject.optBoolean("optEmpty", true));
    }
}
