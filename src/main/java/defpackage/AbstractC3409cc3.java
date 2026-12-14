package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: cc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3409cc3 {
    public static C6986pz0 a;
    public static C6986pz0 b;
    public static C6986pz0 c;

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    public static C5998mH1 a(String str) {
        Object nu1;
        Object nu2;
        XI1 xi1;
        boolean z;
        C3971ei0 c3971ei0;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        C5042ii0 c5042ii0 = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || !jSONObject.has("v")) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("me");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    xi1 = new XI1(strOptString, jSONObjectOptJSONObject.optString("name"));
                } else {
                    xi1 = null;
                }
            } else {
                xi1 = null;
            }
            List<JSONObject> listE = e(jSONObject.optJSONArray("friends"));
            ArrayList arrayList = new ArrayList();
            for (JSONObject jSONObject2 : listE) {
                String strOptString2 = jSONObject2.optString("id");
                if (strOptString2.length() == 0) {
                    c3971ei0 = null;
                } else {
                    String strOptString3 = jSONObject2.optString("name");
                    C7781sx0 c7781sx0 = EnumC8689wK1.P;
                    String strOptString4 = jSONObject2.optString("status");
                    c7781sx0.getClass();
                    c3971ei0 = new C3971ei0(strOptString2, strOptString3, C7781sx0.g(strOptString4), jSONObject2.optLong("last_seen", 0L));
                }
                if (c3971ei0 != null) {
                    arrayList.add(c3971ei0);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((C3971ei0) obj).a)) {
                    arrayList2.add(obj);
                }
            }
            List listL0 = AbstractC6552oM.l0(arrayList2, 250);
            List listE2 = e(jSONObject.optJSONArray("requests"));
            ArrayList arrayList3 = new ArrayList();
            Iterator it = listE2.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                JSONObject jSONObject3 = (JSONObject) it.next();
                String strOptString5 = jSONObject3.optString("id");
                C5042ii0 c5042ii1 = strOptString5.length() == 0 ? c5042ii0 : new C5042ii0(strOptString5, jSONObject3.optString("name"), jSONObject3.optBoolean("out", false));
                if (c5042ii1 != null) {
                    arrayList3.add(c5042ii1);
                }
                c5042ii0 = null;
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                C5042ii0 c5042ii2 = (C5042ii0) obj2;
                if (hashSet2.add(new C5911ly1(c5042ii2.a, Boolean.valueOf(c5042ii2.c)))) {
                    arrayList4.add(obj2);
                }
            }
            List<JSONObject> listE3 = e(jSONObject.optJSONArray("blocked"));
            ArrayList arrayList5 = new ArrayList();
            for (JSONObject jSONObject4 : listE3) {
                String strOptString6 = jSONObject4.optString("id");
                if (strOptString6.length() == 0) {
                    strOptString6 = null;
                }
                XI1 xi2 = strOptString6 != null ? new XI1(strOptString6, jSONObject4.optString("name")) : null;
                if (xi2 != null) {
                    arrayList5.add(xi2);
                }
            }
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (hashSet3.add(((XI1) obj3).a)) {
                    arrayList6.add(obj3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (JSONObject jSONObject5 : e(jSONObject.optJSONArray("threads"))) {
                String strOptString7 = jSONObject5.optString("peer");
                if (strOptString7.length() != 0) {
                    List<JSONObject> listE4 = e(jSONObject5.optJSONArray("messages"));
                    ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(listE4, 10));
                    for (JSONObject jSONObject6 : listE4) {
                        arrayList7.add(new E00(strOptString7, jSONObject6.optBoolean("me", z), jSONObject6.optString("text"), jSONObject6.optLong("ts", 0L), jSONObject6.optLong("seq", 0L)));
                        z = false;
                    }
                    List listM0 = AbstractC6552oM.m0(100, arrayList7);
                    z = false;
                    int iOptInt = jSONObject5.optInt("unread", 0);
                    linkedHashMap.put(strOptString7, new F00(iOptInt < 0 ? 0 : iOptInt, jSONObject5.optLong("read_seq", 0L), strOptString7, listM0));
                    if (linkedHashMap.size() >= 250) {
                        break;
                    }
                }
            }
            nu2 = new C5998mH1(xi1, listL0, arrayList4, arrayList6, linkedHashMap);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        return (C5998mH1) (nu2 instanceof NU1 ? null : nu2);
    }

    public static String b(C5998mH1 c5998mH1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        XI1 xi1 = c5998mH1.a;
        if (xi1 != null) {
            jSONObject.put("me", new JSONObject().put("id", xi1.a).put("name", xi1.b));
        }
        JSONArray jSONArray = new JSONArray();
        for (C3971ei0 c3971ei0 : c5998mH1.b) {
            jSONArray.put(new JSONObject().put("id", c3971ei0.a).put("name", c3971ei0.b).put("status", c3971ei0.c.O).put("last_seen", c3971ei0.d));
        }
        jSONObject.put("friends", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (C5042ii0 c5042ii0 : c5998mH1.c) {
            jSONArray2.put(new JSONObject().put("id", c5042ii0.a).put("name", c5042ii0.b).put("out", c5042ii0.c));
        }
        jSONObject.put("requests", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (XI1 xi2 : c5998mH1.d) {
            jSONArray3.put(new JSONObject().put("id", xi2.a).put("name", xi2.b));
        }
        jSONObject.put("blocked", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        for (F00 f00 : c5998mH1.e.values()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("peer", f00.a);
            jSONObject2.put("unread", f00.c);
            jSONObject2.put("read_seq", f00.d);
            JSONArray jSONArray5 = new JSONArray();
            for (E00 e00 : f00.b) {
                jSONArray5.put(new JSONObject().put("me", e00.b).put("text", e00.c).put("ts", e00.d).put("seq", e00.e));
            }
            jSONObject2.put("messages", jSONArray5);
            jSONArray4.put(jSONObject2);
        }
        jSONObject.put("threads", jSONArray4);
        return jSONObject.toString();
    }

    public static final C6986pz0 c() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1D = NK.d(19.46f, 8.0f, 0.79f, -1.75f);
        c0724Gy1D.g(22.0f, 5.46f);
        c0724Gy1D.d(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        c0724Gy1D.h(-1.75f, -0.79f);
        c0724Gy1D.g(19.46f, 2.0f);
        c0724Gy1D.d(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        c0724Gy1D.h(-0.79f, 1.75f);
        c0724Gy1D.g(16.0f, 4.54f);
        c0724Gy1D.d(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        c0724Gy1D.h(1.75f, 0.79f);
        c0724Gy1D.g(18.54f, 8.0f);
        c0724Gy1D.c(18.72f, 8.39f, 19.28f, 8.39f, 19.46f, 8.0f);
        AbstractC7896tN0.k(c0724Gy1D, 11.5f, 9.5f, 9.91f, 6.0f);
        c0724Gy1D.c(9.56f, 5.22f, 8.44f, 5.22f, 8.09f, 6.0f);
        c0724Gy1D.g(6.5f, 9.5f);
        c0724Gy1D.g(3.0f, 11.09f);
        c0724Gy1D.d(-0.78f, 0.36f, -0.78f, 1.47f, 0.0f, 1.82f);
        c0724Gy1D.h(3.5f, 1.59f);
        c0724Gy1D.g(8.09f, 18.0f);
        c0724Gy1D.d(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0.0f);
        c0724Gy1D.h(1.59f, -3.5f);
        c0724Gy1D.h(3.5f, -1.59f);
        c0724Gy1D.d(0.78f, -0.36f, 0.78f, -1.47f, 0.0f, -1.82f);
        c0724Gy1D.g(11.5f, 9.5f);
        c0724Gy1D.b();
        c0724Gy1D.i(18.54f, 16.0f);
        c0724Gy1D.h(-0.79f, 1.75f);
        c0724Gy1D.g(16.0f, 18.54f);
        c0724Gy1D.d(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        c0724Gy1D.h(1.75f, 0.79f);
        c0724Gy1D.g(18.54f, 22.0f);
        c0724Gy1D.d(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        c0724Gy1D.h(0.79f, -1.75f);
        c0724Gy1D.g(22.0f, 19.46f);
        c0724Gy1D.d(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        c0724Gy1D.h(-1.75f, -0.79f);
        c0724Gy1D.g(19.46f, 16.0f);
        c0724Gy1D.c(19.28f, 15.61f, 18.72f, 15.61f, 18.54f, 16.0f);
        c0724Gy1D.b();
        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static C5998mH1 d(C5998mH1 c5998mH1, String str) {
        Long l;
        Map mapSingletonMap;
        Map map = c5998mH1.e;
        F00 f00 = (F00) map.get(str);
        if (f00 == null) {
            return c5998mH1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : f00.b) {
            if (!((E00) obj).b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((E00) it.next()).e);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((E00) it.next()).e);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        long j = f00.d;
        F00 f00A = F00.a(f00, null, 0, Math.max(j, l != null ? l.longValue() : j), 3);
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, f00A);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, f00A);
            mapSingletonMap = linkedHashMap;
        }
        return C5998mH1.a(c5998mH1, null, null, null, null, mapSingletonMap, 15);
    }

    public static List e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        return arrayList;
    }

    public static C5998mH1 f(C5998mH1 c5998mH1, E00 e00) {
        Map mapH;
        Object obj;
        Map map = c5998mH1.e;
        String str = e00.a;
        F00 f00 = (F00) map.get(str);
        if (f00 == null) {
            f00 = new F00(e00.a);
        }
        F00 f01 = f00;
        long j = e00.e;
        boolean z = e00.b;
        List<E00> list = f01.b;
        if (j > 0 && (!(list instanceof Collection) || !list.isEmpty())) {
            for (E00 e01 : list) {
                if (e01.e == j && e01.b == z) {
                    return c5998mH1;
                }
            }
        }
        if (!z && j > 0 && j <= f01.d) {
            return c5998mH1;
        }
        List listM0 = AbstractC6552oM.m0(100, AbstractC6552oM.d0(e00, list));
        int i = f01.c;
        if (!z) {
            i++;
        }
        F00 f00A = F00.a(f01, listM0, i, 0L, 9);
        if (map.isEmpty()) {
            mapH = Collections.singletonMap(str, f00A);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, f00A);
            mapH = linkedHashMap;
        }
        if (mapH.size() > 250) {
            Collection collectionValues = mapH.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collectionValues) {
                if (!AbstractC2894ag3.b(((F00) obj2).a, str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    E00 e02 = (E00) AbstractC6552oM.S(((F00) next).b);
                    long j2 = e02 != null ? e02.d : 0L;
                    do {
                        Object next2 = it.next();
                        E00 e03 = (E00) AbstractC6552oM.S(((F00) next2).b);
                        long j3 = e03 != null ? e03.d : 0L;
                        if (j2 > j3) {
                            next = next2;
                            j2 = j3;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            F00 f02 = (F00) obj;
            if (f02 != null) {
                mapH = PU0.h(f02.a, mapH);
            }
        }
        return C5998mH1.a(c5998mH1, null, null, null, null, mapH, 15);
    }
}
