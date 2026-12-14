package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4503gh1 {
    public static volatile C4503gh1 j;
    public static volatile C4503gh1 l;
    public final /* synthetic */ int a;
    public final File b;
    public final C3639dU c;
    public final C2544Yl2 d;
    public final C2544Yl2 e;
    public boolean f;
    public final C0772Hk1 g;
    public volatile long h;
    public static final GD0 i = new GD0(4);
    public static final C7324rE0 k = new C7324rE0();

    public C4503gh1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "research.json");
                this.c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
                this.d = U63.a(null);
                this.e = U63.a(Q50.O);
                this.g = AbstractC9162y53.a();
                break;
            default:
                this.b = new File(context.getFilesDir(), "missions.json");
                this.c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
                this.d = U63.a(null);
                this.e = U63.a(Q50.O);
                this.g = AbstractC9162y53.a();
                break;
        }
    }

    public static C1068Kg1 e(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("plan");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("steps");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        String strOptString = jSONObject.optString("id", UUID.randomUUID().toString());
        String strOptString2 = jSONObject.optString("task");
        String strOptString3 = jSONObject.optString("norm");
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it).a()));
        }
        String strOptString4 = jSONObject.optString("status", "failed");
        ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
        Iterator it2 = zb0O2.iterator();
        while (((YB0) it2).Q) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(((TB0) it2).a());
            arrayList2.add(new C3165bh1(jSONObject2.optInt("step"), jSONObject2.optLong("at"), jSONObject2.optString("tool"), jSONObject2.optString("args"), jSONObject2.optString("result"), jSONObject2.optBoolean("ok")));
        }
        return new C1068Kg1(strOptString, strOptString2, strOptString3, arrayList, strOptString4, arrayList2, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
    }

    public static JSONObject f(C1068Kg1 c1068Kg1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c1068Kg1.a);
        jSONObject.put("task", c1068Kg1.b);
        jSONObject.put("norm", c1068Kg1.c);
        JSONArray jSONArray = new JSONArray();
        Iterator it = c1068Kg1.d.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObject.put("plan", jSONArray);
        jSONObject.put("status", c1068Kg1.e);
        JSONArray jSONArray2 = new JSONArray();
        for (C3165bh1 c3165bh1 : c1068Kg1.f) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("step", c3165bh1.a);
            jSONObject2.put("tool", c3165bh1.b);
            jSONObject2.put("args", c3165bh1.c);
            jSONObject2.put("ok", c3165bh1.d);
            jSONObject2.put("result", c3165bh1.e);
            jSONObject2.put("at", c3165bh1.f);
            jSONArray2.put(jSONObject2);
        }
        jSONObject.put("steps", jSONArray2);
        jSONObject.put("report", c1068Kg1.g);
        jSONObject.put("startedAt", c1068Kg1.h);
        Long l2 = c1068Kg1.i;
        if (l2 != null) {
            jSONObject.put("endedAt", l2.longValue());
        }
        return jSONObject;
    }

    public static String g(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt) || Qg3.j(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        List listO = AbstractC0094Ax.o("\\s+", 0, sb.toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static boolean i(String str, String str2) {
        if (str.equals(str2)) {
            return !AbstractC8011tn2.o(str);
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        List listD1 = AbstractC5868ln2.d0(str2, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listD1) {
            if (!AbstractC8011tn2.o((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Set setT1 = AbstractC6552oM.t0(arrayList2);
        if (setT0.isEmpty() || setT1.isEmpty()) {
            return false;
        }
        Set set = setT0;
        Set set2 = setT1;
        double size = AbstractC6552oM.N(set, set2).size();
        Set setS0 = AbstractC6552oM.s0(set);
        AbstractC8159uM.u(set2, setS0);
        return size / ((double) setS0.size()) >= 0.8d;
    }

    public static JSONObject n(VT1 vt1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", vt1.a);
        jSONObject.put("topic", vt1.b);
        jSONObject.put("status", vt1.c);
        jSONObject.put("questions", new JSONArray((Collection) vt1.d));
        JSONArray jSONArray = new JSONArray();
        for (C0223Cd0 c0223Cd0 : vt1.e) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("question", c0223Cd0.a);
            jSONObject2.put("summary", c0223Cd0.b);
            jSONObject2.put("sources", new JSONArray((Collection) c0223Cd0.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("findings", jSONArray);
        jSONObject.put("report", vt1.f);
        jSONObject.put("startedAt", vt1.g);
        Long l2 = vt1.h;
        if (l2 != null) {
            jSONObject.put("endedAt", l2.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static VT1 o(JSONObject jSONObject) {
        ?? arrayList;
        try {
            String string = jSONObject.getString("id");
            String strOptString = jSONObject.optString("topic");
            String strOptString2 = jSONObject.optString("status", "failed");
            List listP = p(jSONObject.optJSONArray("questions"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("findings");
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                    C0223Cd0 c0223Cd0 = jSONObjectOptJSONObject != null ? new C0223Cd0(jSONObjectOptJSONObject.optString("question"), jSONObjectOptJSONObject.optString("summary"), p(jSONObjectOptJSONObject.optJSONArray("sources"))) : null;
                    if (c0223Cd0 != null) {
                        arrayList.add(c0223Cd0);
                    }
                }
            } else {
                arrayList = Q50.O;
            }
            return new VT1(string, strOptString, strOptString2, listP, arrayList, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List p(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(jSONArray.optString(((TB0) it).a()));
        }
        return arrayList;
    }

    public synchronized void a(String str, C0223Cd0 c0223Cd0) {
        VT1 vt1 = (VT1) this.d.getValue();
        if (vt1 != null && AbstractC2894ag3.b(vt1.a, str)) {
            C2544Yl2 c2544Yl2 = this.d;
            VT1 vt1A = VT1.a(vt1, null, null, AbstractC6552oM.d0(c0223Cd0, vt1.e), null, null, 239);
            c2544Yl2.getClass();
            c2544Yl2.j(null, vt1A);
            h();
        }
    }

    public synchronized void b(String str, C3165bh1 c3165bh1) {
        C1068Kg1 c1068Kg1 = (C1068Kg1) this.d.getValue();
        if (c1068Kg1 == null) {
            return;
        }
        if (AbstractC2894ag3.b(c1068Kg1.a, str)) {
            C2544Yl2 c2544Yl2 = this.d;
            C1068Kg1 c1068Kg1A = C1068Kg1.a(c1068Kg1, null, null, AbstractC6552oM.d0(c3165bh1, c1068Kg1.f), null, null, 479);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1068Kg1A);
            h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [Q50] */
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
    public final void c() {
        Object arrayList;
        VT1 vt1O;
        switch (this.a) {
            case 0:
                if (!this.f) {
                    this.f = true;
                    try {
                        String str = Bb3.k(this.b, new C8840wu(1, 10)).a;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("current");
                            C1068Kg1 c1068Kg1E = jSONObjectOptJSONObject != null ? e(jSONObjectOptJSONObject) : null;
                            C1068Kg1 c1068Kg1A = c1068Kg1E != null ? C1068Kg1.a(c1068Kg1E, null, "failed", null, "App restart me mission adhoora reh gaya.", Long.valueOf(System.currentTimeMillis()), 175) : null;
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recent");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = new JSONArray();
                            }
                            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                            YB0 it = zb0O.iterator();
                            while (it.Q) {
                                arrayList2.add(e(jSONArrayOptJSONArray.getJSONObject(it.a())));
                            }
                            C2544Yl2 c2544Yl2 = this.e;
                            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0(arrayList2, AbstractC6820pM.j(c1068Kg1A)), 20);
                            c2544Yl2.getClass();
                            c2544Yl2.j(null, listL0);
                            if (c1068Kg1A != null) {
                                h();
                            }
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!this.f) {
                    this.f = true;
                    try {
                        String str2 = Bb3.k(this.b, new C8840wu(1, 11)).a;
                        if (str2 == null) {
                            break;
                        } else {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            C2544Yl2 c2544Yl3 = this.e;
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("recent");
                            if (jSONArrayOptJSONArray2 != null) {
                                ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                                arrayList = new ArrayList();
                                YB0 it2 = zb0O2.iterator();
                                while (it2.Q) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(it2.a());
                                    VT1 vt1O2 = jSONObjectOptJSONObject2 != null ? o(jSONObjectOptJSONObject2) : null;
                                    if (vt1O2 != null) {
                                        arrayList.add(vt1O2);
                                    }
                                }
                            } else {
                                arrayList = Q50.O;
                            }
                            c2544Yl3.getClass();
                            c2544Yl3.j(null, arrayList);
                            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("current");
                            if (jSONObjectOptJSONObject3 != null && (vt1O = o(jSONObjectOptJSONObject3)) != null) {
                                Object objL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) c2544Yl3.getValue(), Collections.singletonList(VT1.a(vt1O, "failed", null, null, null, null, 251))), 10);
                                c2544Yl3.getClass();
                                c2544Yl3.j(null, objL0);
                                break;
                            }
                        }
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
        }
    }

    public final synchronized void d(String str, String str2, String str3) {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    C1068Kg1 c1068Kg1 = (C1068Kg1) this.d.getValue();
                    if (c1068Kg1 == null) {
                        return;
                    }
                    if (AbstractC2894ag3.b(c1068Kg1.a, str)) {
                        C1068Kg1 c1068Kg1A = C1068Kg1.a(c1068Kg1, null, str2, null, str3, Long.valueOf(System.currentTimeMillis()), 175);
                        this.d.i(null);
                        C2544Yl2 c2544Yl2 = this.e;
                        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) this.e.getValue(), Collections.singletonList(c1068Kg1A)), 20);
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, listL0);
                        h();
                        return;
                    }
                    return;
                default:
                    VT1 vt1 = (VT1) this.d.getValue();
                    if (vt1 == null) {
                        return;
                    }
                    if (AbstractC2894ag3.b(vt1.a, str)) {
                        VT1 vt1A = VT1.a(vt1, str2, null, null, str3, Long.valueOf(System.currentTimeMillis()), 91);
                        this.d.i(null);
                        C2544Yl2 c2544Yl3 = this.e;
                        List listL1 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) this.e.getValue(), Collections.singletonList(vt1A)), 10);
                        c2544Yl3.getClass();
                        c2544Yl3.j(null, listL1);
                        h();
                        return;
                    }
                    return;
            }
        }
    }

    public final void h() throws JSONException {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = new JSONObject();
                C1068Kg1 c1068Kg1 = (C1068Kg1) this.d.getValue();
                if (c1068Kg1 != null) {
                    jSONObject.put("current", f(c1068Kg1));
                }
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                while (it.hasNext()) {
                    jSONArray.put(f((C1068Kg1) it.next()));
                }
                jSONObject.put("recent", jSONArray);
                String string = jSONObject.toString();
                this.h++;
                AbstractC5030if3.f(this.c, null, 0, new C4235fh1(this, this.h, string, null), 3);
                break;
            default:
                VT1 vt1 = (VT1) this.d.getValue();
                List list = (List) this.e.getValue();
                JSONObject jSONObject2 = new JSONObject();
                if (vt1 != null) {
                    jSONObject2.put("current", n(vt1));
                }
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(n((VT1) it2.next()));
                }
                jSONObject2.put("recent", jSONArray2);
                String string2 = jSONObject2.toString();
                this.h++;
                AbstractC5030if3.f(this.c, null, 0, new C4444gU1(this, this.h, string2, null), 3);
                break;
        }
    }

    public synchronized void j(String str, List list) {
        C1068Kg1 c1068Kg1 = (C1068Kg1) this.d.getValue();
        if (c1068Kg1 == null) {
            return;
        }
        if (AbstractC2894ag3.b(c1068Kg1.a, str)) {
            C2544Yl2 c2544Yl2 = this.d;
            C1068Kg1 c1068Kg1A = C1068Kg1.a(c1068Kg1, list, null, null, null, null, 503);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c1068Kg1A);
            h();
        }
    }

    public synchronized void k(String str, List list) {
        VT1 vt1 = (VT1) this.d.getValue();
        if (vt1 != null && AbstractC2894ag3.b(vt1.a, str)) {
            C2544Yl2 c2544Yl2 = this.d;
            VT1 vt1A = VT1.a(vt1, null, list, null, null, null, 247);
            c2544Yl2.getClass();
            c2544Yl2.j(null, vt1A);
            h();
        }
    }

    public synchronized String l() {
        String str;
        String str2;
        String str3;
        String str4;
        c();
        C1068Kg1 c1068Kg1 = (C1068Kg1) this.d.getValue();
        if (c1068Kg1 == null && (c1068Kg1 = (C1068Kg1) AbstractC6552oM.K((List) this.e.getValue())) == null) {
            return "Abhi tak koi mission chala hi nahi.";
        }
        String str5 = c1068Kg1.e;
        int iHashCode = str5.hashCode();
        if (iHashCode != 3089282) {
            if (iHashCode != 476588369) {
                str = (iHashCode == 1550783935 && str5.equals("running")) ? "Mission chal raha hai" : "Mission fail ho gaya tha";
            } else if (str5.equals("cancelled")) {
                str = "Mission cancel hua tha";
            }
        } else if (str5.equals("done")) {
            str = "Mission complete ho gaya";
        }
        if (!c1068Kg1.d.isEmpty()) {
            int size = c1068Kg1.d.size();
            List list = c1068Kg1.f;
            int i2 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C3165bh1) it.next()).d && (i2 = i2 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            str2 = " — plan ke " + size + " steps, ab tak " + i2 + " tool sahi chale (" + c1068Kg1.f.size() + " total).";
        } else {
            str2 = ".";
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.m0(3, c1068Kg1.f), "\n", null, null, C1371Ne1.V, 30);
        if (AbstractC2894ag3.b(c1068Kg1.e, "running") || !(!AbstractC8011tn2.o(c1068Kg1.g))) {
            str3 = "";
        } else {
            str3 = "\nReport: " + c1068Kg1.g;
        }
        String strP0 = AbstractC5868ln2.p0(60, c1068Kg1.b);
        if (!AbstractC8011tn2.o(strQ)) {
            str4 = "\nLast steps:\n" + strQ;
        } else {
            str4 = "";
        }
        return str + " ('" + strP0 + "')" + str2 + str4 + str3;
    }

    public synchronized String m() {
        try {
            c();
            VT1 vt1 = (VT1) this.d.getValue();
            if (vt1 == null) {
                VT1 vt2 = (VT1) AbstractC6552oM.K((List) this.e.getValue());
                if (vt2 == null) {
                    return "Abhi koi research nahi chal rahi.";
                }
                return "Pichhli research (" + vt2.c + "): \"" + vt2.b + "\"\n" + vt2.f;
            }
            int size = vt1.e.size();
            int size2 = vt1.d.size();
            if (size2 < size) {
                size2 = size;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Research chal rahi hai: \"" + vt1.b + "\" — " + size + "/" + size2 + " sawaal ho gaye.\n");
            for (C0223Cd0 c0223Cd0 : vt1.e) {
                sb.append("• " + c0223Cd0.a + ": " + AbstractC5868ln2.p0(180, c0223Cd0.b) + "\n");
            }
            if (size < size2) {
                sb.append("Baaki abhi chal rahe hain.");
            }
            return sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }
}
