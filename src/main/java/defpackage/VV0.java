package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VV0 {
    public static final C8128uE0 k = new C8128uE0();
    public static volatile VV0 l;
    public final File a;
    public final C3639dU b;
    public final C2544Yl2 c;
    public final ZN1 d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public final ZN1 h;
    public volatile boolean i;
    public volatile boolean j;

    public VV0(Context context) {
        this.a = new File(context.getFilesDir(), "market.json");
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.b = c3639dUD;
        Q50 q50 = Q50.O;
        C2544Yl2 c2544Yl2A = U63.a(q50);
        this.c = c2544Yl2A;
        this.d = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(q50);
        this.e = c2544Yl2A2;
        this.f = new ZN1(c2544Yl2A2);
        C2544Yl2 c2544Yl2A3 = U63.a(q50);
        this.g = c2544Yl2A3;
        this.h = new ZN1(c2544Yl2A3);
        AbstractC5030if3.f(c3639dUD, null, 0, new TV0(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    public static ZK1 a(VV0 vv0, String str, String str2, double d, Boolean bool, Double d2, String str3, int i) {
        int i2;
        boolean zBooleanValue;
        boolean z;
        String str4;
        String str5 = (i & 32) != 0 ? "" : str3;
        synchronized (vv0) {
            try {
                vv0.e();
                String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
                if (upperCase.length() == 0 || d <= 0.0d) {
                    return null;
                }
                Iterable iterable = (Iterable) vv0.g.getValue();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = iterable.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((ZK1) it.next()).b() && (i2 = i2 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if (i2 >= 30) {
                    return null;
                }
                if (bool == null) {
                    zBooleanValue = true;
                    if (d2 != null && d < d2.doubleValue()) {
                        z = false;
                    }
                    long jH = vv0.h();
                    if (AbstractC8011tn2.o(str2)) {
                        str4 = upperCase;
                    } else {
                        str4 = str2;
                    }
                    ZK1 zk1 = new ZK1(jH, upperCase, str4, z, d, str5, System.currentTimeMillis(), null, false);
                    C2544Yl2 c2544Yl2 = vv0.g;
                    ArrayList arrayListD0 = AbstractC6552oM.d0(zk1, (Collection) c2544Yl2.getValue());
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, arrayListD0);
                    vv0.i();
                    return zk1;
                }
                zBooleanValue = bool.booleanValue();
                z = zBooleanValue;
                long jH2 = vv0.h();
                if (AbstractC8011tn2.o(str2)) {
                    str4 = upperCase;
                } else {
                    str4 = str2;
                }
                ZK1 zk2 = new ZK1(jH2, upperCase, str4, z, d, str5, System.currentTimeMillis(), null, false);
                C2544Yl2 c2544Yl3 = vv0.g;
                ArrayList arrayListD1 = AbstractC6552oM.d0(zk2, (Collection) c2544Yl3.getValue());
                c2544Yl3.getClass();
                c2544Yl3.j(null, arrayListD1);
                vv0.i();
                return zk2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized C2354Wq0 b(String str, String str2, double d, double d2) {
        Object next;
        C2354Wq0 c2354Wq0;
        try {
            e();
            String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
            if (upperCase.length() != 0 && d > 0.0d && d2 > 0.0d) {
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((C2354Wq0) next).a, upperCase));
                C2354Wq0 c2354Wq1 = (C2354Wq0) next;
                if (c2354Wq1 == null) {
                    c2354Wq0 = new C2354Wq0(upperCase, AbstractC8011tn2.o(str2) ? upperCase : str2, d, d2, System.currentTimeMillis());
                } else {
                    double d3 = c2354Wq1.c;
                    double d4 = d3 + d;
                    c2354Wq0 = new C2354Wq0(c2354Wq1.a, c2354Wq1.b, d4, ((d * d2) + (d3 * c2354Wq1.d)) / d4, c2354Wq1.e);
                }
                C2544Yl2 c2544Yl2 = this.e;
                Iterable iterable = (Iterable) c2544Yl2.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!AbstractC2894ag3.b(((C2354Wq0) obj).a, upperCase)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayListD0 = AbstractC6552oM.d0(c2354Wq0, arrayList);
                c2544Yl2.getClass();
                c2544Yl2.j(null, arrayListD0);
                i();
                return c2354Wq0;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean c(String str, String str2, String str3) {
        e();
        String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
        if (upperCase.length() != 0 && !f(upperCase)) {
            if (((List) this.c.getValue()).size() >= 40) {
                return false;
            }
            C2544Yl2 c2544Yl2 = this.c;
            ArrayList arrayListD0 = AbstractC6552oM.d0(new C5771lR2(upperCase, System.currentTimeMillis(), AbstractC8011tn2.o(str2) ? upperCase : str2, str3), (Collection) c2544Yl2.getValue());
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayListD0);
            i();
            return true;
        }
        return false;
    }

    public final ArrayList d() {
        e();
        Iterable iterable = (Iterable) this.g.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((ZK1) obj).b()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized void e() {
        if (this.i) {
            return;
        }
        this.i = true;
        g();
    }

    public final boolean f(String str) {
        e();
        Iterable iterable = (Iterable) this.c.getValue();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (AbstractC8011tn2.n(((C5771lR2) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ZK1 zk1;
        JSONArray jSONArray;
        C2354Wq0 c2354Wq0;
        C5771lR2 c5771lR2;
        C5771lR2 c5771lR3;
        try {
            C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 7));
            this.j = X53.e(c3440cjB);
            String str = c3440cjB.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            C2544Yl2 c2544Yl2 = this.c;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("watchlist");
            Object arrayList3 = Q50.O;
            String str2 = null;
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("symbol");
                        String str3 = AbstractC8011tn2.o(strOptString) ^ true ? strOptString : null;
                        if (str3 == null) {
                            c5771lR3 = null;
                        } else {
                            c5771lR3 = new C5771lR2(str3, jSONObjectOptJSONObject.optLong("addedAt"), jSONObjectOptJSONObject.optString("name", str3), jSONObjectOptJSONObject.optString("note"));
                        }
                        c5771lR2 = c5771lR3;
                    } else {
                        c5771lR2 = null;
                    }
                    if (c5771lR2 != null) {
                        arrayList.add(c5771lR2);
                    }
                }
            } else {
                arrayList = arrayList3;
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
            C2544Yl2 c2544Yl3 = this.e;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("holdings");
            if (jSONArrayOptJSONArray2 != null) {
                ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                arrayList2 = new ArrayList();
                YB0 it2 = zb0O2.iterator();
                while (it2.Q) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(it2.a());
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("symbol");
                        if (!AbstractC8011tn2.o(strOptString2)) {
                            str2 = strOptString2;
                        }
                        if (str2 == null) {
                            jSONArray = jSONArrayOptJSONArray2;
                            c2354Wq0 = null;
                        } else {
                            jSONArray = jSONArrayOptJSONArray2;
                            double dOptDouble = jSONObjectOptJSONObject2.optDouble("qty", 0.0d);
                            double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("avgPrice", 0.0d);
                            if (dOptDouble <= 0.0d || dOptDouble2 <= 0.0d) {
                                c2354Wq0 = null;
                            } else {
                                c2354Wq0 = new C2354Wq0(str2, jSONObjectOptJSONObject2.optString("name", str2), dOptDouble, dOptDouble2, jSONObjectOptJSONObject2.optLong("addedAt"));
                            }
                        }
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        c2354Wq0 = null;
                    }
                    if (c2354Wq0 != null) {
                        arrayList2.add(c2354Wq0);
                    }
                    jSONArrayOptJSONArray2 = jSONArray;
                    str2 = null;
                }
            } else {
                arrayList2 = arrayList3;
            }
            c2544Yl3.getClass();
            c2544Yl3.j(null, arrayList2);
            C2544Yl2 c2544Yl4 = this.g;
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("alerts");
            if (jSONArrayOptJSONArray3 != null) {
                ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray3.length());
                arrayList3 = new ArrayList();
                YB0 it3 = zb0O3.iterator();
                while (it3.Q) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(it3.a());
                    if (jSONObjectOptJSONObject3 != null) {
                        String strOptString3 = jSONObjectOptJSONObject3.optString("symbol");
                        if (!(!AbstractC8011tn2.o(strOptString3))) {
                            strOptString3 = null;
                        }
                        if (strOptString3 == null) {
                            zk1 = null;
                        } else {
                            double dOptDouble3 = jSONObjectOptJSONObject3.optDouble("price", 0.0d);
                            if (dOptDouble3 <= 0.0d) {
                                zk1 = null;
                            } else {
                                long jOptLong = jSONObjectOptJSONObject3.optLong("id");
                                Long lValueOf = Long.valueOf(jOptLong);
                                if (jOptLong <= 0) {
                                    lValueOf = null;
                                }
                                zk1 = new ZK1(lValueOf != null ? lValueOf.longValue() : h(), strOptString3, jSONObjectOptJSONObject3.optString("name", strOptString3), jSONObjectOptJSONObject3.optBoolean("above", true), dOptDouble3, jSONObjectOptJSONObject3.optString("note"), jSONObjectOptJSONObject3.optLong("createdAt"), jSONObjectOptJSONObject3.has("firedAt") ? Long.valueOf(jSONObjectOptJSONObject3.optLong("firedAt")) : null, jSONObjectOptJSONObject3.optBoolean("repeat", false));
                            }
                        }
                    } else {
                        zk1 = null;
                    }
                    if (zk1 != null) {
                        arrayList3.add(zk1);
                    }
                }
            }
            c2544Yl4.getClass();
            c2544Yl4.j(null, arrayList3);
        } catch (Exception unused) {
        }
    }

    public final synchronized long h() {
        long jCurrentTimeMillis;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            Iterable iterable = (Iterable) this.g.getValue();
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ZK1) it.next()).a));
            }
            while (AbstractC6552oM.t0(arrayList).contains(Long.valueOf(jCurrentTimeMillis))) {
                jCurrentTimeMillis++;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jCurrentTimeMillis;
    }

    public final void i() {
        AbstractC5030if3.f(this.b, null, 0, new UV0(this, (List) this.c.getValue(), (List) this.e.getValue(), (List) this.g.getValue(), null), 3);
    }

    public final synchronized int j(String str) {
        int size;
        try {
            e();
            List list = (List) this.g.getValue();
            C2544Yl2 c2544Yl2 = this.g;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC8011tn2.n(((ZK1) obj).b, AbstractC5868ln2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
            size = list.size() - ((List) this.g.getValue()).size();
            if (size > 0) {
                i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return size;
    }

    public final synchronized boolean k(String str) {
        try {
            e();
            List list = (List) this.e.getValue();
            C2544Yl2 c2544Yl2 = this.e;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC8011tn2.n(((C2354Wq0) obj).a, AbstractC5868ln2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
            if (((List) this.e.getValue()).size() == list.size()) {
                return false;
            }
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean l(String str) {
        try {
            e();
            List list = (List) this.c.getValue();
            C2544Yl2 c2544Yl2 = this.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!AbstractC8011tn2.n(((C5771lR2) obj).a, AbstractC5868ln2.s0(str).toString())) {
                    arrayList.add(obj);
                }
            }
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
            if (((List) this.c.getValue()).size() == list.size()) {
                return false;
            }
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
