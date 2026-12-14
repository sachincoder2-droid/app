package defpackage;

import android.content.Context;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class IT1 implements InterfaceC3035bC2 {
    public final C9261yT1 a;
    public final ET2 b;
    public final List c = AbstractC6820pM.i("send_report", "list_report_formats", "save_report_format", "delete_report_format");

    public IT1(Context context) {
        this.a = C9261yT1.f.o(context);
        this.b = new ET2(context);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        switch (str.hashCode()) {
            case -1734431282:
                if (str.equals("delete_report_format")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new CT1(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -643313120:
                if (str.equals("save_report_format")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new BT1(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -154175029:
                if (str.equals("send_report")) {
                    return d(AbstractC0094Ax.j("name", jSONObject), jSONObject.optString("values"), jSONObject.optBoolean("confirmed", false), interfaceC4174fU);
                }
                break;
            case 633814290:
                if (str.equals("list_report_formats")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new AT1(this, null), interfaceC4174fU);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("send_report"), C7854tC2.a("list_report_formats"), C7854tC2.a("save_report_format"), C7854tC2.a("delete_report_format"));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0367  */
    /* JADX WARN: Code duplicated, block: B:102:0x038a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x038b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0398  */
    /* JADX WARN: Code duplicated, block: B:107:0x039e  */
    /* JADX WARN: Code duplicated, block: B:109:0x03ac A[PHI: r4 r5 r7 r8 r9 r11 r12 r14 r15
  0x03ac: PHI (r4v19 boolean) = (r4v6 boolean), (r4v23 boolean) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r5v25 long) = (r5v13 long), (r5v27 long) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r7v33 java.lang.String) = (r7v20 java.lang.String), (r7v34 java.lang.String) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r8v39 java.lang.String) = (r8v15 java.lang.String), (r8v40 java.lang.String) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r9v11 java.util.Map) = (r9v3 java.util.Map), (r9v12 java.util.Map) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r11v7 java.lang.String) = (r11v3 java.lang.String), (r11v8 java.lang.String) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r12v3 java.util.Map) = (r12v0 java.util.Map), (r12v4 java.util.Map) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r14v7 zT1) = (r14v2 zT1), (r14v8 zT1) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]
  0x03ac: PHI (r15v5 IT1) = (r15v1 IT1), (r15v6 IT1) binds: [B:99:0x0365, B:106:0x0398] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:132:0x0458 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x0459  */
    /* JADX WARN: Code duplicated, block: B:136:0x0466  */
    /* JADX WARN: Code duplicated, block: B:139:0x0471  */
    /* JADX WARN: Code duplicated, block: B:145:0x049c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x049d  */
    /* JADX WARN: Code duplicated, block: B:151:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:153:0x04bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x04be  */
    /* JADX WARN: Code duplicated, block: B:157:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:159:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0474 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x019f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x01df A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:26:0x0104  */
    /* JADX WARN: Code duplicated, block: B:28:0x010a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0125  */
    /* JADX WARN: Code duplicated, block: B:34:0x0133  */
    /* JADX WARN: Code duplicated, block: B:36:0x0139  */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:39:0x0149  */
    /* JADX WARN: Code duplicated, block: B:41:0x014f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0185  */
    /* JADX WARN: Code duplicated, block: B:46:0x018d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0192  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0228 A[LOOP:0: B:70:0x0222->B:72:0x0228, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x028e  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ab A[Catch: all -> 0x02b1, TRY_LEAVE, TryCatch #0 {, blocks: (B:77:0x0291, B:79:0x02ab), top: B:159:0x0291 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x030c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0314  */
    /* JADX WARN: Code duplicated, block: B:95:0x0317  */
    /* JADX WARN: Code duplicated, block: B:98:0x035f  */
    public final Object d(String str, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        DT1 dt1;
        String str3;
        String str4;
        IT1 it1;
        boolean z2;
        List list;
        List list2;
        IT1 it2;
        C9529zT1 c9529zT1;
        Object objH;
        List list3;
        String str5;
        Map linkedHashMap;
        Iterator it;
        String string;
        int length;
        int i;
        String strD;
        char cCharAt;
        Map map;
        ArrayList arrayList;
        String strK;
        long jCurrentTimeMillis;
        Map mapG;
        Map map2;
        C7385rT1 c7385rT1B;
        String str6;
        String str7;
        boolean z3;
        long j;
        String strE;
        C8725wT1 c8725wT1;
        int i2;
        boolean z4;
        String str8;
        C9529zT1 c9529zT2;
        Map map3;
        IT1 it3;
        int i3;
        String str9;
        C9529zT1 c9529zT3;
        F42 f42;
        Map map4;
        IT1 it4;
        String str10;
        Object objQ;
        String str11;
        Map map5;
        IT1 it5;
        int i4;
        TS2 ts2;
        ExecutorC8203uX executorC8203uX;
        ET1 et1;
        String str12;
        C9529zT1 c9529zT4;
        if (interfaceC4174fU instanceof DT1) {
            dt1 = (DT1) interfaceC4174fU;
            int i5 = dt1.d0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dt1.d0 = i5 - Integer.MIN_VALUE;
            } else {
                dt1 = new DT1(this, interfaceC4174fU);
            }
        } else {
            dt1 = new DT1(this, interfaceC4174fU);
        }
        Object objH2 = dt1.b0;
        XU xu = XU.O;
        switch (dt1.d0) {
            case 0:
                Gg3.i(objH2);
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                HT1 ht1 = new HT1(this, null);
                dt1.R = this;
                str3 = str;
                dt1.S = str3;
                str4 = str2;
                dt1.T = str4;
                dt1.Y = z;
                dt1.d0 = 1;
                objH2 = AbstractC5030if3.h(executorC8203uX2, ht1, dt1);
                if (objH2 == xu) {
                    return xu;
                }
                it1 = this;
                z2 = z;
                list = (List) objH2;
                if (list.isEmpty()) {
                    return AbstractC0094Ax.r("success", "message", "Abhi koi report format save nahi hai. User se format poochh ke `save_report_format` se save kar lo, ya wo khud Settings → WhatsApp groups & reports me add kar sakte hain.", false);
                }
                if (str3.length() > 0) {
                    ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                    GT1 gt1 = new GT1(it1, str3, null);
                    dt1.R = it1;
                    dt1.S = str3;
                    dt1.T = str4;
                    dt1.U = list;
                    dt1.Y = z2;
                    dt1.d0 = 2;
                    objH = AbstractC5030if3.h(executorC8203uX3, gt1, dt1);
                    if (objH == xu) {
                        return xu;
                    }
                    String str13 = str3;
                    list3 = list;
                    objH2 = objH;
                    str5 = str13;
                    c9529zT1 = (C9529zT1) objH2;
                    list2 = list3;
                    str3 = str5;
                    it2 = it1;
                } else if (list.size() == 1) {
                    list2 = list;
                    c9529zT1 = (C9529zT1) AbstractC6552oM.I(list);
                    it2 = it1;
                } else {
                    list2 = list;
                    it2 = it1;
                    c9529zT1 = null;
                }
                if (c9529zT1 == null) {
                    if (str3.length() == 0) {
                        str3 = "—";
                    }
                    return AbstractC0094Ax.r("success", "message", "'" + ((Object) str3) + "' se koi report format match nahi hua. Ye saved hain: " + AbstractC6552oM.Q(list2, ", ", null, null, FI1.n0, 30) + ". User se poochho kaunsi bhejni hai.", false);
                }
                LQ1 lq1 = AbstractC7653sT1.a;
                if (AbstractC8011tn2.o(str4)) {
                    linkedHashMap = R50.O;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    it = AbstractC5868ln2.S(str4).iterator();
                    while (it.hasNext()) {
                        string = AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0((String) it.next()).toString())).toString();
                        if (string.length() != 0) {
                            length = string.length();
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i = -1;
                                } else {
                                    cCharAt = string.charAt(i);
                                    if (cCharAt == '=' && cCharAt != ':') {
                                        i++;
                                    }
                                }
                            }
                            if (i > 0) {
                                strD = AbstractC7653sT1.d(string.substring(0, i));
                                String string2 = AbstractC5868ln2.s0(string.substring(i + 1)).toString();
                                if (strD.length() <= 0 && string2.length() > 0) {
                                    linkedHashMap.put(strD, string2);
                                }
                            }
                        }
                    }
                }
                map = linkedHashMap;
                C8993xT1 c8993xT1 = C8993xT1.a;
                String str14 = c9529zT1.a;
                String str15 = c9529zT1.c;
                Set<Map.Entry> setEntrySet = map.entrySet();
                arrayList = new ArrayList(AbstractC7088qM.r(setEntrySet, 10));
                for (Map.Entry entry : setEntrySet) {
                    arrayList.add(new C5911ly1(AbstractC7653sT1.d((String) entry.getKey()), AbstractC5868ln2.s0((String) entry.getValue()).toString()));
                }
                String strQ = AbstractC6552oM.Q(AbstractC6552oM.k0(arrayList, new C9086xo1(21)), "\u0001", null, null, FI1.k0, 30);
                String string3 = AbstractC5868ln2.s0(str14).toString();
                Locale locale = Locale.ROOT;
                strK = AbstractC1258Mc0.k(string3.toLowerCase(locale), "\u0002", AbstractC5868ln2.s0(str15).toString().toLowerCase(locale), "\u0002", strQ);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (z2) {
                    synchronized (C8993xT1.a) {
                        LinkedHashMap linkedHashMap2 = C8993xT1.b;
                        AbstractC8159uM.v(linkedHashMap2.entrySet(), new C1873Sa(16, jCurrentTimeMillis), true);
                        c8725wT1 = (C8725wT1) linkedHashMap2.get(strK);
                        if (c8725wT1 != null) {
                            mapG = c8725wT1.a;
                        } else {
                            mapG = null;
                        }
                        break;
                    }
                } else {
                    mapG = null;
                }
                if (mapG == null) {
                    DateTimeFormatter dateTimeFormatter = AbstractC6850pT1.a;
                    LocalDateTime localDateTimeNow = LocalDateTime.now();
                    mapG = PU0.g(new C5911ly1(EnumC7118qT1.O, localDateTimeNow.format(AbstractC6850pT1.a)), new C5911ly1(EnumC7118qT1.P, localDateTimeNow.format(AbstractC6850pT1.b)), new C5911ly1(EnumC7118qT1.Q, localDateTimeNow.format(AbstractC6850pT1.c)), new C5911ly1(EnumC7118qT1.R, localDateTimeNow.format(AbstractC6850pT1.d)));
                }
                map2 = mapG;
                LQ1 lq2 = AbstractC7653sT1.a;
                c7385rT1B = AbstractC7653sT1.b(map, map2, c9529zT1.e);
                if (!c7385rT1B.b.isEmpty()) {
                    if (c9529zT1.f.isEmpty()) {
                        strE = "";
                    } else {
                        strE = AbstractC6079mb1.e("\nLast time ye bheja tha: ", AbstractC6552oM.Q(c9529zT1.f.entrySet(), ", ", null, null, FI1.m0, 30), " (user 'kal jaisa hi' bole to yahi value dobara bhej dena — apne se maan ke mat bharna).");
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(AbstractC6552oM.Q(c7385rT1B.b, ", ", null, null, null, 62), ".\nUser se ek-ek karke natural tarike se poochho (list mat padho), phir `send_report` dobara call karo values me `key=value` har line pe. Date/time apne aap bhar jaata hai.", strE, AbstractC0094Ax.n("NEED_VALUES — '", c9529zT1.b, "' (", c9529zT1.c, ") ke liye ye value chahiye: ")), true);
                }
                str6 = c7385rT1B.a;
                str7 = c9529zT1.c;
                if (c9529zT1.d) {
                    z4 = z2;
                    i2 = 1;
                } else {
                    ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                    FT1 ft1 = new FT1(it2, str7, null);
                    dt1.R = it2;
                    dt1.S = c9529zT1;
                    dt1.T = map;
                    dt1.U = strK;
                    dt1.V = map2;
                    dt1.W = str6;
                    dt1.X = str7;
                    dt1.Y = z2;
                    dt1.Z = jCurrentTimeMillis;
                    dt1.d0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX4, ft1, dt1);
                    if (objH2 == xu) {
                        return xu;
                    }
                    z3 = z2;
                    j = jCurrentTimeMillis;
                    if (((Boolean) objH2).booleanValue()) {
                        long j2 = j;
                        z2 = z3;
                        jCurrentTimeMillis = j2;
                        z4 = z2;
                        i2 = 1;
                    } else {
                        z4 = z3;
                        jCurrentTimeMillis = j;
                        i2 = 0;
                    }
                }
                C9529zT1 c9529zT5 = c9529zT1;
                str8 = strK;
                c9529zT2 = c9529zT5;
                IT1 it6 = it2;
                map3 = map;
                it3 = it6;
                if (i2 == 0 && z4) {
                    K42 k42 = K42.a;
                    dt1.R = it3;
                    dt1.S = c9529zT2;
                    dt1.T = map3;
                    dt1.U = str8;
                    dt1.V = map2;
                    dt1.W = str6;
                    dt1.X = str7;
                    dt1.Z = jCurrentTimeMillis;
                    dt1.a0 = i2;
                    dt1.d0 = 4;
                    objH2 = K42.a.c(str7, str6, "send_report", 1500L, (24 & 16) != 0, dt1);
                    if (objH2 == xu) {
                        return xu;
                    }
                    F42 f43 = (F42) objH2;
                    i3 = i2;
                    str9 = str6;
                    f42 = f43;
                    c9529zT3 = c9529zT2;
                } else {
                    i3 = i2;
                    str9 = str6;
                    c9529zT3 = c9529zT2;
                    f42 = null;
                }
                map4 = map2;
                it4 = it3;
                str10 = str7;
                if (i3 == 0 && f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str10, str9), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str10, str9, true, 4);
                        C8993xT1.a.a(jCurrentTimeMillis, str8, map4);
                    }
                    K42 k43 = K42.a;
                    String strL = K42.l(f42);
                    StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — abhi bheja NAHI hai. '", str10, "' pe ye message jayega:\n\n", str9, "\n\nYe user ko sunao aur poochho bhej dun? Saaf 'haan' ke baad `send_report` dobara call karo — same values ke saath aur confirmed=true.");
                    sbN.append(strL);
                    return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
                }
                it4.b.b = false;
                ET2 et2 = it4.b;
                boolean z5 = c9529zT3.d;
                dt1.R = it4;
                dt1.S = c9529zT3;
                dt1.T = map3;
                dt1.U = str8;
                dt1.V = map4;
                dt1.W = str9;
                dt1.X = str10;
                dt1.a0 = i3;
                dt1.d0 = 5;
                objQ = et2.Q(str10, str9, z5, false, dt1);
                if (objQ == xu) {
                    return xu;
                }
                str11 = str9;
                map5 = map3;
                it5 = it4;
                i4 = i3;
                objH2 = objQ;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k44 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                }
                executorC8203uX = AbstractC5651l00.b;
                et1 = new ET1(it5, c9529zT3, map5, str11, null);
                dt1.R = c9529zT3;
                dt1.S = str10;
                dt1.T = null;
                dt1.U = null;
                dt1.V = null;
                dt1.W = null;
                dt1.X = null;
                dt1.d0 = 6;
                if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                    return xu;
                }
                str12 = str10;
                c9529zT4 = c9529zT3;
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
            case 1:
                z2 = dt1.Y;
                String str16 = (String) dt1.T;
                String str17 = (String) dt1.S;
                IT1 it7 = (IT1) dt1.R;
                Gg3.i(objH2);
                it1 = it7;
                str4 = str16;
                str3 = str17;
                list = (List) objH2;
                if (list.isEmpty()) {
                    return AbstractC0094Ax.r("success", "message", "Abhi koi report format save nahi hai. User se format poochh ke `save_report_format` se save kar lo, ya wo khud Settings → WhatsApp groups & reports me add kar sakte hain.", false);
                }
                if (str3.length() > 0) {
                    ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                    GT1 gt2 = new GT1(it1, str3, null);
                    dt1.R = it1;
                    dt1.S = str3;
                    dt1.T = str4;
                    dt1.U = list;
                    dt1.Y = z2;
                    dt1.d0 = 2;
                    objH = AbstractC5030if3.h(executorC8203uX5, gt2, dt1);
                    if (objH == xu) {
                        return xu;
                    }
                    String str18 = str3;
                    list3 = list;
                    objH2 = objH;
                    str5 = str18;
                    c9529zT1 = (C9529zT1) objH2;
                    list2 = list3;
                    str3 = str5;
                    it2 = it1;
                } else if (list.size() == 1) {
                    list2 = list;
                    c9529zT1 = (C9529zT1) AbstractC6552oM.I(list);
                    it2 = it1;
                } else {
                    list2 = list;
                    it2 = it1;
                    c9529zT1 = null;
                }
                if (c9529zT1 == null) {
                    if (str3.length() == 0) {
                        str3 = "—";
                    }
                    return AbstractC0094Ax.r("success", "message", "'" + ((Object) str3) + "' se koi report format match nahi hua. Ye saved hain: " + AbstractC6552oM.Q(list2, ", ", null, null, FI1.n0, 30) + ". User se poochho kaunsi bhejni hai.", false);
                }
                LQ1 lq3 = AbstractC7653sT1.a;
                if (AbstractC8011tn2.o(str4)) {
                    linkedHashMap = R50.O;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    it = AbstractC5868ln2.S(str4).iterator();
                    while (it.hasNext()) {
                        string = AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0((String) it.next()).toString())).toString();
                        if (string.length() != 0) {
                            length = string.length();
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i = -1;
                                } else {
                                    cCharAt = string.charAt(i);
                                    if (cCharAt == '=') {
                                    }
                                }
                                i++;
                            }
                            if (i > 0) {
                                strD = AbstractC7653sT1.d(string.substring(0, i));
                                String string4 = AbstractC5868ln2.s0(string.substring(i + 1)).toString();
                                if (strD.length() <= 0) {
                                }
                            }
                        }
                    }
                }
                map = linkedHashMap;
                C8993xT1 c8993xT2 = C8993xT1.a;
                String str19 = c9529zT1.a;
                String str110 = c9529zT1.c;
                Set<Map.Entry> setEntrySet2 = map.entrySet();
                arrayList = new ArrayList(AbstractC7088qM.r(setEntrySet2, 10));
                while (r6.hasNext()) {
                    arrayList.add(new C5911ly1(AbstractC7653sT1.d((String) entry.getKey()), AbstractC5868ln2.s0((String) entry.getValue()).toString()));
                }
                String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.k0(arrayList, new C9086xo1(21)), "\u0001", null, null, FI1.k0, 30);
                String string5 = AbstractC5868ln2.s0(str19).toString();
                Locale locale2 = Locale.ROOT;
                strK = AbstractC1258Mc0.k(string5.toLowerCase(locale2), "\u0002", AbstractC5868ln2.s0(str110).toString().toLowerCase(locale2), "\u0002", strQ2);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (z2) {
                    synchronized (C8993xT1.a) {
                        LinkedHashMap linkedHashMap3 = C8993xT1.b;
                        AbstractC8159uM.v(linkedHashMap3.entrySet(), new C1873Sa(16, jCurrentTimeMillis), true);
                        c8725wT1 = (C8725wT1) linkedHashMap3.get(strK);
                        if (c8725wT1 != null) {
                            mapG = c8725wT1.a;
                        } else {
                            mapG = null;
                        }
                        break;
                    }
                } else {
                    mapG = null;
                }
                if (mapG == null) {
                    DateTimeFormatter dateTimeFormatter2 = AbstractC6850pT1.a;
                    LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                    mapG = PU0.g(new C5911ly1(EnumC7118qT1.O, localDateTimeNow2.format(AbstractC6850pT1.a)), new C5911ly1(EnumC7118qT1.P, localDateTimeNow2.format(AbstractC6850pT1.b)), new C5911ly1(EnumC7118qT1.Q, localDateTimeNow2.format(AbstractC6850pT1.c)), new C5911ly1(EnumC7118qT1.R, localDateTimeNow2.format(AbstractC6850pT1.d)));
                }
                map2 = mapG;
                LQ1 lq4 = AbstractC7653sT1.a;
                c7385rT1B = AbstractC7653sT1.b(map, map2, c9529zT1.e);
                if (!c7385rT1B.b.isEmpty()) {
                    if (c9529zT1.f.isEmpty()) {
                        strE = "";
                    } else {
                        strE = AbstractC6079mb1.e("\nLast time ye bheja tha: ", AbstractC6552oM.Q(c9529zT1.f.entrySet(), ", ", null, null, FI1.m0, 30), " (user 'kal jaisa hi' bole to yahi value dobara bhej dena — apne se maan ke mat bharna).");
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(AbstractC6552oM.Q(c7385rT1B.b, ", ", null, null, null, 62), ".\nUser se ek-ek karke natural tarike se poochho (list mat padho), phir `send_report` dobara call karo values me `key=value` har line pe. Date/time apne aap bhar jaata hai.", strE, AbstractC0094Ax.n("NEED_VALUES — '", c9529zT1.b, "' (", c9529zT1.c, ") ke liye ye value chahiye: ")), true);
                }
                str6 = c7385rT1B.a;
                str7 = c9529zT1.c;
                if (c9529zT1.d) {
                    ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                    FT1 ft2 = new FT1(it2, str7, null);
                    dt1.R = it2;
                    dt1.S = c9529zT1;
                    dt1.T = map;
                    dt1.U = strK;
                    dt1.V = map2;
                    dt1.W = str6;
                    dt1.X = str7;
                    dt1.Y = z2;
                    dt1.Z = jCurrentTimeMillis;
                    dt1.d0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX6, ft2, dt1);
                    if (objH2 == xu) {
                        return xu;
                    }
                    z3 = z2;
                    j = jCurrentTimeMillis;
                    if (((Boolean) objH2).booleanValue()) {
                        long j3 = j;
                        z2 = z3;
                        jCurrentTimeMillis = j3;
                        z4 = z2;
                        i2 = 1;
                    } else {
                        z4 = z3;
                        jCurrentTimeMillis = j;
                        i2 = 0;
                    }
                } else {
                    z4 = z2;
                    i2 = 1;
                }
                C9529zT1 c9529zT6 = c9529zT1;
                str8 = strK;
                c9529zT2 = c9529zT6;
                IT1 it8 = it2;
                map3 = map;
                it3 = it8;
                if (i2 == 0) {
                }
                i3 = i2;
                str9 = str6;
                c9529zT3 = c9529zT2;
                f42 = null;
                map4 = map2;
                it4 = it3;
                str10 = str7;
                if (i3 == 0) {
                    break;
                }
                it4.b.b = false;
                ET2 et3 = it4.b;
                boolean z6 = c9529zT3.d;
                dt1.R = it4;
                dt1.S = c9529zT3;
                dt1.T = map3;
                dt1.U = str8;
                dt1.V = map4;
                dt1.W = str9;
                dt1.X = str10;
                dt1.a0 = i3;
                dt1.d0 = 5;
                objQ = et3.Q(str10, str9, z6, false, dt1);
                if (objQ == xu) {
                    return xu;
                }
                str11 = str9;
                map5 = map3;
                it5 = it4;
                i4 = i3;
                objH2 = objQ;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k45 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                    executorC8203uX = AbstractC5651l00.b;
                    et1 = new ET1(it5, c9529zT3, map5, str11, null);
                    dt1.R = c9529zT3;
                    dt1.S = str10;
                    dt1.T = null;
                    dt1.U = null;
                    dt1.V = null;
                    dt1.W = null;
                    dt1.X = null;
                    dt1.d0 = 6;
                    if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                        return xu;
                    }
                    str12 = str10;
                    c9529zT4 = c9529zT3;
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                }
            case 2:
                z2 = dt1.Y;
                list3 = (List) dt1.U;
                str4 = (String) dt1.T;
                str5 = (String) dt1.S;
                it1 = (IT1) dt1.R;
                Gg3.i(objH2);
                c9529zT1 = (C9529zT1) objH2;
                list2 = list3;
                str3 = str5;
                it2 = it1;
                if (c9529zT1 == null) {
                    if (str3.length() == 0) {
                        str3 = "—";
                    }
                    return AbstractC0094Ax.r("success", "message", "'" + ((Object) str3) + "' se koi report format match nahi hua. Ye saved hain: " + AbstractC6552oM.Q(list2, ", ", null, null, FI1.n0, 30) + ". User se poochho kaunsi bhejni hai.", false);
                }
                LQ1 lq5 = AbstractC7653sT1.a;
                if (AbstractC8011tn2.o(str4)) {
                    linkedHashMap = R50.O;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    it = AbstractC5868ln2.S(str4).iterator();
                    while (it.hasNext()) {
                        string = AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0((String) it.next()).toString())).toString();
                        if (string.length() != 0) {
                            length = string.length();
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i = -1;
                                } else {
                                    cCharAt = string.charAt(i);
                                    if (cCharAt == '=') {
                                    }
                                }
                                i++;
                            }
                            if (i > 0) {
                                strD = AbstractC7653sT1.d(string.substring(0, i));
                                String string6 = AbstractC5868ln2.s0(string.substring(i + 1)).toString();
                                if (strD.length() <= 0) {
                                }
                            }
                        }
                    }
                }
                map = linkedHashMap;
                C8993xT1 c8993xT3 = C8993xT1.a;
                String str111 = c9529zT1.a;
                String str112 = c9529zT1.c;
                Set<Map.Entry> setEntrySet3 = map.entrySet();
                arrayList = new ArrayList(AbstractC7088qM.r(setEntrySet3, 10));
                while (r6.hasNext()) {
                    arrayList.add(new C5911ly1(AbstractC7653sT1.d((String) entry.getKey()), AbstractC5868ln2.s0((String) entry.getValue()).toString()));
                }
                String strQ3 = AbstractC6552oM.Q(AbstractC6552oM.k0(arrayList, new C9086xo1(21)), "\u0001", null, null, FI1.k0, 30);
                String string7 = AbstractC5868ln2.s0(str111).toString();
                Locale locale3 = Locale.ROOT;
                strK = AbstractC1258Mc0.k(string7.toLowerCase(locale3), "\u0002", AbstractC5868ln2.s0(str112).toString().toLowerCase(locale3), "\u0002", strQ3);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (z2) {
                    synchronized (C8993xT1.a) {
                        LinkedHashMap linkedHashMap4 = C8993xT1.b;
                        AbstractC8159uM.v(linkedHashMap4.entrySet(), new C1873Sa(16, jCurrentTimeMillis), true);
                        c8725wT1 = (C8725wT1) linkedHashMap4.get(strK);
                        if (c8725wT1 != null) {
                            mapG = c8725wT1.a;
                        } else {
                            mapG = null;
                        }
                        break;
                    }
                } else {
                    mapG = null;
                }
                if (mapG == null) {
                    DateTimeFormatter dateTimeFormatter3 = AbstractC6850pT1.a;
                    LocalDateTime localDateTimeNow3 = LocalDateTime.now();
                    mapG = PU0.g(new C5911ly1(EnumC7118qT1.O, localDateTimeNow3.format(AbstractC6850pT1.a)), new C5911ly1(EnumC7118qT1.P, localDateTimeNow3.format(AbstractC6850pT1.b)), new C5911ly1(EnumC7118qT1.Q, localDateTimeNow3.format(AbstractC6850pT1.c)), new C5911ly1(EnumC7118qT1.R, localDateTimeNow3.format(AbstractC6850pT1.d)));
                }
                map2 = mapG;
                LQ1 lq6 = AbstractC7653sT1.a;
                c7385rT1B = AbstractC7653sT1.b(map, map2, c9529zT1.e);
                if (!c7385rT1B.b.isEmpty()) {
                    if (c9529zT1.f.isEmpty()) {
                        strE = "";
                    } else {
                        strE = AbstractC6079mb1.e("\nLast time ye bheja tha: ", AbstractC6552oM.Q(c9529zT1.f.entrySet(), ", ", null, null, FI1.m0, 30), " (user 'kal jaisa hi' bole to yahi value dobara bhej dena — apne se maan ke mat bharna).");
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(AbstractC6552oM.Q(c7385rT1B.b, ", ", null, null, null, 62), ".\nUser se ek-ek karke natural tarike se poochho (list mat padho), phir `send_report` dobara call karo values me `key=value` har line pe. Date/time apne aap bhar jaata hai.", strE, AbstractC0094Ax.n("NEED_VALUES — '", c9529zT1.b, "' (", c9529zT1.c, ") ke liye ye value chahiye: ")), true);
                }
                str6 = c7385rT1B.a;
                str7 = c9529zT1.c;
                if (c9529zT1.d) {
                    ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                    FT1 ft3 = new FT1(it2, str7, null);
                    dt1.R = it2;
                    dt1.S = c9529zT1;
                    dt1.T = map;
                    dt1.U = strK;
                    dt1.V = map2;
                    dt1.W = str6;
                    dt1.X = str7;
                    dt1.Y = z2;
                    dt1.Z = jCurrentTimeMillis;
                    dt1.d0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX7, ft3, dt1);
                    if (objH2 == xu) {
                        return xu;
                    }
                    z3 = z2;
                    j = jCurrentTimeMillis;
                    if (((Boolean) objH2).booleanValue()) {
                        long j4 = j;
                        z2 = z3;
                        jCurrentTimeMillis = j4;
                        z4 = z2;
                        i2 = 1;
                    } else {
                        z4 = z3;
                        jCurrentTimeMillis = j;
                        i2 = 0;
                    }
                } else {
                    z4 = z2;
                    i2 = 1;
                }
                C9529zT1 c9529zT7 = c9529zT1;
                str8 = strK;
                c9529zT2 = c9529zT7;
                IT1 it9 = it2;
                map3 = map;
                it3 = it9;
                if (i2 == 0) {
                }
                i3 = i2;
                str9 = str6;
                c9529zT3 = c9529zT2;
                f42 = null;
                map4 = map2;
                it4 = it3;
                str10 = str7;
                if (i3 == 0) {
                    break;
                }
                it4.b.b = false;
                ET2 et4 = it4.b;
                boolean z7 = c9529zT3.d;
                dt1.R = it4;
                dt1.S = c9529zT3;
                dt1.T = map3;
                dt1.U = str8;
                dt1.V = map4;
                dt1.W = str9;
                dt1.X = str10;
                dt1.a0 = i3;
                dt1.d0 = 5;
                objQ = et4.Q(str10, str9, z7, false, dt1);
                if (objQ == xu) {
                    return xu;
                }
                str11 = str9;
                map5 = map3;
                it5 = it4;
                i4 = i3;
                objH2 = objQ;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k46 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                    executorC8203uX = AbstractC5651l00.b;
                    et1 = new ET1(it5, c9529zT3, map5, str11, null);
                    dt1.R = c9529zT3;
                    dt1.S = str10;
                    dt1.T = null;
                    dt1.U = null;
                    dt1.V = null;
                    dt1.W = null;
                    dt1.X = null;
                    dt1.d0 = 6;
                    if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                        return xu;
                    }
                    str12 = str10;
                    c9529zT4 = c9529zT3;
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                }
            case 3:
                j = dt1.Z;
                z3 = dt1.Y;
                str7 = dt1.X;
                str6 = dt1.W;
                map2 = dt1.V;
                strK = (String) dt1.U;
                map = (Map) dt1.T;
                c9529zT1 = (C9529zT1) dt1.S;
                it2 = (IT1) dt1.R;
                Gg3.i(objH2);
                if (((Boolean) objH2).booleanValue()) {
                    long j5 = j;
                    z2 = z3;
                    jCurrentTimeMillis = j5;
                    z4 = z2;
                    i2 = 1;
                } else {
                    z4 = z3;
                    jCurrentTimeMillis = j;
                    i2 = 0;
                }
                C9529zT1 c9529zT8 = c9529zT1;
                str8 = strK;
                c9529zT2 = c9529zT8;
                IT1 it10 = it2;
                map3 = map;
                it3 = it10;
                if (i2 == 0) {
                }
                i3 = i2;
                str9 = str6;
                c9529zT3 = c9529zT2;
                f42 = null;
                map4 = map2;
                it4 = it3;
                str10 = str7;
                if (i3 == 0) {
                    break;
                }
                it4.b.b = false;
                ET2 et5 = it4.b;
                boolean z8 = c9529zT3.d;
                dt1.R = it4;
                dt1.S = c9529zT3;
                dt1.T = map3;
                dt1.U = str8;
                dt1.V = map4;
                dt1.W = str9;
                dt1.X = str10;
                dt1.a0 = i3;
                dt1.d0 = 5;
                objQ = et5.Q(str10, str9, z8, false, dt1);
                if (objQ == xu) {
                    return xu;
                }
                str11 = str9;
                map5 = map3;
                it5 = it4;
                i4 = i3;
                objH2 = objQ;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k47 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                    executorC8203uX = AbstractC5651l00.b;
                    et1 = new ET1(it5, c9529zT3, map5, str11, null);
                    dt1.R = c9529zT3;
                    dt1.S = str10;
                    dt1.T = null;
                    dt1.U = null;
                    dt1.V = null;
                    dt1.W = null;
                    dt1.X = null;
                    dt1.d0 = 6;
                    if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                        return xu;
                    }
                    str12 = str10;
                    c9529zT4 = c9529zT3;
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                }
            case 4:
                i2 = dt1.a0;
                jCurrentTimeMillis = dt1.Z;
                str7 = dt1.X;
                str6 = dt1.W;
                map2 = dt1.V;
                str8 = (String) dt1.U;
                map3 = (Map) dt1.T;
                c9529zT2 = (C9529zT1) dt1.S;
                it3 = (IT1) dt1.R;
                Gg3.i(objH2);
                F42 f44 = (F42) objH2;
                i3 = i2;
                str9 = str6;
                f42 = f44;
                c9529zT3 = c9529zT2;
                map4 = map2;
                it4 = it3;
                str10 = str7;
                if (i3 == 0) {
                    break;
                }
                it4.b.b = false;
                ET2 et6 = it4.b;
                boolean z9 = c9529zT3.d;
                dt1.R = it4;
                dt1.S = c9529zT3;
                dt1.T = map3;
                dt1.U = str8;
                dt1.V = map4;
                dt1.W = str9;
                dt1.X = str10;
                dt1.a0 = i3;
                dt1.d0 = 5;
                objQ = et6.Q(str10, str9, z9, false, dt1);
                if (objQ == xu) {
                    return xu;
                }
                str11 = str9;
                map5 = map3;
                it5 = it4;
                i4 = i3;
                objH2 = objQ;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k48 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                    executorC8203uX = AbstractC5651l00.b;
                    et1 = new ET1(it5, c9529zT3, map5, str11, null);
                    dt1.R = c9529zT3;
                    dt1.S = str10;
                    dt1.T = null;
                    dt1.U = null;
                    dt1.V = null;
                    dt1.W = null;
                    dt1.X = null;
                    dt1.d0 = 6;
                    if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                        return xu;
                    }
                    str12 = str10;
                    c9529zT4 = c9529zT3;
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                }
            case 5:
                i4 = dt1.a0;
                String str20 = dt1.X;
                String str21 = dt1.W;
                Map map6 = dt1.V;
                String str22 = (String) dt1.U;
                Map map7 = (Map) dt1.T;
                C9529zT1 c9529zT9 = (C9529zT1) dt1.S;
                IT1 it11 = (IT1) dt1.R;
                Gg3.i(objH2);
                str10 = str20;
                map4 = map6;
                map5 = map7;
                c9529zT3 = c9529zT9;
                it5 = it11;
                str8 = str22;
                str11 = str21;
                ts2 = (TS2) objH2;
                if (i4 != 0) {
                    K42 k49 = K42.a;
                    K42.n(str10, str11, ts2 instanceof SS2);
                }
                if (ts2 instanceof SS2) {
                    if (ts2 instanceof RS2) {
                        throw new C6288nN();
                    }
                    if (i4 != 0) {
                        K42.o(K42.a, str10, str11, true, 4);
                        C8993xT1.a.a(System.currentTimeMillis(), str8, map4);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Report nahi bhej payi: ", ((RS2) ts2).a, " — message ready hai, dobara try karun?"), false);
                }
                synchronized (C8993xT1.a) {
                    C8993xT1.b.remove(str8);
                    executorC8203uX = AbstractC5651l00.b;
                    et1 = new ET1(it5, c9529zT3, map5, str11, null);
                    dt1.R = c9529zT3;
                    dt1.S = str10;
                    dt1.T = null;
                    dt1.U = null;
                    dt1.V = null;
                    dt1.W = null;
                    dt1.X = null;
                    dt1.d0 = 6;
                    if (AbstractC5030if3.h(executorC8203uX, et1, dt1) == xu) {
                        return xu;
                    }
                    str12 = str10;
                    c9529zT4 = c9529zT3;
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
                }
            case 6:
                str12 = (String) dt1.S;
                c9529zT4 = (C9529zT1) dt1.R;
                Gg3.i(objH2);
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", c9529zT4.b, "' report '", str12, "' pe bhej di ✅ (values yaad rakh li hain — agli baar bata dungi kal kya bheja tha)."), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
