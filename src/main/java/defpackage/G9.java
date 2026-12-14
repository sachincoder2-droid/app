package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class G9 {
    public static final float[] a = {4.0f, 4.6f, 5.2f, 5.8f, 6.4f};
    public static final float[] b = {12.6f, 13.6f, 14.6f, 15.6f, 16.6f, 17.6f, 18.6f};
    public static C6986pz0 c;

    public static int a(List list, ArrayList arrayList, Set set, long j) {
        C2494Xz0 c2494Xz0V0 = AbstractC6552oM.v0(list);
        HashMap map = new HashMap();
        Iterator it = c2494Xz0V0.iterator();
        while (true) {
            B30 b30 = (B30) it;
            if (!b30.P.hasNext()) {
                break;
            }
            C2390Wz0 c2390Wz0 = (C2390Wz0) b30.next();
            map.put(Long.valueOf(((C3952ee1) c2390Wz0.b).a), Integer.valueOf(c2390Wz0.a));
        }
        Iterator it2 = arrayList.iterator();
        int size = 0;
        while (it2.hasNext()) {
            C3952ee1 c3952ee1 = (C3952ee1) it2.next();
            if (c3952ee1.a != 0) {
                String str = c3952ee1.b;
                if (!AbstractC8011tn2.o(str)) {
                    long j2 = c3952ee1.a;
                    Integer num = (Integer) map.get(Long.valueOf(j2));
                    String str2 = c3952ee1.c;
                    if (num != null) {
                        C3952ee1 c3952ee2 = (C3952ee1) list.get(num.intValue());
                        boolean zB = true ^ AbstractC2894ag3.b(c3952ee2.b, str);
                        C3952ee1 c3952ee1A = C3952ee1.a(c3952ee1, 0L, null, null, 0L, AbstractC9041xe1.a(str2, str), Math.max(c3952ee2.g, c3952ee1.g), c3952ee2.h, (zB || !AbstractC2894ag3.b(c3952ee2.c, str2)) ? j : c3952ee2.i, c3952ee2.j, c3952ee2.k, c3952ee2.l, c3952ee2.m, c3952ee2.n, c3952ee2.o, zB ? 0L : c3952ee2.p, zB ? "" : c3952ee2.q, c3952ee2.r, 31);
                        if (!c3952ee2.equals(c3952ee1A)) {
                            list.set(num.intValue(), c3952ee1A);
                        }
                    } else {
                        list.add(C3952ee1.a(c3952ee1, 0L, null, null, 0L, AbstractC9041xe1.a(str2, str), 0, null, 0L, 0L, 0, null, 0L, 0L, null, 0L, null, false, 262111));
                        map.put(Long.valueOf(j2), Integer.valueOf(list.size() - 1));
                    }
                    size++;
                }
            }
        }
        if (!set.isEmpty()) {
            int size2 = list.size();
            AbstractC8159uM.w(list, new C4395gI0(set, 1), true);
            size += size2 - list.size();
        }
        if (size > 0 && list.size() > 1) {
            AbstractC7891tM.t(list, new C6793pF0(19));
        }
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    public static ArrayList b(String str) {
        ArrayList arrayList;
        JSONArray jSONArray;
        try {
            Character chF = AbstractC5868ln2.F(AbstractC5868ln2.w0(str).toString());
            if (chF != null && chF.charValue() == '[') {
                jSONArray = new JSONArray(str);
            } else {
                if (chF == null || chF.charValue() != '{') {
                    return null;
                }
                jSONArray = new JSONObject(str).optJSONArray("facts");
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
            }
            arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("text");
                    if (!AbstractC8011tn2.o(strOptString)) {
                        arrayList.add(new C3952ee1(jSONObjectOptJSONObject.optLong("id"), strOptString, jSONObjectOptJSONObject.optString("category", "general"), jSONObjectOptJSONObject.optLong("createdAt"), jSONObjectOptJSONObject.optString("source", ""), jSONObjectOptJSONObject.optString("type", ""), jSONObjectOptJSONObject.optInt("importance", 0), jSONObjectOptJSONObject.optString("origin", ""), jSONObjectOptJSONObject.optLong("updatedAt", 0L), jSONObjectOptJSONObject.optLong("lastUsedAt", 0L), jSONObjectOptJSONObject.optInt("useCount", 0), jSONObjectOptJSONObject.optString("provenance", ""), jSONObjectOptJSONObject.optLong("docId", 0L), jSONObjectOptJSONObject.optLong("hiddenBy", 0L), jSONObjectOptJSONObject.optString("hiddenWhy", ""), jSONObjectOptJSONObject.optLong("eventAt", 0L), jSONObjectOptJSONObject.optString("attr", ""), jSONObjectOptJSONObject.optBoolean("restored", false)));
                    }
                }
                i++;
                jSONArray = jSONArray;
            }
        } catch (Exception unused) {
            arrayList = null;
        }
        return arrayList;
    }

    public static String c(List list, long j) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3952ee1 c3952ee1 = (C3952ee1) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c3952ee1.a);
            jSONObject.put("text", c3952ee1.b);
            jSONObject.put("category", c3952ee1.c);
            jSONObject.put("createdAt", c3952ee1.d);
            String str = c3952ee1.e;
            if (str.length() > 0) {
                jSONObject.put("source", str);
            }
            jSONObject.put("type", c3952ee1.f);
            jSONObject.put("importance", c3952ee1.g);
            jSONObject.put("origin", c3952ee1.h);
            jSONObject.put("updatedAt", c3952ee1.i);
            jSONObject.put("lastUsedAt", c3952ee1.j);
            jSONObject.put("useCount", c3952ee1.k);
            String str2 = c3952ee1.l;
            if (str2.length() > 0) {
                jSONObject.put("provenance", str2);
            }
            long j2 = c3952ee1.m;
            if (j2 != 0) {
                jSONObject.put("docId", j2);
            }
            long j3 = c3952ee1.n;
            if (j3 != 0) {
                jSONObject.put("hiddenBy", j3);
            }
            String str3 = c3952ee1.o;
            if (str3.length() > 0) {
                jSONObject.put("hiddenWhy", str3);
            }
            long j4 = c3952ee1.p;
            if (j4 != 0) {
                jSONObject.put("eventAt", j4);
            }
            String str4 = c3952ee1.q;
            if (str4.length() > 0) {
                jSONObject.put("attr", str4);
            }
            if (c3952ee1.r) {
                jSONObject.put("restored", true);
            }
            jSONArray.put(jSONObject);
        }
        return new JSONObject().put("schema", 3).put("savedAt", j).put("facts", jSONArray).toString();
    }
}
