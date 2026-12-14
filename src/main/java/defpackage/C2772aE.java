package defpackage;

import android.content.Context;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: aE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2772aE {
    public static final H53 k = new H53(22);
    public static volatile C2772aE l;
    public final File a;
    public final C3639dU b;
    public final AtomicReference c;
    public boolean d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public final ZN1 h;
    public long i;
    public boolean j;

    public C2772aE(Context context) {
        this.a = new File(context.getFilesDir(), "chat_history.json");
        C7747so2 c7747so2B = F63.b();
        AbstractC5651l00.b.getClass();
        this.b = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, XG2.P.v0(1)));
        this.c = new AtomicReference(null);
        Q50 q50 = Q50.O;
        C2544Yl2 c2544Yl2A = U63.a(q50);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(q50);
        this.g = c2544Yl2A2;
        this.h = new ZN1(c2544Yl2A2);
        this.i = System.currentTimeMillis();
    }

    public static ArrayList d(JSONArray jSONArray) throws JSONException {
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            JSONObject jSONObject = jSONArray.getJSONObject(((TB0) it).a());
            boolean zOptBoolean = jSONObject.optBoolean("m");
            arrayList.add(new C3040bE(jSONObject.optLong("at"), jSONObject.optString("t"), zOptBoolean));
        }
        return arrayList;
    }

    public static String g(long j) {
        return NK.e(j, new SimpleDateFormat("d MMM · HH:mm", Locale.getDefault()));
    }

    public static JSONArray h(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3040bE c3040bE = (C3040bE) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("m", c3040bE.a);
            jSONObject.put("t", c3040bE.b);
            jSONObject.put("at", c3040bE.c);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final synchronized void a(C3307cE c3307cE) {
        c();
        if (AbstractC8011tn2.o(c3307cE.b)) {
            return;
        }
        C2544Yl2 c2544Yl2 = this.e;
        Collection collection = (Collection) c2544Yl2.getValue();
        boolean z = c3307cE.a;
        ArrayList arrayListD0 = AbstractC6552oM.d0(new C3040bE(System.currentTimeMillis(), c3307cE.b, z), collection);
        c2544Yl2.getClass();
        c2544Yl2.j(null, arrayListD0);
        e();
    }

    public final void b() {
        Object next;
        List list = (List) this.e.getValue();
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!((C3040bE) next).a));
        C3040bE c3040bE = (C3040bE) next;
        if (c3040bE == null) {
            c3040bE = (C3040bE) AbstractC6552oM.I(list);
        }
        List listSingletonList = Collections.singletonList(new C5244jU(this.i, AbstractC5868ln2.p0(60, c3040bE.b.replace('\n', ' ')), list));
        C2544Yl2 c2544Yl2 = this.g;
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) c2544Yl2.getValue(), listSingletonList), 50);
        c2544Yl2.getClass();
        c2544Yl2.j(null, listL0);
    }

    public final void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        C3440cj c3440cjB = X53.b(this.a, C9616zn.o0);
        this.d = X53.e(c3440cjB);
        String str = c3440cjB.a;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.i = jSONObject.optLong("currentStartedAt", System.currentTimeMillis());
            C2544Yl2 c2544Yl2 = this.e;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("current");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            ArrayList arrayListD = d(jSONArrayOptJSONArray);
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayListD);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("past");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            C2544Yl2 c2544Yl3 = this.g;
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(it.a());
                long jOptLong = jSONObject2.optLong("id");
                String strOptString = jSONObject2.optString("title");
                JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("lines");
                if (jSONArrayOptJSONArray3 == null) {
                    jSONArrayOptJSONArray3 = new JSONArray();
                }
                arrayList.add(new C5244jU(jOptLong, strOptString, d(jSONArrayOptJSONArray3)));
            }
            List listL0 = AbstractC6552oM.l0(arrayList, 50);
            c2544Yl3.getClass();
            c2544Yl3.j(null, listL0);
        } catch (Throwable unused) {
        }
    }

    public final void e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("currentStartedAt", this.i);
        C2544Yl2 c2544Yl2 = this.e;
        jSONObject.put("current", h((List) c2544Yl2.getValue()));
        JSONArray jSONArray = new JSONArray();
        C2544Yl2 c2544Yl3 = this.g;
        for (C5244jU c5244jU : (Iterable) c2544Yl3.getValue()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c5244jU.a);
            jSONObject2.put("title", c5244jU.b);
            jSONObject2.put("lines", h(c5244jU.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("past", jSONArray);
        String string = jSONObject.toString();
        boolean z = this.d;
        boolean z2 = ((List) c2544Yl2.getValue()).isEmpty() && ((List) c2544Yl3.getValue()).isEmpty();
        if (z && z2) {
            return;
        }
        this.c.set(string);
        AbstractC5030if3.f(this.b, null, 0, new ZD(this, null), 3);
    }

    public final synchronized ArrayList f() {
        Object c5244jU;
        try {
            c();
            List list = (List) this.e.getValue();
            c5244jU = null;
            if (!list.isEmpty()) {
                long j = this.i;
                for (Object obj : list) {
                    if (!((C3040bE) obj).a) {
                        c5244jU = obj;
                        break;
                    }
                }
                C3040bE c3040bE = (C3040bE) c5244jU;
                if (c3040bE == null) {
                    c3040bE = (C3040bE) AbstractC6552oM.I(list);
                }
                c5244jU = new C5244jU(j, AbstractC5868ln2.p0(60, c3040bE.b.replace('\n', ' ')), list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return AbstractC6552oM.c0((Iterable) this.g.getValue(), AbstractC6820pM.j(c5244jU));
    }
}
