package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class EH0 {
    public static final C7781sx0 i = new C7781sx0();
    public static volatile EH0 j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public final ZN1 h;

    public EH0(Context context) {
        this.a = new File(context.getFilesDir(), "kpi.json");
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(R50.O);
        this.g = c2544Yl2A2;
        this.h = new ZN1(c2544Yl2A2);
    }

    public final ArrayList a(long j2) {
        ArrayList arrayList;
        synchronized (this.b) {
            b();
            Iterable iterable = (Iterable) this.e.getValue();
            arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (((C6801pH0) obj).b == j2) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void b() {
        long j2;
        Object next;
        Object next2;
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 4));
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("entries");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int i2 = 0;
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                C6801pH0 c6801pH0 = null;
                j2 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                JSONObject jSONObject2 = (JSONObject) it2.next();
                C5954m70 c5954m70 = EnumC8408vH0.b0;
                c5954m70.getClass();
                C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
                do {
                    if (!c2974b0.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = c2974b0.next();
                } while (!AbstractC2894ag3.b(((EnumC8408vH0) next2).O, jSONObject2.optString("metric")));
                EnumC8408vH0 enumC8408vH0 = (EnumC8408vH0) next2;
                if (enumC8408vH0 != null) {
                    c6801pH0 = new C6801pH0(jSONObject2.optLong("id"), jSONObject2.optLong("businessId"), enumC8408vH0, jSONObject2.optDouble("value", 0.0d), jSONObject2.optString("channel"), jSONObject2.optLong("periodStart"), jSONObject2.optLong("periodEnd"), jSONObject2.optString("source"), jSONObject2.optLong("enteredAt"));
                }
                if (c6801pH0 != null) {
                    arrayList2.add(c6801pH0);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((C6801pH0) it3.next()).a));
            }
            List listD = C4401gJ2.d(arrayList3);
            if (listD != arrayList3) {
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                for (Object obj : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    arrayList4.add(C6801pH0.a((C6801pH0) obj, ((Number) listD.get(i2)).longValue(), 0L, 510));
                    i2 = i3;
                }
                arrayList2 = arrayList4;
            }
            HashMap map = new HashMap();
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("goals");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next3 = itKeys.next();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next3);
                    if (jSONObjectOptJSONObject3 != null) {
                        HashMap map2 = new HashMap();
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                        while (itKeys2.hasNext()) {
                            String next4 = itKeys2.next();
                            C5954m70 c5954m71 = EnumC8408vH0.b0;
                            c5954m71.getClass();
                            C2974b0 c2974b1 = new C2974b0(c5954m71, 0);
                            do {
                                if (!c2974b1.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = c2974b1.next();
                            } while (!AbstractC2894ag3.b(((EnumC8408vH0) next).O, next4));
                            EnumC8408vH0 enumC8408vH1 = (EnumC8408vH0) next;
                            if (enumC8408vH1 != null) {
                                map2.put(enumC8408vH1, Double.valueOf(jSONObjectOptJSONObject3.optDouble(next4, 0.0d)));
                                itKeys = itKeys;
                                j2 = 0;
                            } else {
                                j2 = 0;
                            }
                        }
                        long j3 = j2;
                        Iterator<String> it4 = itKeys;
                        Long lK = AbstractC7743sn2.k(next3);
                        if (lK != null) {
                            map.put(Long.valueOf(lK.longValue()), map2);
                        }
                        itKeys = it4;
                        j2 = j3;
                    }
                }
            }
            C2544Yl2 c2544Yl2 = this.e;
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList2);
            C2544Yl2 c2544Yl3 = this.g;
            c2544Yl3.getClass();
            c2544Yl3.j(null, map);
            if (listD != arrayList3) {
                c(arrayList2, map);
            }
        } catch (Exception unused) {
        }
    }

    public final void c(List list, Map map) {
        this.e.i(list);
        this.g.i(map);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && map.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6801pH0 c6801pH0 = (C6801pH0) it.next();
                jSONArray.put(new JSONObject().put("id", c6801pH0.a).put("businessId", c6801pH0.b).put("metric", c6801pH0.c.O).put("value", c6801pH0.d).put("channel", c6801pH0.e).put("periodStart", c6801pH0.f).put("periodEnd", c6801pH0.g).put("source", c6801pH0.h).put("enteredAt", c6801pH0.i));
            }
            jSONObject.put("entries", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                Map map2 = (Map) entry.getValue();
                String strValueOf = String.valueOf(jLongValue);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry entry2 : map2.entrySet()) {
                    jSONObject3.put(((EnumC8408vH0) entry2.getKey()).O, ((Number) entry2.getValue()).doubleValue());
                }
                jSONObject2.put(strValueOf, jSONObject3);
            }
            jSONObject.put("goals", jSONObject2);
            Bb3.o(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }
}
