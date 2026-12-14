package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: og3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6642og3 {
    public static boolean a(String str, Collection collection) {
        Object next;
        Iterator it = collection.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e(str, (String) next));
        return ((String) next) != null;
    }

    public static DA b(long j, C7639sQ c7639sQ) {
        long jB = BM.b(j, c7639sQ);
        long j2 = C8427vM.h;
        long jB2 = C8427vM.b(0.38f, jB);
        DA daD = d((AM) c7639sQ.l(BM.a));
        long j3 = j != 16 ? j : daD.a;
        if (jB == 16) {
            jB = daD.b;
        }
        long j4 = jB;
        if (j2 == 16) {
            j2 = daD.c;
        }
        long j5 = j2;
        if (jB2 == 16) {
            jB2 = daD.d;
        }
        return new DA(j3, j4, j5, jB2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[ORIG_RETURN, RETURN] */
    public static String c(String str) {
        switch (str) {
            case "carrom":
                return "carrom";
            case "snakes":
                return "saanp-seedhi";
            case "ludo":
                return "Ludo";
            case "chess":
                return "chess";
            default:
                return "game";
        }
    }

    public static DA d(AM am) {
        DA da = am.N;
        if (da != null) {
            return da;
        }
        float f = AbstractC7695sd0.a;
        DA da2 = new DA(BM.c(am, 39), BM.a(am, BM.c(am, 39)), Qh3.g(C8427vM.b(AbstractC7695sd0.e, BM.c(am, AbstractC7695sd0.c)), BM.c(am, 39)), C8427vM.b(0.38f, BM.a(am, BM.c(am, 39))));
        am.N = da2;
        return da2;
    }

    public static boolean e(String str, String str2) {
        List listJ = j(str2);
        if (listJ.isEmpty()) {
            return false;
        }
        return AbstractC6494o8.q(" ", AbstractC6552oM.Q(listJ, " ", null, null, null, 62), " ", str, false);
    }

    public static String f(String str, String str2) {
        return AbstractC7055qD2.k(AbstractC5040ih3.c(str), " (", c(str2), ")");
    }

    public static String g(String str) {
        return AbstractC6079mb1.e(" ", AbstractC6552oM.Q(j(str), " ", null, null, null, 62), " ");
    }

    public static boolean h(String str, Collection collection) {
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            List listJ = j((String) it.next());
            if (!listJ.isEmpty()) {
                if (AbstractC8011tn2.u(str, " " + AbstractC6552oM.Q(listJ, " ", null, null, null, 62) + " ", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public static String i(String str, String str2, boolean z) {
        String str3;
        String strC = AbstractC5040ih3.c(str2);
        String strC2 = c(str);
        if (!z) {
            StringBuilder sbC = AbstractC2868ab2.c(AbstractC6079mb1.e("[SYSTEM EVENT - dost ke saath ", c(str), "]"), " ", strC, " ne ", strC2);
            sbC.append(" ka invite mana kar diya ya wo time pe nahi aaye. Koi tool mat chalao.");
            return sbC.toString();
        }
        String strE = AbstractC6079mb1.e("[SYSTEM EVENT - dost ke saath ", c(str), "]");
        switch (str) {
            case "carrom":
                str3 = "Boss safed goti se hain ya kaali, aur break kiska, ye board pe dikhega.";
                break;
            case "snakes":
                str3 = "Boss ki goti ka rang aur pehle kaun phenkega, ye board pe dikhega.";
                break;
            case "ludo":
                str3 = "Boss ka rang (laal, hara, peela ya neela) aur pehli baari kiski, ye board pe dikhega.";
                break;
            case "chess":
                str3 = "Boss safed hain ya kaale, ye board pe dikhega.";
                break;
            default:
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
        }
        return AbstractC1329Mu.i(" ka invite accept kar liya, board khul raha hai. ", str3, " Koi tool mat chalao.", AbstractC2868ab2.c(strE, " ", strC, " ne ", strC2));
    }

    public static List j(String str) {
        int type;
        if (str == null || str.length() == 0) {
            return Q50.O;
        }
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (i > 0) {
                char cCharAt2 = str.charAt(i - 1);
                Character chH = AbstractC5868ln2.H(i + 1, str);
                boolean z = Character.isLowerCase(cCharAt2) && Character.isUpperCase(cCharAt);
                boolean z2 = Character.isUpperCase(cCharAt2) && Character.isUpperCase(cCharAt) && chH != null && Character.isLowerCase(chH.charValue());
                if (z || z2) {
                    sb.append(' ');
                }
            }
            sb.append(cCharAt);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        int length2 = lowerCase.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char cCharAt3 = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt3) || (type = Character.getType(cCharAt3)) == 6 || type == 8 || type == 7) {
                sb2.append(cCharAt3);
            } else if (sb2.length() > 0) {
                AbstractC3708dj.q(sb2, arrayList, 0);
            }
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        return arrayList;
    }
}
