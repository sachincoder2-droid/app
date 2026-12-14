package defpackage;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jf3 {
    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Qg3.j(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString().toUpperCase(Locale.ROOT);
    }

    public static String b(String str, ArrayList arrayList) {
        String strL0;
        int length;
        String lowerCase = AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(str).toString(), " ").toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(((C9246yP2) obj).b).toString(), " ").toLowerCase(Locale.ROOT).equals(lowerCase)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Long.valueOf(((C9246yP2) it.next()).a));
        }
        if (AbstractC6552oM.C(arrayList3).size() != 1) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String string = AbstractC5868ln2.s0(((C9246yP2) it2.next()).c).toString();
            if (!AbstractC8011tn2.l(string, "@s.whatsapp.net", false) || 8 > (length = (strL0 = AbstractC5868ln2.l0(string, '@', string)).length()) || length >= 16) {
                strL0 = null;
                break;
            }
            for (int i = 0; i < strL0.length(); i++) {
                if (!Character.isDigit(strL0.charAt(i))) {
                    strL0 = null;
                    break;
                }
            }
            if (strL0 != null) {
                arrayList4.add(strL0);
            }
        }
        return (String) AbstractC6552oM.i0(AbstractC6552oM.C(arrayList4));
    }

    public static String c(String str) {
        Object nu1;
        if (str == null) {
            return null;
        }
        try {
            List listD0 = AbstractC5868ln2.d0(str, new char[]{'.'}, 0, 6);
            if (listD0.size() < 2) {
                return null;
            }
            String strOptString = new JSONObject(new String(Base64.getUrlDecoder().decode(AbstractC5868ln2.T(((((String) listD0.get(1)).length() + 3) / 4) * 4, (String) listD0.get(1))), SD.a)).optString("sub");
            boolean z = !AbstractC8011tn2.o(strOptString);
            nu1 = strOptString;
            if (!z) {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }

    public static String d(String str) {
        if (str == null) {
            str = "";
        }
        String strR = AbstractC8011tn2.r(AbstractC5868ln2.X("@", AbstractC5868ln2.s0(str).toString()).toLowerCase(Locale.ROOT), " ", "", false);
        if (strR.length() > 0 && strR.length() <= 30) {
            for (int i = 0; i < strR.length(); i++) {
                char cCharAt = strR.charAt(i);
                if (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '.' || cCharAt == '_')) {
                }
            }
            return strR;
        }
        return null;
    }
}
