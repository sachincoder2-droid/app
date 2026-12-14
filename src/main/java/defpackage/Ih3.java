package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ih3 {
    public static final R22 a(InterfaceC5400k32 interfaceC5400k32, InterfaceC9364yr interfaceC9364yr) {
        boolean z = interfaceC5400k32.k() == 1;
        return new R22(c(interfaceC5400k32.e(), z, true, interfaceC5400k32.f(), interfaceC9364yr), c(interfaceC5400k32.j(), z, false, interfaceC5400k32.i(), interfaceC9364yr), z);
    }

    public static final Q22 b(InterfaceC5400k32 interfaceC5400k32, N22 n22, Q22 q22) {
        int i = interfaceC5400k32.a() ? n22.c : n22.d;
        if ((interfaceC5400k32.a() ? interfaceC5400k32.f() : interfaceC5400k32.i()) != n22.b) {
            return n22.a(i);
        }
        InterfaceC2793aJ0 interfaceC2793aJ0A = AbstractC3969eh3.a(new C3117bX0(n22, i));
        InterfaceC2793aJ0 interfaceC2793aJ0A2 = AbstractC3969eh3.a(new T22(n22, i, interfaceC5400k32.a() ? n22.d : n22.c, interfaceC5400k32, interfaceC2793aJ0A));
        if (n22.a != q22.c) {
            return (Q22) interfaceC2793aJ0A2.getValue();
        }
        int i2 = n22.e;
        if (i == i2) {
            return q22;
        }
        GA2 ga2 = n22.f;
        if (((Number) interfaceC2793aJ0A.getValue()).intValue() != ga2.f(i2)) {
            return (Q22) interfaceC2793aJ0A2.getValue();
        }
        int i3 = q22.b;
        long jL = ga2.l(i3);
        boolean zA = interfaceC5400k32.a();
        if (i2 != -1) {
            if (i != i2) {
                if (!(zA ^ (n22.b() == 1))) {
                }
            }
            return n22.a(i);
        }
        int i4 = SA2.c;
        return (i3 == ((int) (jL >> 32)) || i3 == ((int) (jL & 4294967295L))) ? (Q22) interfaceC2793aJ0A2.getValue() : n22.a(i);
    }

    public static final Q22 c(N22 n22, boolean z, boolean z2, int i, InterfaceC9364yr interfaceC9364yr) {
        long j;
        int i2 = z2 ? n22.c : n22.d;
        if (i != n22.b) {
            return n22.a(i2);
        }
        long jL = interfaceC9364yr.l(n22, i2);
        if (z ^ z2) {
            int i3 = SA2.c;
            j = jL >> 32;
        } else {
            int i4 = SA2.c;
            j = 4294967295L & jL;
        }
        return n22.a((int) j);
    }

    public static final Q22 d(Q22 q22, N22 n22, int i) {
        return new Q22(n22.f.a(i), i, q22.c);
    }

    public static C3064bK e(JSONObject jSONObject) {
        String str;
        List list;
        long j;
        List list2;
        String strOptString = jSONObject.optString("slug");
        String strOptString2 = jSONObject.optString("name");
        String strOptString3 = AbstractC8011tn2.o(strOptString2) ? jSONObject.optString("slug") : strOptString2;
        String strOptString4 = jSONObject.optString("brief");
        String strOptString5 = jSONObject.optString("kind", "web");
        String strOptString6 = jSONObject.optString("entry", "index.html");
        long jOptLong = jSONObject.optLong("createdAt");
        long jOptLong2 = jSONObject.optLong("updatedAt");
        String strOptString7 = jSONObject.optString("githubRepo");
        String strOptString8 = jSONObject.optString("githubUrl");
        String strOptString9 = jSONObject.optString("siteName");
        String strOptString10 = jSONObject.optString("siteUrl");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("revisions");
        String str2 = "at";
        Q50 q50 = Q50.O;
        if (jSONArrayOptJSONArray == null) {
            str = strOptString7;
            list = q50;
        } else {
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            int i = 0;
            while (i < length) {
                int i2 = length;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                JSONArray jSONArray = jSONArrayOptJSONArray;
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new C2796aK(jSONObjectOptJSONObject.optLong("at"), jSONObjectOptJSONObject.optString("request"), jSONObjectOptJSONObject.optString("summary"), jSONObjectOptJSONObject.optBoolean("ok"), jSONObjectOptJSONObject.optInt("filesTouched"), jSONObjectOptJSONObject.optInt("turns"), jSONObjectOptJSONObject.optString("brainNote")));
                }
                i++;
                length = i2;
                jSONArrayOptJSONArray = jSONArray;
                strOptString7 = strOptString7;
            }
            str = strOptString7;
            list = arrayList;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("feedback");
        if (jSONArrayOptJSONArray2 == null) {
            list2 = q50;
            j = jOptLong2;
        } else {
            ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray2.length());
            int i3 = 0;
            for (int length2 = jSONArrayOptJSONArray2.length(); i3 < length2; length2 = length2) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                JSONArray jSONArray2 = jSONArrayOptJSONArray2;
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList2.add(new ZJ(jSONObjectOptJSONObject2.optLong(str2), jSONObjectOptJSONObject2.optString("text"), jSONObjectOptJSONObject2.optBoolean("liked")));
                }
                i3++;
                jSONArrayOptJSONArray2 = jSONArray2;
                jOptLong2 = jOptLong2;
                str2 = str2;
            }
            j = jOptLong2;
            list2 = arrayList2;
        }
        return new C3064bK(strOptString, strOptString3, strOptString4, strOptString5, strOptString6, jOptLong, j, str, strOptString8, strOptString9, strOptString10, list, list2);
    }

    public static String f(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (XJ.b((String) it.next())) {
                    return "web";
                }
            }
        }
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (B52.i("py", "sh", "js", "rb", "php").contains(XJ.a((String) it2.next()))) {
                    return "script";
                }
            }
        }
        return "other";
    }

    public static final YJ1 g(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        I8 i8 = new I8(interfaceC0555Fi0, 9);
        ZF2.d(1, interfaceC0139Bi0);
        YJ1 yj1 = AbstractC3389cY1.a;
        return new YJ1(16, i8, interfaceC0139Bi0);
    }
}
