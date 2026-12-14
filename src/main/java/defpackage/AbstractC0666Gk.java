package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0666Gk {
    public static final Set a = B52.i('\"', '\'', 8220, 8221);
    public static final List b = AbstractC6820pM.i("otp", "one time password", "one-time password", "do not share", "kisi ko share", "cvv", "verification code", "security code", "login code", "passcode", "मत बताना", "ओटीपी");
    public static final List c = AbstractC6820pM.i("code", "verify", "verification", "password", "pin", "bank", "upi", "debited", "credited", "transaction", "txn", "expires", "valid for");
    public static final List d = AbstractC6820pM.i("(auto-reply)", "(auto reply)", "(autoreply)", "[auto-reply]", "auto-reply:", "automatic reply", "automated reply", "this is an automated message");
    public static final Set e = B52.i('-', 8211, 8212, '~', '*', '_');
    public static final List f = AbstractC6820pM.i("maya", "auto-reply", "auto reply", "(auto");
    public static final Set g = B52.i("(auto-reply)", "(auto reply)", "auto-reply", "maya (auto-reply)");
    public static final List h = AbstractC6820pM.i("as an ai", "as a language model", "i'm an ai", "i am an ai", "i cannot fulfill", "i can't assist", "i cannot assist", "i'm sorry, but i can", "i am unable to");

    public static boolean a(String str, String str2) {
        ArrayList arrayListI = i(str);
        if (arrayListI.isEmpty()) {
            return false;
        }
        Set setT0 = AbstractC6552oM.t0(i(str2));
        if (!arrayListI.isEmpty()) {
            Iterator it = arrayListI.iterator();
            while (it.hasNext()) {
                if (!setT0.contains((String) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String b(String str, int i, boolean z) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        if (AbstractC8011tn2.u(string, "```", false)) {
            string = AbstractC5868ln2.s0(AbstractC5868ln2.o0(AbstractC5868ln2.h0(AbstractC5868ln2.X("```", string), '\n', ""), "```")).toString();
        }
        List listS = AbstractC5868ln2.S(string);
        if (z && listS.size() > 1) {
            String string2 = AbstractC5868ln2.s0((String) AbstractC6552oM.I(listS)).toString();
            if (AbstractC8011tn2.l(string2, ":", false) && string2.length() <= 60) {
                string = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(listS, 1), "\n", null, null, null, 62)).toString();
            }
        }
        String string3 = AbstractC5868ln2.s0(string).toString();
        if (string3.length() > 1) {
            Character chValueOf = Character.valueOf(AbstractC5868ln2.E(string3));
            Set set = a;
            if (set.contains(chValueOf) && set.contains(Character.valueOf(AbstractC5868ln2.N(string3)))) {
                string3 = AbstractC5868ln2.s0(string3.substring(1, string3.length() - 1)).toString();
            }
        }
        String string4 = AbstractC5868ln2.s0(Pattern.compile("\n{3,}").matcher(string3).replaceAll("\n\n")).toString();
        if (string4.length() == 0 || d(string4)) {
            return null;
        }
        if (string4.length() <= i) {
            return string4;
        }
        String strP0 = AbstractC5868ln2.p0(i, string4);
        int iP = AbstractC5868ln2.P(strP0, ' ', 0, 6);
        if (iP > i / 2) {
            strP0 = strP0.substring(0, iP);
        }
        return AbstractC3708dj.j(AbstractC5868ln2.u0(strP0).toString(), "…");
    }

    public static boolean c(String str) {
        ND nd;
        int iP;
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.l(string, ")", false) && (iP = AbstractC5868ln2.P(string, '(', 0, 6)) > 0 && AbstractC5868ln2.x(string.substring(iP).toLowerCase(Locale.ROOT), "message", false)) {
            string = AbstractC5868ln2.s0(string.substring(0, iP)).toString();
        }
        int length = string.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            if ('0' <= cCharAt && cCharAt < ':') {
                i++;
            } else if (cCharAt == '+') {
                if (i > 0) {
                    return false;
                }
            } else if (cCharAt != '-' && cCharAt != '(' && cCharAt != ')' && cCharAt != '.' && !Character.isSpaceChar(cCharAt) && !Character.isWhitespace(cCharAt)) {
                C7191qj1 c7191qj1 = ND.O;
                int type = Character.getType(cCharAt);
                c7191qj1.getClass();
                if (new ZB0(0, 16, 1).e(type)) {
                    nd = (ND) ND.R.get(type);
                } else {
                    if (!new ZB0(18, 30, 1).e(type)) {
                        throw new IllegalArgumentException(AbstractC1329Mu.g("Category #", type, " is not defined."));
                    }
                    nd = (ND) ND.R.get(type - 1);
                }
                if (nd != ND.P) {
                    return false;
                }
            }
        }
        return 7 <= i && i < 16;
    }

    public static boolean d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        List list = h;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str, boolean z) {
        String strG = g(str);
        if (strG.length() == 0) {
            return false;
        }
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strG, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (!z) {
            return false;
        }
        int i = 0;
        while (i < strG.length()) {
            if (Character.isDigit(strG.charAt(i))) {
                int i2 = i;
                while (i2 < strG.length() && Character.isDigit(strG.charAt(i2))) {
                    i2++;
                }
                int i3 = i2 - i;
                boolean z2 = i == 0 || !Character.isLetterOrDigit(strG.charAt(i + (-1)));
                boolean z3 = i2 == strG.length() || !Character.isLetterOrDigit(strG.charAt(i2));
                if (4 <= i3 && i3 < 9 && z2 && z3) {
                    List list2 = c;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        return false;
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5868ln2.x(strG, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                    return false;
                }
                i = i2;
            } else {
                i++;
            }
        }
        return false;
    }

    public static boolean f(String str, String str2) {
        if (AbstractC5868ln2.x(str, " @ ", false) || AbstractC5868ln2.x(str, ": ", false)) {
            return true;
        }
        String strL0 = AbstractC5868ln2.l0(str2, ':', "");
        return strL0.length() > 0 && strL0.length() <= 30 && !AbstractC5868ln2.y(strL0, '\n') && str2.length() > strL0.length() + 1;
    }

    public static String g(String str) {
        return AbstractC2951au1.g("\\s+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static String h(String str) {
        CharSequence charSequenceSubSequence;
        String string = AbstractC5868ln2.s0(str).toString();
        while (true) {
            Locale locale = Locale.ROOT;
            boolean z = false;
            int iL = AbstractC5868ln2.L(string.toLowerCase(locale), "- Maya (auto-reply)".toLowerCase(locale), 0, false, 6);
            String string2 = iL >= 0 ? AbstractC5868ln2.s0(string.substring(0, iL).concat(string.substring(iL + 19))).toString() : string;
            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.j0(string2, '\n', string2)).toString();
            Character chF = AbstractC5868ln2.F(string3);
            Set set = e;
            boolean z2 = chF != null && set.contains(chF);
            int length = string3.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                char cCharAt = string3.charAt(i);
                if (!set.contains(Character.valueOf(cCharAt)) && cCharAt != ' ') {
                    charSequenceSubSequence = string3.subSequence(i, string3.length());
                    break;
                }
                i++;
            }
            String lowerCase = charSequenceSubSequence.toString().toLowerCase(Locale.ROOT);
            List<String> list = f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    if (AbstractC8011tn2.u(lowerCase, str2, false) && (lowerCase.length() == str2.length() || !Character.isLetter(lowerCase.charAt(str2.length())))) {
                        z = true;
                        break;
                    }
                }
            }
            if (string3.length() <= 48 && ((z2 && z) || g.contains(lowerCase))) {
                string2 = AbstractC5868ln2.y(string2, '\n') ? AbstractC5868ln2.s0(AbstractC5868ln2.n0(string2, '\n', string2)).toString() : "";
            }
            if (AbstractC2894ag3.b(string2, string)) {
                return AbstractC5868ln2.s0(Pattern.compile("\n{3,}").matcher(string2).replaceAll("\n\n")).toString();
            }
            string = string2;
        }
    }

    public static ArrayList i(String str) {
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{Nd}]+", 0, g(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
