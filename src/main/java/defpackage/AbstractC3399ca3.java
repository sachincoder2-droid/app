package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ca3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3399ca3 {
    public static long a(int i, long j) {
        return AbstractC5848li3.a(i == 1 ? C5772lS.k(j) : C5772lS.j(j), i == 1 ? C5772lS.i(j) : C5772lS.h(j), i == 1 ? C5772lS.j(j) : C5772lS.k(j), i == 1 ? C5772lS.h(j) : C5772lS.i(j));
    }

    public static long b(int i, long j) {
        return AbstractC5848li3.a(0, C5772lS.i(j), (i & 4) != 0 ? C5772lS.j(j) : 0, C5772lS.h(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Q50] */
    public static C2634Zi0 c(String str) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        ?? arrayList;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("photos")) == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Long lK = AbstractC7743sn2.k(next);
            if (lK != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next)) != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("p");
                long jOptLong = jSONObjectOptJSONObject2.optLong("m");
                String strOptString = jSONObjectOptJSONObject2.optString("s");
                if (jSONArrayOptJSONArray == null) {
                    arrayList = Q50.O;
                } else {
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                    YB0 it = zb0O.iterator();
                    while (it.Q) {
                        arrayList2.add(jSONArrayOptJSONArray.optString(it.a()));
                    }
                    arrayList = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (!AbstractC8011tn2.o((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                }
                map.put(lK, new C2906aj0(jOptLong, strOptString, arrayList));
            }
        }
        return new C2634Zi0(jSONObject.optString("model"), map);
    }

    public static String d(C2634Zi0 c2634Zi0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("model", c2634Zi0.a);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : c2634Zi0.b.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            C2906aj0 c2906aj0 = (C2906aj0) entry.getValue();
            String strValueOf = String.valueOf(jLongValue);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("m", c2906aj0.a);
            jSONObject3.put("s", c2906aj0.b);
            List list = c2906aj0.c;
            if (!list.isEmpty()) {
                jSONObject3.put("p", new JSONArray((Collection) list));
            }
            jSONObject2.put(strValueOf, jSONObject3);
        }
        jSONObject.put("photos", jSONObject2);
        return jSONObject.toString();
    }

    public static final int e(int i, C1794Rg0 c1794Rg0) {
        boolean z = c1794Rg0.compareTo(C1794Rg0.R) >= 0;
        boolean zA = C1378Ng0.a(i, 1);
        if (zA && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return zA ? 2 : 0;
    }

    public static final long f(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : C8427vM.b(C8427vM.d(j) * f, j);
    }

    public static String g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3134bb0 c3134bb0 = (C3134bb0) it.next();
            String str = c3134bb0.a;
            Iterator it2 = c3134bb0.d.iterator();
            long jHashCode = 0;
            while (it2.hasNext()) {
                jHashCode += (long) Arrays.hashCode((float[]) it2.next());
            }
            arrayList2.add(str + ":" + jHashCode);
        }
        long jHashCode2 = ((long) AbstractC6552oM.Q(AbstractC6552oM.j0(arrayList2), ",", null, null, null, 62).hashCode()) & 4294967295L;
        Qg3.g(36);
        return Long.toString(jHashCode2, 36);
    }

    public static final long h(long j) {
        return AbstractC5848li3.a(C5772lS.k(j), C5772lS.i(j), C5772lS.j(j), C5772lS.h(j));
    }
}
