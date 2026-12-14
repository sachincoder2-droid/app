package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: k03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5386k03 {
    public static final int[] a = new int[0];
    public static final Object[] b = new Object[0];

    public static final int a(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static String b(String str) {
        return (AbstractC5868ln2.y(str, ',') || AbstractC5868ln2.y(str, '\"')) ? AbstractC6079mb1.e("\"", AbstractC8011tn2.r(str, "\"", "\"\"", false), "\"") : str;
    }

    public static C3423cf2 c(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        QX1 qx1 = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || !jSONObject.has("v")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("stats");
        C4767hg2 c4767hg2 = new C4767hg2(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("played", 0) : 0, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("won", 0) : 0);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("current");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt = jSONObjectOptJSONObject2.optInt("players", 0);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("rolls");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 it = zb0O.iterator();
            while (it.Q) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(it.a(), 0)));
            }
            if (2 <= iOptInt && iOptInt < 5 && C1799Rh1.x(iOptInt, arrayList).c) {
                qx1 = new QX1(iOptInt, jSONObjectOptJSONObject2.optLong("startedAt", 0L), arrayList);
            }
        }
        return new C3423cf2(qx1, c4767hg2);
    }

    public static String d(C3423cf2 c3423cf2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        C4767hg2 c4767hg2 = c3423cf2.b;
        jSONObject.put("stats", jSONObject2.put("played", c4767hg2.a).put("won", c4767hg2.b));
        QX1 qx1 = c3423cf2.a;
        if (qx1 != null) {
            jSONObject.put("current", new JSONObject().put("players", qx1.a).put("rolls", new JSONArray((Collection) qx1.b)).put("startedAt", qx1.c));
        }
        return jSONObject.toString();
    }

    public static EN0 e() {
        return C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(f().f), new C8427vM(f().s)), 0.0f, 0.0f, 14);
    }

    public static F91 f() {
        C4506gi.a.a();
        return C4506gi.c();
    }

    public static long g() {
        return f().k;
    }

    public static long h() {
        return f().p;
    }

    public static long i() {
        return f().q;
    }
}
