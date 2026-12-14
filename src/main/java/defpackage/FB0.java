package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class FB0 {
    public static final List a = AbstractC6820pM.i("instal", "instol", "downlo", "downlod", "daunlo", "dounlo", "inistal");
    public static final LQ1 b = new LQ1("(^| )(play|ple|plei|pley|pile) ?(store|stor|istor|estor)( |$)");
    public static final Set c = B52.i("nahi", "nahin", "nhi", "naheen", "mat", "ruko", "ruk", "rukna", "rehne", "rahne", "cancel", "kainsal", "no", "stop", "chhodo", "chodo", "chhod");
    public static final List d = AbstractC6820pM.i("dow", "dau", "dou", "dao", "daw");

    public static boolean a(String str, String str2) {
        ArrayList arrayListE = e(str);
        if (arrayListE.isEmpty()) {
            return false;
        }
        if (!arrayListE.isEmpty()) {
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                if (c((String) it.next())) {
                    return true;
                }
            }
        }
        if (b.a(AbstractC6552oM.Q(arrayListE, " ", null, null, null, 62))) {
            return true;
        }
        return (AbstractC8011tn2.o(str2) ^ true) && AbstractC6392nk2.h(str2, arrayListE);
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((i <= 0 || (!AbstractC5868ln2.y("aeiou", cCharAt) && !AbstractC5868ln2.y(str2, cCharAt))) && (sb.length() <= 0 || sb.charAt(sb.length() - 1) != cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean c(String str) {
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (str.length() < 5) {
            return false;
        }
        if (AbstractC8011tn2.u(str, "in", false) && AbstractC8011tn2.u(b(str, ""), "instl", false)) {
            return true;
        }
        List list2 = d;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it2.next(), false)) {
                    if (!AbstractC8011tn2.u(b(str, "wv"), "dnl", false)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d(String str) {
        if (str == null) {
            str = "";
        }
        ArrayList arrayListE = e(str);
        if (arrayListE.isEmpty()) {
            return false;
        }
        Iterator it = arrayListE.iterator();
        while (it.hasNext()) {
            if (c.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList e(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static EB0 f(String str, String str2, ArrayList arrayList) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        int length = string.length();
        EB0 eb0 = EB0.Q;
        if (length == 0 || e(string).isEmpty()) {
            return eb0;
        }
        if (!a(string, str2)) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (a((String) it.next(), str2)) {
                    }
                }
            }
            return EB0.P;
        }
        return EB0.O;
    }
}
