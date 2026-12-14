package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HW0 {
    public static final C0715Gw0 i = new C0715Gw0(3);
    public static volatile HW0 j;
    public final File a;
    public final C3639dU b;
    public volatile boolean c;
    public final C2544Yl2 d;
    public final ZN1 e;
    public final C2544Yl2 f;
    public final ZN1 g;
    public volatile boolean h;

    public HW0(Context context) {
        this.a = new File(context.getFilesDir(), "marketing_jobs.json");
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.b = c3639dUD;
        AbstractC5030if3.f(c3639dUD, null, 0, new EW0(this, null), 3);
        C2544Yl2 c2544Yl2A = U63.a(null);
        this.d = c2544Yl2A;
        this.e = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(Q50.O);
        this.f = c2544Yl2A2;
        this.g = new ZN1(c2544Yl2A2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static final void a(HW0 hw0) {
        ?? arrayList;
        JW0 jw0F;
        synchronized (hw0) {
            try {
                if (hw0.h) {
                    return;
                }
                hw0.h = true;
                try {
                    C3440cj c3440cjB = X53.b(hw0.a, new C8840wu(1, 8));
                    hw0.c = X53.e(c3440cjB);
                    String str = c3440cjB.a;
                    if (str == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recent");
                    if (jSONArrayOptJSONArray != null) {
                        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                        arrayList = new ArrayList();
                        YB0 it = zb0O.iterator();
                        while (it.Q) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                            JW0 jw0F2 = jSONObjectOptJSONObject != null ? f(jSONObjectOptJSONObject) : null;
                            if (jw0F2 != null) {
                                arrayList.add(jw0F2);
                            }
                        }
                    } else {
                        arrayList = Q50.O;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("current");
                    JW0 jw0A = (jSONObjectOptJSONObject2 == null || (jw0F = f(jSONObjectOptJSONObject2)) == null) ? null : JW0.a(jw0F, "failed", null, "App band ho gaya tha - ye kaam poora nahi hua.", null, 215);
                    C2544Yl2 c2544Yl2 = hw0.f;
                    ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList, AbstractC6552oM.c0(AbstractC6820pM.j(jw0A), (Collection) c2544Yl2.getValue()));
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayListC0) {
                        if (hashSet.add(((JW0) obj).a)) {
                            arrayList2.add(obj);
                        }
                    }
                    List listL0 = AbstractC6552oM.l0(arrayList2, 10);
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, listL0);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final JSONObject b(HW0 hw0, JW0 jw0) throws JSONException {
        hw0.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", jw0.a);
        jSONObject.put("kind", jw0.b);
        jSONObject.put("title", jw0.c);
        jSONObject.put("status", jw0.d);
        jSONObject.put("progress", new JSONArray((Collection) jw0.e));
        jSONObject.put("report", jw0.f);
        jSONObject.put("startedAt", jw0.g);
        Long l = jw0.h;
        if (l != null) {
            jSONObject.put("endedAt", l.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static JW0 f(JSONObject jSONObject) {
        ?? arrayList;
        try {
            String string = jSONObject.getString("id");
            String strOptString = jSONObject.optString("kind");
            String strOptString2 = jSONObject.optString("title");
            String strOptString3 = jSONObject.optString("status", "failed");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("progress");
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                Iterator it = zb0O.iterator();
                while (((YB0) it).Q) {
                    arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it).a()));
                }
            } else {
                arrayList = Q50.O;
            }
            return new JW0(string, strOptString, strOptString2, strOptString3, arrayList, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final synchronized void c(String str, String str2) {
        JW0 jw0 = (JW0) this.d.getValue();
        if (jw0 == null) {
            return;
        }
        if (AbstractC2894ag3.b(jw0.a, str)) {
            C2544Yl2 c2544Yl2 = this.d;
            JW0 jw0A = JW0.a(jw0, null, AbstractC6552oM.m0(12, AbstractC6552oM.d0(str2, jw0.e)), null, null, 239);
            c2544Yl2.getClass();
            c2544Yl2.j(null, jw0A);
            AbstractC5030if3.f(this.b, null, 0, new GW0(this, null), 3);
        }
    }

    public final synchronized void d(String str, String str2, String str3) {
        JW0 jw0 = (JW0) this.d.getValue();
        if (jw0 == null) {
            return;
        }
        if (AbstractC2894ag3.b(jw0.a, str)) {
            JW0 jw0A = JW0.a(jw0, str2, null, AbstractC5868ln2.p0(6000, str3), Long.valueOf(System.currentTimeMillis()), 87);
            this.d.i(null);
            C2544Yl2 c2544Yl2 = this.f;
            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0((Iterable) this.f.getValue(), Collections.singletonList(jw0A)), 10);
            c2544Yl2.getClass();
            c2544Yl2.j(null, listL0);
            AbstractC5030if3.f(this.b, null, 0, new GW0(this, null), 3);
        }
    }

    public final String e() {
        JW0 jw0 = (JW0) this.d.getValue();
        if (jw0 != null) {
            StringBuilder sb = new StringBuilder();
            AbstractC2951au1.i("Marketing ka kaam chal raha hai: \"", jw0.c, "\".\n", sb);
            for (String str : jw0.e) {
                sb.append("• ");
                sb.append(str);
                sb.append('\n');
            }
            return AbstractC6494o8.l(sb);
        }
        JW0 jw1 = (JW0) AbstractC6552oM.K((List) this.f.getValue());
        if (jw1 == null) {
            return this.h ? "Abhi koi marketing ka kaam nahi chal raha." : "Abhi koi marketing ka kaam nahi chal raha (purana record abhi padha ja raha hai).";
        }
        String str2 = jw1.d;
        String str3 = jw1.c;
        String str4 = jw1.f;
        StringBuilder sbN = AbstractC0094Ax.n("Pichhla kaam (", str2, "): \"", str3, "\"\n");
        sbN.append(str4);
        return sbN.toString();
    }
}
