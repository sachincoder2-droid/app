package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9644zu {
    public static final C8289uq0 i = new C8289uq0();
    public static volatile C9644zu j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public final ZN1 h;

    public C9644zu(Context context) {
        this.a = new File(context.getFilesDir(), "business.json");
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(0L);
        this.g = c2544Yl2A2;
        this.h = new ZN1(c2544Yl2A2);
    }

    public static List f(String str, JSONObject jSONObject) {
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

    public static JSONObject g(C5625ku c5625ku) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c5625ku.a);
        jSONObject.put("name", c5625ku.b);
        jSONObject.put("type", c5625ku.c);
        jSONObject.put("location", c5625ku.d);
        jSONObject.put("audience", c5625ku.e);
        jSONObject.put("services", new JSONArray((Collection) c5625ku.f));
        jSONObject.put("usps", new JSONArray((Collection) c5625ku.g));
        jSONObject.put("tone", c5625ku.h);
        jSONObject.put("offers", new JSONArray((Collection) c5625ku.i));
        jSONObject.put("faqs", new JSONArray((Collection) c5625ku.j));
        jSONObject.put("handle", c5625ku.k);
        jSONObject.put("platforms", new JSONArray((Collection) c5625ku.l));
        jSONObject.put("pillars", new JSONArray((Collection) c5625ku.m));
        jSONObject.put("language", c5625ku.n);
        jSONObject.put("phone", c5625ku.o);
        jSONObject.put("website", c5625ku.p);
        jSONObject.put("createdAt", c5625ku.q);
        return jSONObject;
    }

    public static C5625ku h(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("name");
        if (AbstractC8011tn2.o(strOptString)) {
            return null;
        }
        return new C5625ku(jSONObject.optLong("id", 0L), strOptString, jSONObject.optString("type"), jSONObject.optString("location"), jSONObject.optString("audience"), f("services", jSONObject), f("usps", jSONObject), jSONObject.optString("tone"), f("offers", jSONObject), f("faqs", jSONObject), jSONObject.optString("handle"), f("platforms", jSONObject), f("pillars", jSONObject), jSONObject.optString("language"), jSONObject.optString("phone"), jSONObject.optString("website"), jSONObject.optLong("createdAt", 0L));
    }

    public final Object a(AbstractC4710hU abstractC4710hU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C6965pu(this, null), abstractC4710hU);
    }

    public final C5625ku b() {
        Object next;
        C5625ku c5625ku;
        synchronized (this.b) {
            try {
                d();
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C5625ku) next).a != ((Number) this.g.getValue()).longValue());
                c5625ku = (C5625ku) next;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5625ku;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, InterfaceC4174fU interfaceC4174fU) {
        C7500ru c7500ru;
        if (interfaceC4174fU instanceof C7500ru) {
            c7500ru = (C7500ru) interfaceC4174fU;
            int i2 = c7500ru.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7500ru.T = i2 - Integer.MIN_VALUE;
            } else {
                c7500ru = new C7500ru(this, interfaceC4174fU);
            }
        } else {
            c7500ru = new C7500ru(this, interfaceC4174fU);
        }
        Object objH = c7500ru.R;
        XU xu = XU.O;
        int i3 = c7500ru.T;
        if (i3 == 0) {
            Gg3.i(objH);
            c7500ru.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7768su(this, null, str), c7500ru);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        AbstractC6697ou abstractC6697ou = (AbstractC6697ou) objH;
        if (abstractC6697ou instanceof C6429nu) {
            return ((C6429nu) abstractC6697ou).a;
        }
        if (abstractC6697ou instanceof C5893lu) {
            return ((C5893lu) abstractC6697ou).a;
        }
        if (AbstractC2894ag3.b(abstractC6697ou, C6161mu.a)) {
            return null;
        }
        throw new C6288nN();
    }

    public final void d() {
        if (this.c) {
            return;
        }
        boolean z = true;
        this.c = true;
        try {
            C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 0));
            this.d = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("profiles");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int i2 = 0;
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (true) {
                if (!it.Q) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                C5625ku c5625kuH = jSONObjectOptJSONObject != null ? h(jSONObjectOptJSONObject) : null;
                if (c5625kuH != null) {
                    arrayList.add(c5625kuH);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((C5625ku) it2.next()).a));
            }
            List listD = C4401gJ2.d(arrayList2);
            if (listD == arrayList2) {
                z = false;
            }
            if (z) {
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    arrayList3.add(C5625ku.a((C5625ku) obj, ((Number) listD.get(i2)).longValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131070));
                    i2 = i3;
                }
                arrayList = arrayList3;
            }
            long jOptLong = jSONObject.optLong("activeId", 0L);
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((C5625ku) it3.next()).a == jOptLong) {
                        }
                    }
                    C2544Yl2 c2544Yl2 = this.e;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, arrayList);
                    C2544Yl2 c2544Yl3 = this.g;
                    Long lValueOf = Long.valueOf(jOptLong);
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, lValueOf);
                    if (z && jOptLong == jSONObject.optLong("activeId", 0L)) {
                        return;
                    }
                    e(arrayList, jOptLong);
                }
            }
            C5625ku c5625ku = (C5625ku) AbstractC6552oM.S(arrayList);
            jOptLong = c5625ku != null ? c5625ku.a : 0L;
            C2544Yl2 c2544Yl4 = this.e;
            c2544Yl4.getClass();
            c2544Yl4.j(null, arrayList);
            C2544Yl2 c2544Yl5 = this.g;
            Long lValueOf2 = Long.valueOf(jOptLong);
            c2544Yl5.getClass();
            c2544Yl5.j(null, lValueOf2);
            if (z) {
            }
            e(arrayList, jOptLong);
        } catch (Exception unused) {
        }
    }

    public final void e(List list, long j2) {
        this.e.i(list);
        C2544Yl2 c2544Yl2 = this.g;
        Long lValueOf = Long.valueOf(j2);
        c2544Yl2.getClass();
        c2544Yl2.j(null, lValueOf);
        boolean z = this.d;
        boolean zIsEmpty = list.isEmpty();
        if (z && zIsEmpty) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activeId", j2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((C5625ku) it.next()));
            }
            jSONObject.put("profiles", jSONArray);
            Bb3.o(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }
}
