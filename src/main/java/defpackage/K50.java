package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class K50 {
    public static final List a = AbstractC6820pM.i("emotion recognition", "predicted emotion", "detected emotion", "expression");
    public static final List b = Collections.singletonList("tone");

    public static Integer a(String str, int i, String str2) {
        if (!str.startsWith(str2, i)) {
            return null;
        }
        int length = str2.length() + i;
        while (length < str.length() && str.charAt(length) == ' ') {
            length++;
        }
        if (length >= str.length() || str.charAt(length) != ':') {
            return null;
        }
        return Integer.valueOf(length + 1);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0158 A[PHI: r9
  0x0158: PHI (r9v3 java.lang.Integer) = (r9v2 java.lang.Integer), (r9v6 java.lang.Integer) binds: [B:57:0x0111, B:68:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    public static String b(String str) {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numA;
        int iK;
        if (AbstractC5868ln2.x(str, "<br", true)) {
            str = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "<br />", " ", true), "<br/>", " ", true), "<br>", " ", true);
        }
        if (AbstractC5868ln2.x(str, "<ctrl", false)) {
            StringBuilder sb = new StringBuilder(str.length());
            int iE = 0;
            while (iE < str.length()) {
                if (str.startsWith("<ctrl", iE) && (iK = AbstractC5868ln2.K(str, '>', iE, false, 4)) > 0) {
                    Iterable iterableO = AbstractC9316yf3.o(iE + 5, iK);
                    if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                        YB0 it = iterableO.iterator();
                        while (true) {
                            if (it.Q) {
                                if (!Character.isDigit(str.charAt(it.a()))) {
                                }
                            }
                        }
                    }
                    sb.append(' ');
                    iE = iK + 1;
                }
                iE = AbstractC3708dj.e(str, iE, sb, iE, 1);
            }
            str = sb.toString();
        }
        while (true) {
            String string = AbstractC5868ln2.w0(AbstractC5868ln2.x0(AbstractC5868ln2.w0(str).toString(), '_', '*')).toString();
            String lowerCase = string.toLowerCase(Locale.ROOT);
            if (!AbstractC8011tn2.u(lowerCase, "[emotion_model]", false)) {
                boolean zF0 = AbstractC5868ln2.f0(string, '[');
                if (zF0) {
                    i = 1;
                    while (i < string.length() && string.charAt(i) == ' ') {
                        i++;
                    }
                } else {
                    i = 0;
                }
                if (lowerCase.startsWith("predicting response", i)) {
                    numValueOf2 = Integer.valueOf(c(string, i + 19, true));
                } else {
                    Iterator it2 = a.iterator();
                    do {
                        if (!it2.hasNext()) {
                            numValueOf = null;
                            break;
                        }
                        Integer numA2 = a(lowerCase, i, (String) it2.next());
                        numValueOf = numA2 != null ? Integer.valueOf(c(string, numA2.intValue(), false)) : null;
                    } while (numValueOf == null);
                    if (numValueOf == null) {
                        Iterator it3 = b.iterator();
                        do {
                            if (!it3.hasNext()) {
                                numValueOf = null;
                                break;
                            }
                            Integer numA3 = a(lowerCase, i, (String) it3.next());
                            numValueOf = numA3 != null ? Integer.valueOf(c(string, numA3.intValue(), true)) : null;
                        } while (numValueOf == null);
                        if (numValueOf == null) {
                            numValueOf2 = (!zF0 || (numA = a(lowerCase, i, "emotion")) == null) ? null : Integer.valueOf(c(string, numA.intValue(), false));
                        } else {
                            numValueOf2 = numValueOf;
                        }
                    } else {
                        numValueOf2 = numValueOf;
                    }
                }
                if (numValueOf2 != null) {
                    int iIntValue = numValueOf2.intValue();
                    if (iIntValue < 0) {
                        return "";
                    }
                    if (zF0) {
                        while (iIntValue < string.length() && string.charAt(iIntValue) == ' ') {
                            iIntValue++;
                        }
                        if (iIntValue >= string.length()) {
                            return "";
                        }
                        if (string.charAt(iIntValue) == ']') {
                            iIntValue++;
                        }
                    }
                    str = string.substring(iIntValue);
                }
                return AbstractC5868ln2.w0(AbstractC5868ln2.x0(string, '_', '*', '.', ',')).toString();
            }
            int iC = c(string, 15, false);
            if (iC < 0) {
                return "";
            }
            str = string.substring(iC);
        }
    }

    public static int c(String str, int i, boolean z) {
        char cCharAt;
        char cCharAt2;
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        int i2 = (i >= str.length() || 'A' > (cCharAt2 = str.charAt(i)) || cCharAt2 >= '[') ? i : i + 1;
        while (i2 < str.length() && (('a' <= (cCharAt = str.charAt(i2)) && cCharAt < '{') || (z && (str.charAt(i2) == ' ' || str.charAt(i2) == '-')))) {
            i2++;
        }
        if (i2 >= str.length()) {
            return -1;
        }
        if (i2 != i || str.charAt(i2) == '.' || str.charAt(i2) == ',') {
            return (str.charAt(i2) == '.' || str.charAt(i2) == ',') ? i2 + 1 : i2;
        }
        return i2;
    }
}
