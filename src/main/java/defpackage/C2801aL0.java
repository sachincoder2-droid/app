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

/* JADX INFO: renamed from: aL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2801aL0 {
    public static final C7057qE0 i = new C7057qE0(1);
    public static volatile C2801aL0 j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public volatile List h;

    public C2801aL0(Context context) {
        this.a = new File(context.getFilesDir(), "leads.json");
        Q50 q50 = Q50.O;
        C2544Yl2 c2544Yl2A = U63.a(q50);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
        this.g = U63.a(q50);
        this.h = C5934m30.a;
    }

    public static final JK0 a(C2801aL0 c2801aL0, JK0 jk0) {
        c2801aL0.e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterable iterable = (Iterable) c2801aL0.e.getValue();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((JK0) it.next()).a));
        }
        Long l = (Long) AbstractC6552oM.T(arrayList);
        long jLongValue = l != null ? l.longValue() : 0L;
        long j2 = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
        List list = C5934m30.a;
        JK0 jk0A = JK0.a(jk0, j2, 0L, null, null, null, null, null, null, null, null, null, null, jCurrentTimeMillis, jCurrentTimeMillis, 0L, C5934m30.a(jCurrentTimeMillis, 0, c2801aL0.h, jCurrentTimeMillis), 0, 86014);
        ArrayList arrayListD0 = AbstractC6552oM.d0(jk0A, (Collection) c2801aL0.e.getValue());
        int size = arrayListD0.size() - 1500;
        if (size > 0) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListD0) {
                if (((JK0) obj).k.a()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new C6793pF0(2)), size).iterator();
            while (it2.hasNext()) {
                hashSet.add(Long.valueOf(((JK0) it2.next()).a));
                size--;
            }
            if (size > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayListD0) {
                    if (!hashSet.contains(Long.valueOf(((JK0) obj2).a))) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it3 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList3, new C6793pF0(3)), size).iterator();
                while (it3.hasNext()) {
                    hashSet.add(Long.valueOf(((JK0) it3.next()).a));
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayListD0) {
                if (!hashSet.contains(Long.valueOf(((JK0) obj3).a))) {
                    arrayList4.add(obj3);
                }
            }
            arrayListD0 = arrayList4;
        }
        c2801aL0.f(arrayListD0, (List) c2801aL0.g.getValue());
        return jk0A;
    }

    public static JSONObject g(JK0 jk0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", jk0.a);
        jSONObject.put("businessId", jk0.b);
        jSONObject.put("name", jk0.c);
        jSONObject.put("phone", jk0.d);
        jSONObject.put("email", jk0.e);
        jSONObject.put("source", jk0.f);
        jSONObject.put("service", jk0.g);
        jSONObject.put("budget", jk0.h);
        jSONObject.put("location", jk0.i);
        jSONObject.put("urgency", jk0.j);
        jSONObject.put("stage", jk0.k.O);
        JSONArray jSONArray = new JSONArray();
        for (KK0 kk0 : jk0.l) {
            jSONArray.put(new JSONObject().put("at", kk0.a).put("text", kk0.b));
        }
        jSONObject.put("notes", jSONArray);
        jSONObject.put("createdAt", jk0.m);
        jSONObject.put("updatedAt", jk0.n);
        jSONObject.put("lastContactAt", jk0.o);
        jSONObject.put("nextFollowUpAt", jk0.p);
        jSONObject.put("dripStep", jk0.q);
        return jSONObject;
    }

    public static JK0 h(JSONObject jSONObject) {
        Object obj;
        String str;
        String str2;
        List list;
        String strOptString = jSONObject.optString("name");
        if (AbstractC8011tn2.o(strOptString)) {
            return null;
        }
        long jOptLong = jSONObject.optLong("id");
        long jOptLong2 = jSONObject.optLong("businessId");
        String strOptString2 = jSONObject.optString("phone");
        String strOptString3 = jSONObject.optString("email");
        String strOptString4 = jSONObject.optString("source");
        String strOptString5 = jSONObject.optString("service");
        String strOptString6 = jSONObject.optString("budget");
        String strOptString7 = jSONObject.optString("location");
        String strOptString8 = jSONObject.optString("urgency");
        C5954m70 c5954m70 = NK0.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (true) {
            if (!c2974b0K.hasNext()) {
                obj = null;
                break;
            }
            Object next = c2974b0K.next();
            C2974b0 c2974b0 = c2974b0K;
            if (AbstractC2894ag3.b(((NK0) next).O, jSONObject.optString("stage"))) {
                obj = next;
                break;
            }
            c2974b0K = c2974b0;
        }
        NK0 nk0 = (NK0) obj;
        NK0 nk1 = nk0 == null ? NK0.R : nk0;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("notes");
        if (jSONArrayOptJSONArray != null) {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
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
                arrayList2.add(new KK0(jSONObject2.optLong("at"), jSONObject2.optString("text")));
                it2 = it2;
                strOptString6 = strOptString6;
                strOptString7 = strOptString7;
            }
            str = strOptString6;
            str2 = strOptString7;
            list = arrayList2;
        } else {
            str = strOptString6;
            str2 = strOptString7;
            list = Q50.O;
        }
        return new JK0(jOptLong, jOptLong2, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, str, str2, strOptString8, nk1, list, jSONObject.optLong("createdAt"), jSONObject.optLong("updatedAt"), jSONObject.optLong("lastContactAt"), jSONObject.optLong("nextFollowUpAt"), jSONObject.optInt("dripStep"));
    }

    public final List b() {
        List list;
        synchronized (this.b) {
            e();
            list = (List) this.e.getValue();
        }
        return list;
    }

    public final Object c(long j2, AbstractC4710hU abstractC4710hU, String str) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new VK0(str, this, j2, null), abstractC4710hU);
    }

    public final Object d(long j2, AbstractC4710hU abstractC4710hU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new WK0(this, j2, null), abstractC4710hU);
    }

    public final void e() {
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 5));
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("leads");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (true) {
                if (!it.Q) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                JK0 jk0H = jSONObjectOptJSONObject != null ? h(jSONObjectOptJSONObject) : null;
                if (jk0H != null) {
                    arrayList.add(jk0H);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((JK0) it2.next()).a));
            }
            List listD = C4401gJ2.d(arrayList2);
            if (listD != arrayList2) {
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    arrayList3.add(JK0.a((JK0) obj, ((Number) listD.get(i2)).longValue(), 0L, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131070));
                    i2 = i3;
                }
                arrayList = arrayList3;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("templates");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
            ArrayList<JSONObject> arrayList4 = new ArrayList();
            YB0 it3 = zb0O2.iterator();
            while (it3.Q) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(it3.a());
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList4.add(jSONObjectOptJSONObject2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (JSONObject jSONObject2 : arrayList4) {
                String strOptString = jSONObject2.optString("key");
                String strOptString2 = jSONObject2.optString("body");
                C1168Lf1 c1168Lf1 = (AbstractC8011tn2.o(strOptString) || AbstractC8011tn2.o(strOptString2)) ? null : new C1168Lf1(jSONObject2.optLong("id"), strOptString, jSONObject2.optString("title", strOptString), strOptString2, jSONObject2.optString("subject"), false, 32);
                if (c1168Lf1 != null) {
                    arrayList5.add(c1168Lf1);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("drip");
            if (jSONArrayOptJSONArray3 != null) {
                ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray3.length());
                ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(zb0O3, 10));
                YB0 it4 = zb0O3.iterator();
                while (it4.Q) {
                    arrayList6.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(it4.a(), -1)));
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : arrayList6) {
                    int iIntValue = ((Number) obj2).intValue();
                    if (iIntValue >= 0 && iIntValue < 91) {
                        arrayList7.add(obj2);
                    }
                }
                List listJ0 = AbstractC6552oM.j0(AbstractC6552oM.C(arrayList7));
                if (!(true ^ listJ0.isEmpty())) {
                    listJ0 = null;
                }
                if (listJ0 != null) {
                    this.h = listJ0;
                }
            }
            C2544Yl2 c2544Yl2 = this.e;
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
            C2544Yl2 c2544Yl3 = this.g;
            c2544Yl3.getClass();
            c2544Yl3.j(null, arrayList5);
            if (listD != arrayList2) {
                f(arrayList, arrayList5);
            }
        } catch (Exception unused) {
        }
    }

    public final void f(List list, List list2) {
        this.e.i(list);
        this.g.i(list2);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && list2.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("drip", new JSONArray((Collection) this.h));
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((JK0) it.next()));
            }
            jSONObject.put("leads", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C1168Lf1 c1168Lf1 = (C1168Lf1) it2.next();
                jSONArray2.put(new JSONObject().put("id", c1168Lf1.a).put("key", c1168Lf1.b).put("title", c1168Lf1.c).put("body", c1168Lf1.d).put("subject", c1168Lf1.e));
            }
            jSONObject.put("templates", jSONArray2);
            Bb3.o(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public final Object i(JK0 jk0, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new ZK0(this, jk0, null), interfaceC4174fU);
    }
}
