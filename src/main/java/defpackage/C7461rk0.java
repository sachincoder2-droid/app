package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: rk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7461rk0 {
    public static final C3208br2 n = new C3208br2(C2618Ze0.a0);
    public static final List o = AbstractC6820pM.i("gemini-3.8-flash", "gemini-3.7-flash", "gemini-3.6-flash", "gemini-3.5-flash", "gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-latest");
    public static final List p = AbstractC6820pM.i("gemini-3.5-flash-lite", "gemini-3.6-flash", "gemini-3.5-flash", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-lite-latest", "gemini-flash-latest");
    public final String a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final List e;
    public final long f;
    public final long g;
    public volatile String h;
    public volatile EnumC4642hD i;
    public volatile Long j;
    public volatile Long k;
    public volatile String l;
    public final C4273fq1 m;

    public C7461rk0(String str, List list, int i, boolean z, boolean z2, int i2) {
        int i3 = i2 & 2;
        List list2 = o;
        list = i3 != 0 ? list2 : list;
        i = (i2 & 4) != 0 ? 2048 : i;
        boolean z3 = false;
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? true : z2;
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = z2;
        list2 = list.isEmpty() ? list2 : list;
        this.e = list2;
        List list3 = p;
        if (list2.equals(list3) || (list2.size() == list3.size() + 1 && AbstractC2894ag3.b(list2.subList(1, list2.size()), list3))) {
            z3 = true;
        }
        long j = z3 ? 15000L : (z || i > 8192) ? 150000L : 45000L;
        this.f = j;
        this.g = z3 ? 28000L : j >= 150000 ? 300000L : Math.max(100000L, ((long) 2) * j);
        C4005eq1 c4005eq1A = ((C4273fq1) n.getValue()).a();
        this.m = AbstractC0094Ax.c(c4005eq1A, j + 5000, TimeUnit.MILLISECONDS, c4005eq1A);
    }

    public static void d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("GEMINI pace/skip ".concat(AbstractC5868ln2.p0(300, AbstractC6552oM.Q(arrayList, " ", null, null, null, 62))));
        } catch (Throwable unused) {
        }
    }

    public final String a(String str, String str2, List list, boolean z) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put("text", str2));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject().put("inline_data", AbstractC0094Ax.A("mime_type", "image/jpeg", "data", (String) it.next())));
        }
        JSONObject jSONObject = new JSONObject();
        if (!AbstractC8011tn2.o(str)) {
            jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", str))));
        }
        jSONObject.put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", jSONArray)));
        JSONObject jSONObjectPut = new JSONObject().put("temperature", 0.3d).put("maxOutputTokens", this.b);
        if (z) {
            jSONObjectPut.put("thinkingConfig", new JSONObject().put("thinkingBudget", -1));
        }
        jSONObject.put("generationConfig", jSONObjectPut);
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:96:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e7  */
    public final String b(String str, int i, String str2) throws JSONException {
        String strC;
        Long l;
        long j;
        String str3;
        boolean z;
        Long l2;
        String str4;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        if (!(!AbstractC8011tn2.o(this.a))) {
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (!C8648wA0.a()) {
                this.h = "no key";
                this.i = EnumC4642hD.W;
                return null;
            }
        }
        C8801wk0 c8801wk0 = C8801wk0.a;
        String str5 = this.a;
        if (C8648wA0.a()) {
            strC = "relay";
        } else {
            C1390Nj0 c1390Nj0 = C1390Nj0.d;
            strC = AbstractC5808la3.c(str5);
        }
        C1702Qj0 c1702Qj0 = C6390nk0.a;
        ArrayList<String> arrayListG = C6390nk0.g(this.a, this.e);
        C1390Nj0 c1390Nj1 = C1390Nj0.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = null;
        for (String str6 : arrayListG) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j2 = this.g - (jCurrentTimeMillis2 - jCurrentTimeMillis);
            if (j2 < 5000) {
                arrayList.add(EnumC4642hD.U);
                this.h = "walk deadline (" + (this.g / ((long) 1000)) + "s) used up before " + str6;
                break;
            }
            if (this.d) {
                j = j2;
                AbstractC6612oa3 abstractC6612oa3A = c1390Nj1.a(i, jCurrentTimeMillis2, strC, str6);
                if (abstractC6612oa3A instanceof C1183Lj0) {
                    C1183Lj0 c1183Lj0 = (C1183Lj0) abstractC6612oa3A;
                    arrayList.add(c1183Lj0.b);
                    if (c1183Lj0.b.b()) {
                        lValueOf = Long.valueOf(Math.min(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE, c1183Lj0.a));
                    }
                    arrayList2.add(str6 + ":pace" + (c1183Lj0.a / ((long) 1000)) + "s");
                } else {
                    str3 = str6;
                    if (abstractC6612oa3A instanceof C1286Mj0) {
                        C1286Mj0 c1286Mj0 = (C1286Mj0) abstractC6612oa3A;
                        arrayList.add(c1286Mj0.a);
                        if (c1286Mj0.a.b()) {
                            lValueOf = Long.valueOf(Math.min(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE, AbstractC9316yf3.c(c1286Mj0.b - jCurrentTimeMillis2, 0L)));
                        }
                        arrayList2.add(str3 + ":" + c1286Mj0.a.name());
                    } else {
                        abstractC6612oa3A.equals(C1079Kj0.a);
                    }
                }
            } else {
                j = j2;
                str3 = str6;
            }
            C8801wk0 c8801wk1 = C8801wk0.a;
            C7729sk0 c7729sk0A = C8801wk0.a(str3, str, this.a, this.m, this.d, Math.min(this.f, j));
            AbstractC9291ya3 abstractC9291ya3 = c7729sk0A.a;
            if (abstractC9291ya3 instanceof C7997tk0) {
                C7997tk0 c7997tk0 = (C7997tk0) abstractC9291ya3;
                if (!AbstractC2894ag3.b(c7997tk0.a, "upstream")) {
                    this.h = AbstractC1329Mu.h("relay ", c7997tk0.a);
                    this.i = EnumC4642hD.a0;
                    d(arrayList2);
                    return null;
                }
                this.h = str3.concat(": relay upstream");
                arrayList.add(EnumC4642hD.Z);
            } else if (abstractC9291ya3 instanceof C8265uk0) {
                AbstractC4248fk0 c2534Yj0 = c7729sk0A.b;
                if (c2534Yj0 == null) {
                    c2534Yj0 = new C2534Yj0("no response");
                }
                this.h = c2534Yj0 instanceof C3445ck0 ? str3 + ": too slow (" + (((C3445ck0) c2534Yj0).g / ((long) 1000)) + "s timeout)" : str3.concat(": no response");
                arrayList.add(c2534Yj0.a);
            } else if (abstractC9291ya3 instanceof C8533vk0) {
                C8533vk0 c8533vk0 = (C8533vk0) abstractC9291ya3;
                String str7 = c8533vk0.b;
                int i2 = c8533vk0.a;
                if (200 <= i2 && i2 < 300) {
                    AbstractC4248fk0 abstractC4248fk0 = c7729sk0A.b;
                    if (abstractC4248fk0 instanceof C3178bk0) {
                        this.h = AbstractC1329Mu.h("blocked: ", ((C3178bk0) abstractC4248fk0).f);
                        this.i = EnumC4642hD.Y;
                        d(arrayList2);
                        return null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str7);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("promptFeedback");
                        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("blockReason") : null;
                        if (strOptString == null || AbstractC8011tn2.o(strOptString)) {
                            JSONArray jSONArray = jSONObject.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts");
                            StringBuilder sb = new StringBuilder();
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                sb.append(jSONArray.getJSONObject(i3).optString("text"));
                            }
                            String string = AbstractC5868ln2.s0(sb.toString()).toString();
                            if (AbstractC8011tn2.o(string)) {
                                this.h = str3 + ": empty content";
                            } else {
                                str4 = string;
                            }
                            if (str4 != null) {
                                this.l = str3;
                            } else {
                                this.i = EnumC4642hD.b0;
                            }
                            d(arrayList2);
                            return str4;
                        }
                        this.h = "blocked: " + strOptString;
                    } catch (Exception e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        this.h = "parse failed: ".concat(message);
                    }
                    str4 = null;
                    if (str4 != null) {
                        this.l = str3;
                    } else {
                        this.i = EnumC4642hD.b0;
                    }
                    d(arrayList2);
                    return str4;
                }
                if (i2 == 400 && str2 != null && AbstractC5868ln2.x(str7, "thinking", true)) {
                    return b(str2, i, null);
                }
                AbstractC4248fk0 abstractC4248fk0E = c7729sk0A.b;
                if (abstractC4248fk0E == null) {
                    List list = AbstractC4248fk0.b;
                    abstractC4248fk0E = AbstractC7148qa3.e(c8533vk0.a, str7);
                    if (abstractC4248fk0E == null) {
                        abstractC4248fk0E = new C2638Zj0(c8533vk0.a, "");
                    }
                }
                if (abstractC4248fk0E instanceof C2430Xj0) {
                    this.h = AbstractC1258Mc0.i(str3, c8533vk0.a, " unavailable (", ((C2430Xj0) abstractC4248fk0E).g ? ", not on this key's tier" : "", ")");
                    arrayList.add(EnumC4642hD.X);
                    C1702Qj0 c1702Qj1 = C6390nk0.a;
                    C6390nk0.f(this.a);
                } else {
                    if (abstractC4248fk0E instanceof C2222Vj0) {
                        this.h = AbstractC1258Mc0.i(str3, c8533vk0.a, " HTTP ", ": key refused ", AbstractC5868ln2.p0(100, str7));
                        this.i = EnumC4642hD.V;
                        d(arrayList2);
                        return null;
                    }
                    boolean z2 = abstractC4248fk0E instanceof C2326Wj0;
                    if (z2 ? true : abstractC4248fk0E instanceof C3713dk0 ? true : abstractC4248fk0E instanceof C3980ek0) {
                        if (z2) {
                            l2 = ((C2326Wj0) abstractC4248fk0E).f;
                        } else if (abstractC4248fk0E instanceof C3713dk0) {
                            l2 = ((C3713dk0) abstractC4248fk0E).f;
                        } else {
                            l2 = abstractC4248fk0E instanceof C3980ek0 ? ((C3980ek0) abstractC4248fk0E).f : null;
                        }
                        lValueOf = Long.valueOf(Math.min(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE, l2 != null ? l2.longValue() : 30000L));
                        this.h = AbstractC7055qD2.k(str3, " busy (429 rate limit, ", abstractC4248fk0E.a.name().toLowerCase(Locale.ROOT), ")");
                        arrayList.add(abstractC4248fk0E.a);
                        Objects.toString(abstractC4248fk0E.a);
                    } else if (abstractC4248fk0E instanceof C2118Uj0) {
                        this.h = str3.concat(" busy (429 rate limit, day quota)");
                        arrayList.add(EnumC4642hD.P);
                    } else {
                        if (!(abstractC4248fk0E instanceof C2910ak0 ? true : abstractC4248fk0E instanceof C3445ck0)) {
                            if (c8533vk0.a == 400) {
                                z = true;
                                if (AbstractC5868ln2.x(str7, "model", true)) {
                                    this.h = str3.concat(" unavailable (400)");
                                    arrayList.add(EnumC4642hD.b0);
                                }
                            }
                            this.h = AbstractC1258Mc0.i(str3, c8533vk0.a, " HTTP ", ": ", AbstractC5868ln2.p0(120, str7));
                            this.i = abstractC4248fk0E.a;
                            AbstractC5868ln2.p0(200, str7);
                            d(arrayList2);
                            return null;
                        }
                        this.h = AbstractC0707Gu0.l(c8533vk0.a, str3, " busy (", ")");
                        arrayList.add(abstractC4248fk0E.a);
                    }
                }
            }
            z = true;
        }
        String str8 = strC;
        ArrayList arrayList3 = arrayListG;
        List list2 = EnumC4642hD.O;
        EnumC4642hD enumC4642hDB = Mg3.b(arrayList);
        this.i = enumC4642hDB;
        if (enumC4642hDB.a()) {
            this.k = C1390Nj0.c(c1390Nj1, str8, arrayList3);
            if (enumC4642hDB.b()) {
                if (lValueOf != null) {
                    l = lValueOf;
                } else {
                    Long l3 = this.k;
                    if (l3 != null) {
                        lValueOf = Long.valueOf(AbstractC9316yf3.c(l3.longValue() - System.currentTimeMillis(), 0L));
                        l = lValueOf;
                    } else {
                        l = null;
                    }
                }
                this.j = l;
            }
        }
        if (this.h == null || arrayList.size() == arrayList2.size()) {
            this.h = enumC4642hDB == EnumC4642hD.P ? "gemini: rate limit, every model is out of today's quota" : enumC4642hDB.a() ? AbstractC6079mb1.e("gemini: rate limit, every model is pacing (", AbstractC5868ln2.p0(160, AbstractC6552oM.Q(arrayList2, ",", null, null, null, 62)), ")") : AbstractC6079mb1.e("gemini: no model available (", AbstractC5868ln2.p0(160, AbstractC6552oM.Q(arrayList2, ",", null, null, null, 62)), ")");
        }
        d(arrayList2);
        return null;
    }

    public final String c(String str, String str2) {
        Q50 q50 = Q50.O;
        boolean z = this.c;
        return b(a(str, str2, q50, z), AbstractC8755wa3.a(str, 0, str2), z ? a(str, str2, q50, false) : null);
    }
}
