package defpackage;

import java.util.ArrayList;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: zk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9605zk0 {
    public static final Set a = B52.i("Pulcherrima", "Gacrux");

    public static ArrayList a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            JSONArray jSONArrayOptJSONArray2 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("parts");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject3 != null) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("inlineData");
                        if (jSONObjectOptJSONObject4 == null) {
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("inline_data");
                        }
                        if (jSONObjectOptJSONObject4 != null) {
                            String strOptString = jSONObjectOptJSONObject4.optString("data");
                            if (strOptString.length() <= 0) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                arrayList.add(strOptString);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static String b(String str) {
        Object nu1;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            nu1 = AbstractC5868ln2.p0(120, strOptString);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }

    public static C7095qN2 c(int i, String str) {
        C7095qN2 c7095qN2;
        if (i == 429) {
            CN1 cn1B = AbstractC8244uf3.b(str);
            return new C7095qN2(AbstractC9316yf3.c(cn1B.a, 20000L), 2, cn1B.b ? "the free daily limit of this speech model is used up" : "the per-minute limit, clears shortly");
        }
        if (i == 401 || i == 403) {
            return new C7095qN2(600000L, 1, AbstractC6494o8.j("http ", i));
        }
        if (i == 400 || i == 404) {
            c7095qN2 = new C7095qN2(600000L, 5, AbstractC6079mb1.c(i, "http ", " ", b(str)));
        } else {
            if (i >= 500) {
                return new C7095qN2(20000L, 6, AbstractC6494o8.j("http ", i));
            }
            c7095qN2 = new C7095qN2(5, AbstractC6079mb1.c(i, "http ", " ", b(str)));
        }
        return c7095qN2;
    }
}
