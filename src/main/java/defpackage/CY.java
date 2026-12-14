package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class CY {
    public static final Set a = B52.i("delivered", "read", "sent", "pending", "sending", "seen");
    public static final List b = AbstractC6820pM.i("डिलीवर", "पढ़ा", "भेजा", "भेज दिया");
    public static final List c = AbstractC6820pM.i("for everyone", "for all", "सभी के लिए", "सबके लिए");
    public static final List d = AbstractC6820pM.i("for me", "for myself", "मेरे लिए", "अपने लिए");
    public static final Set e = B52.i("delete", "delete message", "delete messages", "डिलीट", "डिलीट करें", "मिटाएं", "हटाएं");
    public static final Set f = B52.i("cancel", "no", "रद्द करें", "रद्द", "नहीं");
    public static final List g = AbstractC6820pM.i("you deleted this message", "this message was deleted", "you deleted this", "message deleted", "आपने यह मैसेज डिलीट कर दिया", "यह मैसेज डिलीट कर दिया गया", "आपने इस मैसेज को डिलीट कर दिया", "इस मैसेज को डिलीट कर दिया गया");

    public static boolean a(String str) {
        String strE = e(str);
        if (strE.length() > 0) {
            Set set = f;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (strE.equals((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(String str) {
        String strE = e(str);
        if (strE.length() == 0) {
            return false;
        }
        List list = c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String str) {
        String strE = e(str);
        if (strE.length() == 0 || b(strE)) {
            return false;
        }
        List list = d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static Boolean d(C9547zY c9547zY, int i) {
        String str = c9547zY.e;
        if (i <= 0) {
            return f(str);
        }
        int i2 = i - c9547zY.c;
        int i3 = (int) (i * 0.04f);
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = c9547zY.b;
        if (i4 - i2 > i3) {
            return Boolean.TRUE;
        }
        return i2 - i4 > i3 ? Boolean.FALSE : f(str);
    }

    public static String e(String str) {
        return AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static Boolean f(String str) {
        if (AbstractC8011tn2.o(str)) {
            return null;
        }
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{Nd}]+", 0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Set set = a;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (arrayList.contains((String) it.next())) {
                    return Boolean.TRUE;
                }
            }
        }
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (AbstractC5868ln2.x(str, (String) it2.next(), false)) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }
}
