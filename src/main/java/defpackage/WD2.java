package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class WD2 {
    public static final C7057qE0 i = new C7057qE0(15);
    public static volatile WD2 j;
    public final File a;
    public final C3639dU b;
    public final C2544Yl2 c;
    public final ZN1 d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public volatile boolean g;
    public volatile boolean h;

    public WD2(Context context) {
        this.a = new File(context.getFilesDir(), "trade_analysis.json");
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.b = c3639dUD;
        C2544Yl2 c2544Yl2A = U63.a(null);
        this.c = c2544Yl2A;
        this.d = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(Q50.O);
        this.e = c2544Yl2A2;
        this.f = new ZN1(c2544Yl2A2);
        AbstractC5030if3.f(c3639dUD, null, 0, new UD2(this, null), 3);
    }

    public static final JSONObject a(WD2 wd2, C4357g9 c4357g9) throws JSONException {
        wd2.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c4357g9.a);
        jSONObject.put("kind", c4357g9.b.O);
        jSONObject.put("symbol", c4357g9.c);
        jSONObject.put("title", c4357g9.d);
        jSONObject.put("status", c4357g9.e);
        jSONObject.put("angles", new JSONArray((Collection) c4357g9.f));
        JSONArray jSONArray = new JSONArray();
        for (C4893i9 c4893i9 : c4357g9.g) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("angle", c4893i9.a);
            jSONObject2.put("summary", c4893i9.b);
            jSONObject2.put("sources", new JSONArray((Collection) c4893i9.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("findings", jSONArray);
        jSONObject.put("report", c4357g9.h);
        jSONObject.put("startedAt", c4357g9.i);
        Long l = c4357g9.j;
        if (l != null) {
            jSONObject.put("endedAt", l.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    public static C4357g9 i(JSONObject jSONObject) {
        EnumC5159j9 enumC5159j9;
        ?? arrayList;
        try {
            String string = jSONObject.getString("id");
            String strOptString = jSONObject.optString("kind");
            EnumC5159j9[] enumC5159j9ArrValues = EnumC5159j9.values();
            int length = enumC5159j9ArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC5159j9 = null;
                    break;
                }
                enumC5159j9 = enumC5159j9ArrValues[i2];
                if (AbstractC2894ag3.b(enumC5159j9.O, strOptString)) {
                    break;
                }
                i2++;
            }
            EnumC5159j9 enumC5159j10 = enumC5159j9 == null ? EnumC5159j9.Q : enumC5159j9;
            String strOptString2 = jSONObject.optString("symbol");
            String strOptString3 = jSONObject.optString("title");
            String strOptString4 = jSONObject.optString("status", "failed");
            List listJ = j(jSONObject.optJSONArray("angles"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("findings");
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                    C4893i9 c4893i9 = jSONObjectOptJSONObject != null ? new C4893i9(jSONObjectOptJSONObject.optString("angle"), jSONObjectOptJSONObject.optString("summary"), j(jSONObjectOptJSONObject.optJSONArray("sources"))) : null;
                    if (c4893i9 != null) {
                        arrayList.add(c4893i9);
                    }
                }
            } else {
                arrayList = Q50.O;
            }
            return new C4357g9(string, enumC5159j10, strOptString2, strOptString3, strOptString4, listJ, arrayList, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List j(JSONArray jSONArray) {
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

    public final synchronized void b(String str, C4893i9 c4893i9) {
        C4357g9 c4357g9 = (C4357g9) this.c.getValue();
        if (c4357g9 != null && AbstractC2894ag3.b(c4357g9.a, str)) {
            C2544Yl2 c2544Yl2 = this.c;
            C4357g9 c4357g9A = C4357g9.a(c4357g9, null, null, AbstractC6552oM.d0(c4893i9, c4357g9.g), null, null, 959);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c4357g9A);
            f();
        }
    }

    public final synchronized C4357g9 c(EnumC5159j9 enumC5159j9, String str, String str2) {
        C4357g9 c4357g9;
        d();
        String string = UUID.randomUUID().toString();
        Q50 q50 = Q50.O;
        c4357g9 = new C4357g9(string, enumC5159j9, str, str2, "running", q50, q50, "", System.currentTimeMillis(), null);
        C2544Yl2 c2544Yl2 = this.c;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c4357g9);
        f();
        return c4357g9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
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
    public final synchronized void d() {
        Object arrayList;
        C4357g9 c4357g9I;
        try {
            if (this.g) {
                return;
            }
            this.g = true;
            try {
                C3440cj c3440cjB = X53.b(this.a, new C8840wu(1, 12));
                this.h = X53.e(c3440cjB);
                String str = c3440cjB.a;
                if (str == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                C2544Yl2 c2544Yl2 = this.e;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recent");
                if (jSONArrayOptJSONArray != null) {
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                    arrayList = new ArrayList();
                    YB0 it = zb0O.iterator();
                    while (it.Q) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                        C4357g9 c4357g9I2 = jSONObjectOptJSONObject != null ? i(jSONObjectOptJSONObject) : null;
                        if (c4357g9I2 != null) {
                            arrayList.add(c4357g9I2);
                        }
                    }
                } else {
                    arrayList = Q50.O;
                }
                c2544Yl2.getClass();
                c2544Yl2.j(null, arrayList);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("current");
                if (jSONObjectOptJSONObject2 != null && (c4357g9I = i(jSONObjectOptJSONObject2)) != null) {
                    C2544Yl2 c2544Yl3 = this.e;
                    List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) this.e.getValue(), Collections.singletonList(C4357g9.a(c4357g9I, "failed", null, null, null, null, 1007))), 12);
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, listL0);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str, String str2, String str3) {
        C4357g9 c4357g9 = (C4357g9) this.c.getValue();
        if (c4357g9 == null) {
            return;
        }
        if (AbstractC2894ag3.b(c4357g9.a, str)) {
            C4357g9 c4357g9A = C4357g9.a(c4357g9, str2, null, null, str3, Long.valueOf(System.currentTimeMillis()), 367);
            this.c.i(null);
            C2544Yl2 c2544Yl2 = this.e;
            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) this.e.getValue(), Collections.singletonList(c4357g9A)), 12);
            c2544Yl2.getClass();
            c2544Yl2.j(null, listL0);
            f();
        }
    }

    public final void f() {
        AbstractC5030if3.f(this.b, null, 0, new VD2(this, (C4357g9) this.c.getValue(), (List) this.e.getValue(), null), 3);
    }

    public final synchronized void g(String str, ArrayList arrayList) {
        C4357g9 c4357g9 = (C4357g9) this.c.getValue();
        if (c4357g9 != null && AbstractC2894ag3.b(c4357g9.a, str)) {
            C2544Yl2 c2544Yl2 = this.c;
            C4357g9 c4357g9A = C4357g9.a(c4357g9, null, arrayList, null, null, null, 991);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c4357g9A);
            f();
        }
    }

    public final String h() {
        d();
        C4357g9 c4357g9 = (C4357g9) this.c.getValue();
        if (c4357g9 == null) {
            C4357g9 c4357g10 = (C4357g9) AbstractC6552oM.K((List) this.e.getValue());
            if (c4357g10 == null) {
                return "Abhi koi market analysis nahi chal rahi.";
            }
            return "Pichhli analysis (" + c4357g10.e + "): \"" + c4357g10.d + "\"\n" + c4357g10.h;
        }
        List<C4893i9> list = c4357g9.g;
        int size = list.size();
        int size2 = c4357g9.f.size();
        if (size2 < size) {
            size2 = size;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("Analysis chal rahi hai: \"");
        NK.i(size, c4357g9.d, "\" — ", "/", sb2);
        sb2.append(size2);
        sb2.append(" angle ho gaye.\n");
        sb.append(sb2.toString());
        for (C4893i9 c4893i9 : list) {
            sb.append(AbstractC6079mb1.f("• ", c4893i9.a, ": ", AbstractC5868ln2.p0(180, c4893i9.b), "\n"));
        }
        if (size < size2) {
            sb.append("Baaki abhi chal rahe hain.");
        }
        return sb.toString();
    }
}
