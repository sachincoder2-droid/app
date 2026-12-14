package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class U2 {
    public static final Set a = B52.i("ad", "ads", "sponsored", "advertisement", "advert", "promoted", "promoted video", "प्रायोजित", "विज्ञापन", "विज्ञापित");
    public static final Set b = B52.i("install", "learn more", "shop now", "visit site", "visit advertiser", "sign up", "order now", "book now", "get offer", "download app", "और जानें", "इंस्टॉल करें");
    public static final List c = AbstractC6820pM.i("sponsored", "advertisement", "advertiser");
    public static final List d = AbstractC6820pM.i("प्रायोजित", "विज्ञापन", "विज्ञापित");

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    public static boolean a(String str) {
        List<String> list;
        int i;
        int iL;
        Character chH;
        String strB = b(str);
        if (strB == null) {
            return false;
        }
        if (!a.contains(strB) && !b.contains(strB)) {
            List list2 = d;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                list = c;
                if (!(list instanceof Collection)) {
                }
                for (String str2 : list) {
                    i = 0;
                    while (true) {
                        iL = AbstractC5868ln2.L(strB, str2, i, false, 4);
                        if (iL < 0) {
                            break;
                        }
                        chH = AbstractC5868ln2.H(iL - 1, strB);
                        Character chH2 = AbstractC5868ln2.H(str2.length() + iL, strB);
                        if (chH == null) {
                        }
                        i = iL + 1;
                    }
                }
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strB, (String) it.next(), false)) {
                }
            }
            list = c;
            if (!(list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            while (r1.hasNext()) {
                i = 0;
                while (true) {
                    iL = AbstractC5868ln2.L(strB, str2, i, false, 4);
                    if (iL < 0) {
                        break;
                    }
                    chH = AbstractC5868ln2.H(iL - 1, strB);
                    Character chH3 = AbstractC5868ln2.H(str2.length() + iL, strB);
                    if ((chH == null && (Character.isLetterOrDigit(chH.charValue()) || chH.charValue() == '_')) || (chH3 != null && (Character.isLetterOrDigit(chH3.charValue()) || chH3.charValue() == '_'))) {
                        i = iL + 1;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public static String b(String str) {
        String lowerCase;
        String string;
        String string2;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
            lowerCase = null;
        } else {
            char[] charArray = " ·•‧・|-–—:".toCharArray();
            String strT0 = AbstractC5868ln2.t0(string, Arrays.copyOf(charArray, charArray.length));
            if (strT0 == null || (string2 = AbstractC5868ln2.s0(strT0).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string2.toLowerCase(Locale.ROOT);
            }
        }
        if (lowerCase == null || lowerCase.length() <= 0) {
            return null;
        }
        return lowerCase;
    }
}
