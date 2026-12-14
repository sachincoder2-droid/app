package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2129Um {
    public static final C2129Um a = new C2129Um();
    public static final List b;
    public static final String c;

    static {
        List listI = AbstractC6820pM.i(new C3724dn("maya_v1", "maya", "Maya", "Full body, stands in the screen", "Tum ek young Indian woman ho — lambe kaale baal jo khule rehte hain, brown aankhein, warm skin. Full body dikhti ho, khadi hui, casual kapdon me.", "promax", false, false, 35, 10, 960), new C3724dn("maya_studio", "maya", "Maya — studio", "Waist-up, closer in", "Tum ek young Indian woman ho — lambe kaale baal, brown aankhein. Kamar se upar dikhti ho, kaafi paas se, jaise video call pe ho.", "promax", false, false, 17, 20, 960));
        b = listI;
        c = ((C3724dn) AbstractC6552oM.I(listI)).a;
    }

    public static C3724dn a(String str, List list) {
        Object obj;
        Object next;
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C3724dn) next).a, str));
        C3724dn c3724dn = (C3724dn) next;
        if (c3724dn != null) {
            return c3724dn;
        }
        for (Object obj2 : list) {
            if (AbstractC2894ag3.b(((C3724dn) obj2).a, c)) {
                obj = obj2;
                break;
            }
        }
        C3724dn c3724dn2 = (C3724dn) obj;
        return c3724dn2 == null ? (C3724dn) AbstractC6552oM.I(list) : c3724dn2;
    }

    public static List b(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C3724dn c3724dn = (C3724dn) obj;
            if (!c3724dn.h && !c3724dn.g) {
                Set set = CC2.a;
                GB2 gb2 = GB2.O;
                if (CC2.a(gb2, EnumC3872eL1.Q) || CC2.b(c3724dn.f) == gb2) {
                    if (str == null || AbstractC2894ag3.b(c3724dn.b, str)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return AbstractC6552oM.k0(arrayList, B52.b(C3673dc.n0, C3673dc.o0));
    }

    public static List c(List list, String str, String str2, GB2 gb2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C3724dn) obj).i) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return Q50.O;
        }
        C3724dn c3724dnA = a(str, arrayList);
        C3348cO0 c3348cO0 = new C3348cO0();
        if (AbstractC2894ag3.b(c3724dnA.b, str2)) {
            c3348cO0.add(c3724dnA);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (AbstractC2894ag3.b(((C3724dn) obj2).b, str2)) {
                arrayList2.add(obj2);
            }
        }
        c3348cO0.addAll(arrayList2);
        c3348cO0.add(c3724dnA);
        c3348cO0.addAll(arrayList);
        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        ListIterator listIterator = c3348cO0C.listIterator(0);
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                break;
            }
            Object next = c2042Tq0.next();
            if (hashSet.add(((C3724dn) next).a)) {
                arrayList3.add(next);
            }
        }
        Set set = CC2.a;
        EnumC3872eL1 enumC3872eL1 = EnumC3872eL1.Q;
        if (CC2.a(gb2, enumC3872eL1)) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            C3724dn c3724dn = (C3724dn) obj3;
            if (!c3724dn.h && !c3724dn.g) {
                Set set2 = CC2.a;
                GB2 gb3 = GB2.O;
                if (CC2.a(gb3, enumC3872eL1) || CC2.b(c3724dn.f) == gb3) {
                    arrayList4.add(obj3);
                }
            }
        }
        return arrayList4;
    }

    public static boolean d(String str) {
        int length = str.length();
        if (1 > length || length >= 41) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '_')) {
                return false;
            }
        }
        return true;
    }

    public static List e(List list) {
        List<C3724dn> list2 = b;
        if (list == null || list.isEmpty()) {
            return list2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C3724dn c3724dn : list2) {
            linkedHashMap.put(c3724dn.a, c3724dn);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3724dn c3724dn2 = (C3724dn) it.next();
            C3724dn c3724dn3 = (C3724dn) linkedHashMap.get(c3724dn2.a);
            linkedHashMap.put(c3724dn2.a, (!AbstractC8011tn2.o(c3724dn2.e) || c3724dn3 == null) ? c3724dn2 : new C3724dn(c3724dn2.a, c3724dn2.b, c3724dn2.c, c3724dn2.d, c3724dn3.e, c3724dn2.f, c3724dn2.g, c3724dn2.h, c3724dn2.i, c3724dn2.j, c3724dn2.k, c3724dn2.l));
        }
        return AbstractC6552oM.k0(linkedHashMap.values(), B52.b(C3673dc.p0, C3673dc.q0));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0228  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0203  */
    /* JADX WARN: Code duplicated, block: B:94:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0210  */
    /* JADX WARN: Code duplicated, block: B:98:0x0224  */
    public static ArrayList f(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArray;
        int i;
        ArrayList arrayList2;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList3;
        String str9;
        String strOptString;
        String str10;
        String strOptString2;
        String str11;
        boolean z;
        int length;
        int i2;
        JSONObject jSONObjectOptJSONObject;
        String str12;
        String strOptString3;
        String str13;
        JSONArray jSONArray2;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("characters")) == null) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList(jSONArrayOptJSONArray.length());
        int length2 = jSONArrayOptJSONArray.length();
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            str2 = "order";
            str3 = "promax";
            str4 = "key";
            if (i3 >= length2) {
                break;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString4 = jSONObjectOptJSONObject2.optString("key");
                String str14 = AbstractC8011tn2.o(strOptString4) ^ true ? strOptString4 : null;
                if (str14 != null) {
                    String strOptString5 = jSONObjectOptJSONObject2.optString("persona");
                    String str15 = AbstractC8011tn2.o(strOptString5) ^ true ? strOptString5 : null;
                    if (str15 != null) {
                        String strOptString6 = jSONObjectOptJSONObject2.optString("label");
                        String str16 = AbstractC8011tn2.o(strOptString6) ? str14 : strOptString6;
                        String strOptString7 = jSONObjectOptJSONObject2.optString("description");
                        String strOptString8 = jSONObjectOptJSONObject2.optString("appearance");
                        String strOptString9 = jSONObjectOptJSONObject2.optString("minTier");
                        arrayList4.add(new C3724dn(str14, str15, str16, strOptString7, strOptString8, AbstractC8011tn2.o(strOptString9) ? "promax" : strOptString9, jSONObjectOptJSONObject2.optBoolean("adult", false), jSONObjectOptJSONObject2.optBoolean("wallpaperOnly", false), jSONObjectOptJSONObject2.optInt("sizeMb", 20), jSONObjectOptJSONObject2.optInt("order", 100), 768));
                    }
                }
            }
            i3++;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("scenes");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            int i4 = 0;
            while (i4 < length3) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i4);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONArray = jSONArrayOptJSONArray3;
                    length3 = length3;
                    i = i4;
                    arrayList3 = arrayList4;
                    z = z2;
                    str9 = str2;
                    str7 = str3;
                    str8 = str4;
                } else {
                    String strOptString10 = jSONObjectOptJSONObject3.optString(str4);
                    if (!d(strOptString10)) {
                        jSONArray = jSONArrayOptJSONArray3;
                        length3 = length3;
                        i = i4;
                        arrayList3 = arrayList4;
                        z = z2;
                        str9 = str2;
                        str7 = str3;
                        str8 = str4;
                    } else if (arrayList4.isEmpty()) {
                        arrayList = new ArrayList();
                        jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("variants");
                        jSONArray = jSONArrayOptJSONArray3;
                        if (jSONArrayOptJSONArray2 != null) {
                            length = jSONArrayOptJSONArray2.length();
                            i2 = 0;
                            while (i2 < length) {
                                int i5 = length;
                                jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                                if (jSONObjectOptJSONObject == null) {
                                    str12 = str3;
                                    str13 = str4;
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                } else {
                                    str12 = str3;
                                    strOptString3 = jSONObjectOptJSONObject.optString(str4);
                                    str13 = str4;
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                    int iOptInt = jSONObjectOptJSONObject.optInt("w", 0);
                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("h", 0);
                                    int iOptInt3 = jSONObjectOptJSONObject.optInt("fps", 0);
                                    if (!d(strOptString3) && iOptInt > 0 && iOptInt2 > 0 && iOptInt3 > 0) {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it = arrayList.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (AbstractC2894ag3.b(((LY1) it.next()).a, strOptString3)) {
                                                    }
                                                }
                                            }
                                        }
                                        arrayList.add(new LY1(iOptInt, iOptInt2, iOptInt3, AbstractC9316yf3.c(jSONObjectOptJSONObject.optLong("bytes", 0L), 0L), strOptString3, AbstractC0094Ax.j("sha256", jSONObjectOptJSONObject).toLowerCase(Locale.ROOT)));
                                    }
                                }
                                i2++;
                                length = i5;
                                jSONArrayOptJSONArray2 = jSONArray2;
                                strOptString10 = strOptString10;
                                str3 = str12;
                                str4 = str13;
                                arrayList4 = arrayList4;
                                i4 = i4;
                                str2 = str2;
                            }
                        }
                        i = i4;
                        arrayList2 = arrayList4;
                        str5 = strOptString10;
                        str6 = str2;
                        str7 = str3;
                        str8 = str4;
                        if (arrayList.isEmpty()) {
                            arrayList3 = arrayList2;
                            str9 = str6;
                            z = false;
                        } else {
                            strOptString = jSONObjectOptJSONObject3.optString("label");
                            if (AbstractC8011tn2.o(strOptString)) {
                                str10 = str5;
                            } else {
                                str10 = strOptString;
                            }
                            String strOptString11 = jSONObjectOptJSONObject3.optString("description");
                            String strOptString12 = jSONObjectOptJSONObject3.optString("appearance");
                            strOptString2 = jSONObjectOptJSONObject3.optString("minTier");
                            if (AbstractC8011tn2.o(strOptString2)) {
                                str11 = str7;
                            } else {
                                str11 = strOptString2;
                            }
                            z = false;
                            str9 = str6;
                            arrayList3 = arrayList2;
                            arrayList3.add(new C3724dn(str5, "scene", str10, strOptString11, strOptString12, str11, false, true, true, arrayList, jSONObjectOptJSONObject3.optInt("sizeMb", 0), jSONObjectOptJSONObject3.optInt(str9, 0)));
                        }
                    } else {
                        Iterator it2 = arrayList4.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                arrayList = new ArrayList();
                                jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("variants");
                                jSONArray = jSONArrayOptJSONArray3;
                                if (jSONArrayOptJSONArray2 != null) {
                                    length = jSONArrayOptJSONArray2.length();
                                    i2 = 0;
                                    while (i2 < length) {
                                        int i6 = length;
                                        jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                                        if (jSONObjectOptJSONObject == null) {
                                            str12 = str3;
                                            str13 = str4;
                                            jSONArray2 = jSONArrayOptJSONArray2;
                                        } else {
                                            str12 = str3;
                                            strOptString3 = jSONObjectOptJSONObject.optString(str4);
                                            str13 = str4;
                                            jSONArray2 = jSONArrayOptJSONArray2;
                                            int iOptInt4 = jSONObjectOptJSONObject.optInt("w", 0);
                                            int iOptInt5 = jSONObjectOptJSONObject.optInt("h", 0);
                                            int iOptInt6 = jSONObjectOptJSONObject.optInt("fps", 0);
                                            if (!d(strOptString3)) {
                                            }
                                        }
                                        i2++;
                                        length = i6;
                                        jSONArrayOptJSONArray2 = jSONArray2;
                                        strOptString10 = strOptString10;
                                        str3 = str12;
                                        str4 = str13;
                                        arrayList4 = arrayList4;
                                        i4 = i4;
                                        str2 = str2;
                                    }
                                }
                                i = i4;
                                arrayList2 = arrayList4;
                                str5 = strOptString10;
                                str6 = str2;
                                str7 = str3;
                                str8 = str4;
                                if (arrayList.isEmpty()) {
                                    strOptString = jSONObjectOptJSONObject3.optString("label");
                                    if (AbstractC8011tn2.o(strOptString)) {
                                        str10 = str5;
                                    } else {
                                        str10 = strOptString;
                                    }
                                    String strOptString13 = jSONObjectOptJSONObject3.optString("description");
                                    String strOptString14 = jSONObjectOptJSONObject3.optString("appearance");
                                    strOptString2 = jSONObjectOptJSONObject3.optString("minTier");
                                    if (AbstractC8011tn2.o(strOptString2)) {
                                        str11 = str7;
                                    } else {
                                        str11 = strOptString2;
                                    }
                                    z = false;
                                    str9 = str6;
                                    arrayList3 = arrayList2;
                                    arrayList3.add(new C3724dn(str5, "scene", str10, strOptString13, strOptString14, str11, false, true, true, arrayList, jSONObjectOptJSONObject3.optInt("sizeMb", 0), jSONObjectOptJSONObject3.optInt(str9, 0)));
                                } else {
                                    arrayList3 = arrayList2;
                                    str9 = str6;
                                }
                            } else if (AbstractC2894ag3.b(((C3724dn) it2.next()).a, strOptString10)) {
                                jSONArray = jSONArrayOptJSONArray3;
                                length3 = length3;
                                i = i4;
                                arrayList3 = arrayList4;
                                str9 = str2;
                                str7 = str3;
                                str8 = str4;
                            }
                            z = false;
                        }
                    }
                }
                z2 = z;
                str2 = str9;
                i4 = i + 1;
                jSONArrayOptJSONArray3 = jSONArray;
                str3 = str7;
                str4 = str8;
                arrayList4 = arrayList3;
                length3 = length3;
            }
        }
        return arrayList4;
    }
}
