package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FT {
    public static final C8289uq0 h = new C8289uq0();
    public static volatile FT i;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public List e;
    public final C2544Yl2 f;
    public final ZN1 g;

    public FT(Context context) {
        this.a = new File(context.getFilesDir(), "content.json");
        Q50 q50 = Q50.O;
        this.e = q50;
        C2544Yl2 c2544Yl2A = U63.a(q50);
        this.f = c2544Yl2A;
        this.g = new ZN1(c2544Yl2A);
    }

    public static final List a(FT ft, ArrayList arrayList) {
        ft.getClass();
        if (arrayList.size() <= 400) {
            return arrayList;
        }
        int size = arrayList.size() - 400;
        HashSet hashSet = new HashSet();
        for (EnumC8723wT enumC8723wT : AbstractC6820pM.i(EnumC8723wT.V, EnumC8723wT.R, EnumC8723wT.S)) {
            if (size <= 0) {
                break;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((XS) obj).n == enumC8723wT) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new BT(0)), size).iterator();
            while (it.hasNext()) {
                hashSet.add(Long.valueOf(((XS) it.next()).a));
                size--;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!hashSet.contains(Long.valueOf(((XS) obj2).a))) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    public static List e(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it).a()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static XS f(JSONObject jSONObject) {
        Object obj;
        Object next;
        Object next2;
        Q50 q50;
        String str;
        List list;
        List list2;
        String str2;
        List list3;
        List list4;
        C5954m70 c5954m70 = YS.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            obj = null;
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((YS) next).O, jSONObject.optString("kind")));
        YS ys = (YS) next;
        if (ys == null) {
            return null;
        }
        C5954m70 c5954m71 = EnumC4438gT.a0;
        C2974b0 c2974b0K2 = AbstractC0707Gu0.k(c5954m71, c5954m71);
        do {
            if (!c2974b0K2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = c2974b0K2.next();
        } while (!AbstractC2894ag3.b(((EnumC4438gT) next2).O, jSONObject.optString("platform")));
        EnumC4438gT enumC4438gT = (EnumC4438gT) next2;
        if (enumC4438gT == null) {
            return null;
        }
        C5954m70 c5954m72 = EnumC8723wT.X;
        C2974b0 c2974b0K3 = AbstractC0707Gu0.k(c5954m72, c5954m72);
        while (c2974b0K3.hasNext()) {
            Object next3 = c2974b0K3.next();
            if (AbstractC2894ag3.b(((EnumC8723wT) next3).O, jSONObject.optString("status"))) {
                obj = next3;
                break;
            }
        }
        EnumC8723wT enumC8723wT = (EnumC8723wT) obj;
        EnumC8723wT enumC8723wT2 = enumC8723wT == null ? EnumC8723wT.R : enumC8723wT;
        long jOptLong = jSONObject.optLong("id", 0L);
        long jOptLong2 = jSONObject.optLong("businessId", 0L);
        String strOptString = jSONObject.optString("title");
        String strOptString2 = jSONObject.optString("hook");
        String strOptString3 = jSONObject.optString("caption");
        String strOptString4 = jSONObject.optString("cta");
        String strOptString5 = jSONObject.optString("body");
        String strOptString6 = jSONObject.optString("pillar");
        List listE = e("hashtags", jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("slides");
        Q50 q51 = Q50.O;
        if (jSONArrayOptJSONArray != null) {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            q50 = q51;
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) it2.next();
                arrayList2.add(new C9568zc2(jSONObject2.optString("h"), jSONObject2.optString("b")));
                it2 = it2;
                strOptString4 = strOptString4;
            }
            str = strOptString4;
            list = arrayList2;
        } else {
            q50 = q51;
            str = strOptString4;
            list = q50;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("scenes");
        if (jSONArrayOptJSONArray2 != null) {
            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList3 = new ArrayList();
            YB0 it3 = zb0O2.iterator();
            while (it3.Q) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(it3.a());
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList3.add(jSONObjectOptJSONObject2);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            List list5 = list;
            while (it4.hasNext()) {
                JSONObject jSONObject3 = (JSONObject) it4.next();
                arrayList4.add(new GY1(jSONObject3.optString("t"), jSONObject3.optString("v"), jSONObject3.optString("o"), jSONObject3.optString("vo")));
                it4 = it4;
                list5 = list5;
                listE = listE;
                strOptString3 = strOptString3;
            }
            list2 = list5;
            str2 = strOptString3;
            list3 = listE;
            list4 = arrayList4;
        } else {
            list2 = list;
            str2 = strOptString3;
            list3 = listE;
            list4 = q50;
        }
        return new XS(jOptLong, jOptLong2, ys, enumC4438gT, strOptString, strOptString2, str2, list3, str, strOptString5, list2, list4, strOptString6, enumC8723wT2, jSONObject.optLong("plannedAt", 0L), jSONObject.optLong("createdAt", 0L), jSONObject.optLong("updatedAt", 0L), jSONObject.optLong("publishedAt", 0L), jSONObject.optLong("notifiedAt", 0L), e("images", jSONObject));
    }

    public static JSONObject g(XS xs) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", xs.a);
        jSONObject.put("businessId", xs.b);
        jSONObject.put("kind", xs.c.O);
        jSONObject.put("platform", xs.d.O);
        jSONObject.put("status", xs.n.O);
        jSONObject.put("title", xs.e);
        jSONObject.put("hook", xs.f);
        jSONObject.put("caption", xs.g);
        jSONObject.put("cta", xs.i);
        jSONObject.put("body", xs.j);
        jSONObject.put("pillar", xs.m);
        jSONObject.put("hashtags", new JSONArray((Collection) xs.h));
        JSONArray jSONArray = new JSONArray();
        for (C9568zc2 c9568zc2 : xs.k) {
            jSONArray.put(new JSONObject().put("h", c9568zc2.a).put("b", c9568zc2.b));
        }
        jSONObject.put("slides", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (GY1 gy1 : xs.l) {
            jSONArray2.put(new JSONObject().put("t", gy1.a).put("v", gy1.b).put("o", gy1.c).put("vo", gy1.d));
        }
        jSONObject.put("scenes", jSONArray2);
        jSONObject.put("plannedAt", xs.o);
        jSONObject.put("createdAt", xs.p);
        jSONObject.put("updatedAt", xs.q);
        jSONObject.put("publishedAt", xs.r);
        jSONObject.put("notifiedAt", xs.s);
        jSONObject.put("images", new JSONArray((Collection) xs.t));
        return jSONObject;
    }

    public final List b() {
        List list;
        synchronized (this.b) {
            c();
            list = (List) this.f.getValue();
        }
        return list;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 2));
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int i2 = 0;
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                XS xsF = f((JSONObject) it2.next());
                if (xsF != null) {
                    arrayList2.add(xsF);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList) {
                if (f((JSONObject) obj) == null) {
                    arrayList3.add(obj);
                }
            }
            this.e = arrayList3;
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Long.valueOf(((XS) it3.next()).a));
            }
            List listD = C4401gJ2.d(arrayList4);
            if (listD == arrayList4) {
                C2544Yl2 c2544Yl2 = this.f;
                c2544Yl2.getClass();
                c2544Yl2.j(null, arrayList2);
                return;
            }
            ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            for (Object obj2 : arrayList2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                arrayList5.add(XS.a((XS) obj2, ((Number) listD.get(i2)).longValue(), null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, null, 1048574));
                i2 = i3;
            }
            d(arrayList5);
        } catch (Exception unused) {
        }
    }

    public final void d(List list) {
        C2544Yl2 c2544Yl2 = this.f;
        c2544Yl2.getClass();
        c2544Yl2.j(null, list);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && this.e.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((XS) it.next()));
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                jSONArray.put((JSONObject) it2.next());
            }
            Bb3.o(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public final Object h(XS xs, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new ET(this, xs, null), interfaceC4174fU);
    }

    public final boolean i(XS xs) {
        boolean z;
        synchronized (this.b) {
            try {
                c();
                Iterable iterable = (Iterable) this.f.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((XS) it.next()).a == xs.a) {
                            Iterable<XS> iterable2 = (Iterable) this.f.getValue();
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable2, 10));
                            for (XS xs2 : iterable2) {
                                if (xs2.a == xs.a) {
                                    xs2 = xs;
                                }
                                arrayList.add(xs2);
                            }
                            d(arrayList);
                            z = true;
                        }
                    }
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
