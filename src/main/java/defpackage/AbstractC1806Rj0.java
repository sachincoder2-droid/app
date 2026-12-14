package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Rj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1806Rj0 {
    public static final LinkedHashMap a = PU0.e(new C5911ly1("gemini-2.5-flash", "2026-12-01"), new C5911ly1("gemini-2.5-pro", "2026-12-01"), new C5911ly1("gemini-3.1-flash-lite", "2027-05-07"), new C5911ly1("gemini-3.1-flash-lite-preview", "2000-01-01"), new C5911ly1("gemini-3-pro-preview", "2000-01-01"), new C5911ly1("gemini-2.0-*", "2000-01-01"));
    public static final LQ1 b = new LQ1("^[a-z0-9][a-z0-9.\\-]*[a-z0-9]$");
    public static final LQ1 c = new LQ1("^[a-z0-9][a-z0-9.\\-]*$");

    public static LocalDate a(String str) {
        Object nu1;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() < 10) {
            return null;
        }
        try {
            nu1 = LocalDate.parse(string.substring(0, 10));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (LocalDate) (nu1 instanceof NU1 ? null : nu1);
    }

    public static boolean b(String str, LinkedHashMap linkedHashMap, LocalDate localDate) {
        LocalDate localDateA;
        String str2 = (String) linkedHashMap.get(str);
        if (str2 != null) {
            localDateA = a(str2);
        } else {
            String str3 = null;
            for (String str4 : linkedHashMap.keySet()) {
                if (AbstractC8011tn2.l(str4, "*", false)) {
                    String strB = AbstractC5868ln2.B(1, str4);
                    if (AbstractC8011tn2.u(str, strB, false) && (str3 == null || strB.length() > str3.length() - 1)) {
                        str3 = str4;
                    }
                }
            }
            localDateA = str3 != null ? a((String) PU0.d(str3, linkedHashMap)) : null;
        }
        if (localDateA != null) {
            return !localDate.isBefore(localDateA);
        }
        return false;
    }

    public static String c(String str) {
        String lowerCase = AbstractC5868ln2.X("models/", AbstractC5868ln2.s0(str).toString()).toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        if (3 > length || length >= 81 || !b.e(lowerCase)) {
            return null;
        }
        return lowerCase;
    }

    public static C1702Qj0 d(JSONObject jSONObject) {
        LocalDate localDateA;
        if (jSONObject == null) {
            return new C1702Qj0();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("retired");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String lowerCase = AbstractC5868ln2.X("models/", AbstractC5868ln2.s0(next).toString()).toLowerCase(Locale.ROOT);
                if (AbstractC8011tn2.l(lowerCase, "*", false)) {
                    String strB = AbstractC5868ln2.B(1, lowerCase);
                    int length = strB.length();
                    if (3 > length || length >= 81 || !c.e(strB)) {
                        lowerCase = null;
                    }
                } else {
                    lowerCase = c(lowerCase);
                }
                if (lowerCase != null && (localDateA = a(jSONObjectOptJSONObject.optString(next))) != null) {
                    linkedHashMap.put(lowerCase, localDateA.toString());
                }
            }
        }
        return new C1702Qj0(e(jSONObject.optJSONArray("chain")), e(jSONObject.optJSONArray("quick")), linkedHashMap);
    }

    public static final List e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strC = c(jSONArray.optString(i));
            if (strC != null) {
                linkedHashSet.add(strC);
            }
            if (linkedHashSet.size() >= 24) {
                break;
            }
        }
        return AbstractC6552oM.q0(linkedHashSet);
    }

    public static List f(List list, List list2, List list3) {
        if (list3.isEmpty()) {
            return null;
        }
        if (list.equals(list2)) {
            return list3;
        }
        if (list.size() != list2.size() + 1 || !AbstractC2894ag3.b(list.subList(1, list.size()), list2)) {
            return null;
        }
        String str = (String) list.get(0);
        String strC = c(str);
        List listSingletonList = Collections.singletonList(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (!AbstractC2894ag3.b((String) obj, strC)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.c0(arrayList, listSingletonList);
    }
}
