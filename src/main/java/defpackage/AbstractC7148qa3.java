package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qa3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7148qa3 {
    public static final C1461Ob a() {
        return new C1461Ob(new Path());
    }

    public static final C6298nP1 b(GY gy, int i, DE2 de2, GA2 ga2, boolean z, int i2) {
        C6298nP1 c6298nP1C = ga2 != null ? ga2.c(de2.b.d(i)) : C6298nP1.e;
        int iV = gy.V(AbstractC1248Lz2.a);
        float f = c6298nP1C.a;
        return C6298nP1.b(c6298nP1C, z ? (i2 - f) - iV : f, z ? i2 - f : iV + f, 0.0f, 10);
    }

    public static final Path.Direction c(int i) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return Path.Direction.CCW;
        }
        if (iC == 1) {
            return Path.Direction.CW;
        }
        throw new C6288nN();
    }

    public static AbstractC4248fk0 d(EnumC1910Sj0 enumC1910Sj0, Long l, Long l2) {
        int iOrdinal = enumC1910Sj0.ordinal();
        if (iOrdinal == 0) {
            return new C2118Uj0(l2);
        }
        if (iOrdinal == 1) {
            return new C3713dk0(l, l2);
        }
        if (iOrdinal == 2) {
            return new C2326Wj0(l, l2);
        }
        if (iOrdinal == 3) {
            return new C3980ek0(l);
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01bd A[LOOP:2: B:110:0x01b7->B:112:0x01bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x0208  */
    /* JADX WARN: Code duplicated, block: B:125:0x0212  */
    /* JADX WARN: Code duplicated, block: B:131:0x0225  */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0242  */
    /* JADX WARN: Code duplicated, block: B:143:0x0255  */
    /* JADX WARN: Code duplicated, block: B:145:0x025d  */
    /* JADX WARN: Code duplicated, block: B:146:0x026f  */
    /* JADX WARN: Code duplicated, block: B:184:0x031e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0328  */
    /* JADX WARN: Code duplicated, block: B:190:0x033b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[LOOP:8: B:185:0x0322->B:238:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public static AbstractC4248fk0 e(int i, String str) {
        AbstractC4248fk0 c2430Xj0;
        List list;
        Iterator it;
        Object nu1;
        ?? OptJSONArray;
        int i2;
        ArrayList arrayList;
        Iterator it2;
        Object next;
        C5911ly1 c5911ly1;
        Long lK;
        C6869pY0 c6869pY0B;
        Iterator it3;
        Object next2;
        Iterator it4;
        Object next3;
        Object nu2;
        String strOptString;
        int i3 = 1;
        boolean z = false;
        if (200 <= i && i < 300) {
            if (!AbstractC5868ln2.x(str, "blockReason", false) && !AbstractC5868ln2.x(str, "finishReason", false)) {
                return null;
            }
            try {
                nu2 = new JSONObject(str);
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            boolean z2 = nu2 instanceof NU1;
            Object obj = nu2;
            if (z2) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("promptFeedback");
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("blockReason")) != null) {
                if (!(!AbstractC8011tn2.o(strOptString))) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    return new C3178bk0(strOptString);
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
            if (jSONObjectOptJSONObject2 == null) {
                return null;
            }
            String upperCase = jSONObjectOptJSONObject2.optString("finishReason").toUpperCase(Locale.ROOT);
            if (!AbstractC4248fk0.d.contains(upperCase)) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("content");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONArray("parts") : null;
            if (jSONArrayOptJSONArray2 != null) {
                int length = jSONArrayOptJSONArray2.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i4);
                    String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("text") : null;
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    if (!AbstractC8011tn2.o(strOptString2)) {
                        return null;
                    }
                }
            }
            return new C3178bk0(upperCase);
        }
        if (i == 429) {
            RN1 rn1A = SN1.a(null, str);
            boolean zX = AbstractC5868ln2.x(str, "QuotaFailure", false);
            ?? arrayList2 = Q50.O;
            if (zX) {
                try {
                    JSONObject jSONObjectOptJSONObject5 = new JSONObject(str).optJSONObject("error");
                    nu1 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONArray("details") : null;
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                boolean z3 = nu1 instanceof NU1;
                Object obj2 = nu1;
                if (z3) {
                    obj2 = null;
                }
                JSONArray jSONArray = (JSONArray) obj2;
                if (jSONArray != null) {
                    arrayList2 = new ArrayList();
                    int length2 = jSONArray.length();
                    int i5 = 0;
                    while (i5 < length2) {
                        JSONObject jSONObjectOptJSONObject6 = jSONArray.optJSONObject(i5);
                        if (jSONObjectOptJSONObject6 != null && AbstractC8011tn2.l(jSONObjectOptJSONObject6.optString("@type"), "QuotaFailure", z) && (OptJSONArray = jSONObjectOptJSONObject6.optJSONArray("violations")) != 0) {
                            int length3 = OptJSONArray.length();
                            ?? r15 = z;
                            while (r15 < length3) {
                                JSONObject jSONObjectOptJSONObject7 = OptJSONArray.optJSONObject(r15);
                                if (jSONObjectOptJSONObject7 == null) {
                                    i2 = i3;
                                } else {
                                    arrayList2.add(new C2014Tj0(jSONObjectOptJSONObject7.optString("quotaId"), jSONObjectOptJSONObject7.optString("quotaMetric"), jSONObjectOptJSONObject7.optString("description"), AbstractC7743sn2.k(AbstractC5868ln2.s0(jSONObjectOptJSONObject7.optString("quotaValue")).toString())));
                                    i2 = 1;
                                }
                                i3 = i2;
                                r15 += i2;
                            }
                        }
                        int i6 = i3;
                        i5 += i6;
                        i3 = i6;
                        z = false;
                    }
                }
            }
            int i7 = (arrayList2.isEmpty() ? 1 : 0) ^ i3;
            Long l = rn1A.a;
            if (i7 != 0) {
                if (arrayList2.isEmpty()) {
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    for (C2014Tj0 c2014Tj0 : arrayList2) {
                        List list2 = AbstractC4248fk0.b;
                        StringBuilder sbI = AbstractC6079mb1.i(c2014Tj0.a, " ");
                        sbI.append(c2014Tj0.b);
                        sbI.append(" ");
                        sbI.append(c2014Tj0.c);
                        arrayList.add(new C5911ly1(f(sbI.toString()), c2014Tj0));
                    }
                    it2 = arrayList.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((C5911ly1) next).O != EnumC1910Sj0.O);
                    c5911ly1 = (C5911ly1) next;
                    if (c5911ly1 == null) {
                        it3 = arrayList.iterator();
                        do {
                            if (it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (((C5911ly1) next2).O != EnumC1910Sj0.P);
                        c5911ly1 = (C5911ly1) next2;
                        if (c5911ly1 == null) {
                            it4 = arrayList.iterator();
                            do {
                                if (it4.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it4.next();
                            } while (((C5911ly1) next3).O != EnumC1910Sj0.Q);
                            c5911ly1 = (C5911ly1) next3;
                            if (c5911ly1 == null) {
                                c5911ly1 = (C5911ly1) AbstractC6552oM.I(arrayList);
                            }
                        }
                    }
                    EnumC1910Sj0 enumC1910Sj0 = (EnumC1910Sj0) c5911ly1.O;
                    lK = ((C2014Tj0) c5911ly1.P).d;
                    if (lK == null) {
                        c6869pY0B = LQ1.b(SN1.d, str);
                        if (c6869pY0B != null) {
                            lK = AbstractC7743sn2.k((String) ((C6333nY0) c6869pY0B.a()).get(1));
                        } else {
                            lK = null;
                        }
                    }
                    c2430Xj0 = d(enumC1910Sj0, l, lK);
                } else {
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        Long l2 = ((C2014Tj0) it5.next()).d;
                        if (l2 != null && l2.longValue() == 0) {
                            c2430Xj0 = new C2430Xj0(429, true);
                        }
                    }
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    while (r3.hasNext()) {
                        List list3 = AbstractC4248fk0.b;
                        StringBuilder sbI2 = AbstractC6079mb1.i(c2014Tj0.a, " ");
                        sbI2.append(c2014Tj0.b);
                        sbI2.append(" ");
                        sbI2.append(c2014Tj0.c);
                        arrayList.add(new C5911ly1(f(sbI2.toString()), c2014Tj0));
                    }
                    it2 = arrayList.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (((C5911ly1) next).O != EnumC1910Sj0.O);
                    c5911ly1 = (C5911ly1) next;
                    if (c5911ly1 == null) {
                        it3 = arrayList.iterator();
                        do {
                            if (it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (((C5911ly1) next2).O != EnumC1910Sj0.P);
                        c5911ly1 = (C5911ly1) next2;
                        if (c5911ly1 == null) {
                            it4 = arrayList.iterator();
                            do {
                                if (it4.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it4.next();
                            } while (((C5911ly1) next3).O != EnumC1910Sj0.Q);
                            c5911ly1 = (C5911ly1) next3;
                            if (c5911ly1 == null) {
                                c5911ly1 = (C5911ly1) AbstractC6552oM.I(arrayList);
                            }
                        }
                    }
                    EnumC1910Sj0 enumC1910Sj1 = (EnumC1910Sj0) c5911ly1.O;
                    lK = ((C2014Tj0) c5911ly1.P).d;
                    if (lK == null) {
                        c6869pY0B = LQ1.b(SN1.d, str);
                        if (c6869pY0B != null) {
                            lK = AbstractC7743sn2.k((String) ((C6333nY0) c6869pY0B.a()).get(1));
                        } else {
                            lK = null;
                        }
                    }
                    c2430Xj0 = d(enumC1910Sj1, l, lK);
                }
            } else if (rn1A.c) {
                c2430Xj0 = new C2430Xj0(429, true);
            } else {
                EnumC1910Sj0 enumC1910Sj0F = f(g(str));
                C6869pY0 c6869pY0B2 = LQ1.b(SN1.d, str);
                c2430Xj0 = d(enumC1910Sj0F, l, c6869pY0B2 != null ? AbstractC7743sn2.k((String) ((C6333nY0) c6869pY0B2.a()).get(1)) : null);
            }
        } else {
            if (i == 401 || i == 403) {
                return new C2222Vj0(i);
            }
            if (i == 400) {
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                String strG = g(str);
                String lowerCase2 = strG.toLowerCase(locale);
                List list4 = AbstractC4248fk0.b;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    Iterator it6 = list4.iterator();
                    while (it6.hasNext()) {
                        if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                            c2430Xj0 = new C2222Vj0(400);
                        }
                    }
                    if (AbstractC5868ln2.x(lowerCase, "thinking", false) && AbstractC5868ln2.x(lowerCase2, "model", false)) {
                        list = AbstractC4248fk0.c;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC5868ln2.x(lowerCase2, (String) it.next(), false)) {
                                    c2430Xj0 = new C2430Xj0(400, false);
                                }
                            }
                            c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                        } else {
                            c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                        }
                    } else {
                        c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                    }
                } else if (AbstractC5868ln2.x(lowerCase, "thinking", false)) {
                    c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                } else {
                    list = AbstractC4248fk0.c;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase2, (String) it.next(), false)) {
                                c2430Xj0 = new C2430Xj0(400, false);
                            }
                        }
                        c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase2, (String) it.next(), false)) {
                                c2430Xj0 = new C2430Xj0(400, false);
                            }
                        }
                        c2430Xj0 = new C2638Zj0(400, AbstractC5868ln2.p0(160, strG));
                    }
                }
            } else {
                if (i != 404) {
                    if (i == 408 || i == 504) {
                        return new C3445ck0(0L, false);
                    }
                    if (i == 499) {
                        return new C2534Yj0("cancelled (499)");
                    }
                    return i >= 500 ? new C2910ak0(i) : new C2638Zj0(i, AbstractC5868ln2.p0(160, g(str)));
                }
                c2430Xj0 = new C2430Xj0(404, false);
            }
        }
        return c2430Xj0;
    }

    public static EnumC1910Sj0 f(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC5868ln2.x(lowerCase, "perday", false) || AbstractC5868ln2.x(lowerCase, "per_day", false) || AbstractC5868ln2.x(lowerCase, "per day", false) || AbstractC5868ln2.x(lowerCase, "daily", false)) {
            return EnumC1910Sj0.O;
        }
        if (AbstractC5868ln2.x(lowerCase, "token", false)) {
            return EnumC1910Sj0.P;
        }
        return (AbstractC5868ln2.x(lowerCase, "perminute", false) || AbstractC5868ln2.x(lowerCase, "per_minute", false) || AbstractC5868ln2.x(lowerCase, "per minute", false)) ? EnumC1910Sj0.Q : EnumC1910Sj0.R;
    }

    public static String g(String str) {
        Object nu1;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            boolean zO = AbstractC8011tn2.o(strOptString);
            nu1 = strOptString;
            if (zO) {
                nu1 = str;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = str;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        return ((String) obj).replace('\n', ' ');
    }
}
