package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.net.URLEncoder;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: nk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6390nk0 {
    public static volatile N7 b;
    public static volatile long c;
    public static volatile boolean d;
    public static volatile Context f;
    public static volatile C1702Qj0 a = new C1702Qj0();
    public static volatile String e = "";
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static final C3208br2 h = new C3208br2(C2618Ze0.Y);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static final void a(String str, String str2) {
        String strH;
        int i;
        Object nu1;
        C1598Pj0 c1598Pj0;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ?? r5 = 0;
        String str3 = null;
        int i2 = 0;
        while (true) {
            if (str3 == null || (strH = AbstractC1329Mu.h("&pageToken=", URLEncoder.encode(str3, "UTF-8"))) == null) {
                strH = "";
            }
            KT1 kt1F = AbstractC6494o8.f("https://generativelanguage.googleapis.com/v1beta/models?pageSize=1000".concat(strH));
            kt1F.c.g("x-goog-api-key", str);
            kt1F.b();
            GU1 gu1F = ((C4273fq1) h.getValue()).b(kt1F.a()).f();
            try {
                i = gu1F.R;
                C6026mO1 c6026mO1 = gu1F.U;
                ?? Y = c6026mO1 != null ? c6026mO1.y() : r5;
                ?? r8 = Y != 0 ? Y : "";
                AbstractC8254uh3.a(gu1F, r5);
                try {
                    if (200 > i || i >= 300) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = AbstractC1806Rj0.a;
                    try {
                        nu1 = new JSONObject((String) r8);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    boolean z = nu1 instanceof NU1;
                    ?? r0 = nu1;
                    if (z) {
                        r0 = r5;
                    }
                    JSONObject jSONObject = (JSONObject) r0;
                    if (jSONObject == null) {
                        c1598Pj0 = new C1598Pj0(r5, V50.O);
                    } else {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("models");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length = jSONArrayOptJSONArray2.length();
                            int i3 = 0;
                            while (i3 < length) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
                                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("supportedGenerationMethods")) != null) {
                                    int length2 = jSONArrayOptJSONArray.length();
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= length2) {
                                            jSONArray = jSONArrayOptJSONArray2;
                                            break;
                                        }
                                        int i5 = length2;
                                        jSONArray = jSONArrayOptJSONArray2;
                                        if (AbstractC2894ag3.b(jSONArrayOptJSONArray.optString(i4), "generateContent")) {
                                            String strC = AbstractC1806Rj0.c(jSONObjectOptJSONObject.optString("name"));
                                            if (strC == null) {
                                                break;
                                            }
                                            linkedHashSet2.add(strC);
                                            break;
                                        }
                                        i4++;
                                        length2 = i5;
                                        jSONArrayOptJSONArray2 = jSONArray;
                                    }
                                } else {
                                    jSONArray = jSONArrayOptJSONArray2;
                                    break;
                                    break;
                                }
                                i3++;
                                jSONArrayOptJSONArray2 = jSONArray;
                            }
                        }
                        String strOptString = jSONObject.optString("nextPageToken");
                        if (!(!AbstractC8011tn2.o(strOptString))) {
                            strOptString = null;
                        }
                        c1598Pj0 = new C1598Pj0(strOptString, linkedHashSet2);
                    }
                    linkedHashSet.addAll(c1598Pj0.a);
                    str3 = c1598Pj0.b;
                    i2++;
                    if (str3 != null && !AbstractC8011tn2.o(str3) && i2 < 5) {
                        r5 = 0;
                    } else if (linkedHashSet.isEmpty()) {
                        AbstractC3806e6.c("GEMINI list empty, kept the old one");
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        N7 n7 = new N7(str2, linkedHashSet, jCurrentTimeMillis2);
                        b = n7;
                        try {
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("GEMINI list fetched n=" + linkedHashSet.size() + " ms=" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " route=" + str2);
                        } catch (Throwable unused) {
                        }
                        Context context = f;
                        if (context == null) {
                            Context context2 = MayaApplication.O;
                            context = MayaApplication.O;
                            if (context == null) {
                                return;
                            }
                        }
                        Bb3.o(new File(context.getFilesDir(), "gemini_models.json"), new JSONObject().put("route", (String) n7.O).put("fetchedAt", n7.P).put("models", new JSONArray((Collection) AbstractC6552oM.q0((Set) n7.Q))).toString());
                    }
                } catch (Throwable unused2) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(gu1F, th2);
                    throw th3;
                }
            }
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("GEMINI list failed http=" + i);
    }

    public static final void b(Context context) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        String str = X53.b(new File(context.getFilesDir(), "gemini_models.json"), C3169bi0.Y).a;
        if (str == null || (jSONArrayOptJSONArray = (jSONObject = new JSONObject(str)).optJSONArray("models")) == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            LinkedHashMap linkedHashMap = AbstractC1806Rj0.a;
            String strC = AbstractC1806Rj0.c(jSONArrayOptJSONArray.optString(i));
            if (strC != null) {
                linkedHashSet.add(strC);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        N7 n7 = new N7(jSONObject.optString("route"), linkedHashSet, jSONObject.optLong("fetchedAt", 0L));
        if (b == null) {
            b = n7;
        }
    }

    public static void c(Context context, JSONObject jSONObject) {
        Object nu1;
        if (jSONObject == null) {
            return;
        }
        try {
            nu1 = AbstractC1806Rj0.d(jSONObject);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C1702Qj0 c1702Qj0 = (C1702Qj0) nu1;
        if (c1702Qj0 == null) {
            return;
        }
        boolean z = !c1702Qj0.equals(a);
        a = c1702Qj0;
        try {
            context.getApplicationContext().getSharedPreferences("maya_gemini_models", 0).edit().putString("remote", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = AbstractC3806e6.a;
                int size = c1702Qj0.a.size();
                int size2 = c1702Qj0.b.size();
                int size3 = c1702Qj0.c.size();
                String str = (String) AbstractC6552oM.K(c1702Qj0.a);
                if (str == null) {
                    str = "-";
                }
                AbstractC3806e6.c("GEMINI remote chain=" + size + " quick=" + size2 + " retired=" + size3 + " first=" + str);
            } catch (Throwable unused2) {
            }
        }
    }

    public static void d(Context context) {
        Object nu1;
        Context applicationContext = context.getApplicationContext();
        f = applicationContext;
        try {
            nu1 = applicationContext.getApplicationContext().getSharedPreferences("maya_gemini_models", 0).getString("remote", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str = (String) (nu1 instanceof NU1 ? null : nu1);
        if (str != null) {
            try {
                LinkedHashMap linkedHashMap = AbstractC1806Rj0.a;
                a = AbstractC1806Rj0.d(new JSONObject(str));
            } catch (Throwable unused) {
            }
        }
        if (C1494Oj0.d.compareAndSet(false, true)) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            C1390Nj0.d.c = C2618Ze0.W;
            try {
                C1494Oj0.b.execute(new RunnableC6485o60(applicationContext2));
            } catch (Throwable unused2) {
            }
        }
        AbstractC4207fb3.q("gemini-models-load", new E0(applicationContext, 25));
    }

    public static void e(String str, String str2, N7 n7, long j) {
        if (AbstractC8011tn2.o(str) || str2 == null) {
            return;
        }
        if ((n7 == null || j - n7.P > 72000000 || d) && j - c >= 600000) {
            S72.g.getClass();
            if (C3809e62.f(str) && g.compareAndSet(false, true)) {
                c = j;
                d = false;
                AbstractC4207fb3.q("gemini-models", new C1458Oa0(5, str, str2));
            }
        }
    }

    public static void f(String str) {
        d = true;
        if (true ^ AbstractC8011tn2.o(str)) {
            C1390Nj0 c1390Nj0 = C1390Nj0.d;
            String strC = AbstractC5808la3.c(str);
            N7 n7 = b;
            if (n7 == null || !AbstractC2894ag3.b((String) n7.O, strC)) {
                n7 = null;
            }
            e(str, strC, n7, System.currentTimeMillis());
        }
    }

    public static ArrayList g(String str, List list) {
        C5911ly1 c5911ly1;
        String strC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1702Qj0 c1702Qj0 = a;
        LinkedHashMap linkedHashMap = AbstractC1806Rj0.a;
        List listF = AbstractC1806Rj0.f(list, C7461rk0.o, c1702Qj0.a);
        if (listF != null) {
            c5911ly1 = new C5911ly1(listF, "server");
        } else {
            List listF2 = AbstractC1806Rj0.f(list, C7461rk0.p, c1702Qj0.b);
            c5911ly1 = listF2 != null ? new C5911ly1(listF2, "server") : new C5911ly1(list, "default");
        }
        List list2 = (List) c5911ly1.O;
        String str2 = (String) c5911ly1.P;
        if (AbstractC8011tn2.o(str)) {
            strC = null;
        } else {
            C1390Nj0 c1390Nj0 = C1390Nj0.d;
            strC = AbstractC5808la3.c(str);
        }
        N7 n7 = b;
        if (n7 == null || (strC != null && !AbstractC2894ag3.b((String) n7.O, strC))) {
            n7 = null;
        }
        e(str, strC, n7, jCurrentTimeMillis);
        Set set = n7 != null ? (Set) n7.Q : null;
        C1702Qj0 c1702Qj1 = a;
        LinkedHashMap linkedHashMap2 = AbstractC1806Rj0.a;
        Map map = c1702Qj1.c;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
        linkedHashMap3.putAll(map);
        LocalDate localDate = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C1390Nj0.e).toLocalDate();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String strC2 = AbstractC1806Rj0.c((String) it.next());
            if (strC2 != null && linkedHashSet.add(strC2)) {
                if (AbstractC1806Rj0.b(strC2, linkedHashMap3, localDate)) {
                    arrayList2.add(strC2);
                } else if (set == null || !(!set.isEmpty()) || set.contains(strC2)) {
                    arrayList.add(strC2);
                } else {
                    arrayList3.add(strC2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (!AbstractC1806Rj0.b((String) obj, linkedHashMap3, localDate)) {
                    arrayList4.add(obj);
                }
            }
            boolean z = !arrayList4.isEmpty();
            List listSingletonList = arrayList4;
            if (!z) {
                listSingletonList = Collections.singletonList("gemini-flash-latest");
            }
            arrayList.addAll(listSingletonList);
        }
        int size = arrayList.size();
        String strValueOf = n7 == null ? "no" : String.valueOf(((Set) n7.Q).size());
        String strQ = AbstractC6552oM.Q(arrayList2, ",", null, null, null, 62);
        if (strQ.length() == 0) {
            strQ = "-";
        }
        String strQ2 = AbstractC6552oM.Q(arrayList3, ",", null, null, null, 62);
        if (strQ2.length() == 0) {
            strQ2 = "-";
        }
        String str3 = (String) AbstractC6552oM.K(arrayList);
        String str4 = str3 != null ? str3 : "-";
        StringBuilder sbK = AbstractC0094Ax.k("GEMINI chain resolved n=", size, " from=", str2, " listed=");
        sbK.append(strValueOf);
        sbK.append(" retired=");
        sbK.append((Object) strQ);
        sbK.append(" unlisted=");
        sbK.append((Object) strQ2);
        sbK.append(" first=");
        sbK.append(str4);
        String string = sbK.toString();
        if (!AbstractC2894ag3.b(string, e)) {
            e = string;
            try {
                AbstractC3806e6.c(string);
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
