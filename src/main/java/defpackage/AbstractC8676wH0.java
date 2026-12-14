package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: wH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8676wH0 {
    public static final List a = AbstractC6820pM.i("rs.", "rs", "inr", "₹", "$");
    public static final List b = AbstractC6820pM.i("rupees", "rupaye", "rupay", "rs.", "rs", "inr");
    public static final List c = AbstractC6820pM.i(new C5911ly1("crores", Double.valueOf(1.0E7d)), new C5911ly1("crore", Double.valueOf(1.0E7d)), new C5911ly1("cr", Double.valueOf(1.0E7d)), new C5911ly1("lakhs", Double.valueOf(100000.0d)), new C5911ly1("lakh", Double.valueOf(100000.0d)), new C5911ly1("lacs", Double.valueOf(100000.0d)), new C5911ly1("lac", Double.valueOf(100000.0d)), new C5911ly1("million", Double.valueOf(1000000.0d)), new C5911ly1("mn", Double.valueOf(1000000.0d)), new C5911ly1("thousand", Double.valueOf(1000.0d)), new C5911ly1("hazaar", Double.valueOf(1000.0d)), new C5911ly1("k", Double.valueOf(1000.0d)));

    public static Double a(String str) {
        int i;
        double dDoubleValue;
        Double dI;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC8011tn2.u(lowerCase, str2, false)) {
                lowerCase = AbstractC5868ln2.s0(AbstractC5868ln2.X(str2, lowerCase)).toString();
                break;
            }
        }
        for (String str3 : b) {
            if (AbstractC8011tn2.l(lowerCase, str3, false)) {
                lowerCase = AbstractC5868ln2.s0(AbstractC5868ln2.B(str3.length(), lowerCase)).toString();
                break;
            }
        }
        Iterator it2 = c.iterator();
        while (true) {
            if (!it2.hasNext()) {
                dDoubleValue = 1.0d;
                break;
            }
            C5911ly1 c5911ly1 = (C5911ly1) it2.next();
            String str4 = (String) c5911ly1.O;
            dDoubleValue = ((Number) c5911ly1.P).doubleValue();
            if (AbstractC8011tn2.l(lowerCase, str4, false)) {
                lowerCase = AbstractC5868ln2.s0(AbstractC5868ln2.B(str4.length(), lowerCase)).toString();
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        int i2 = 0;
        for (i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            } else if (cCharAt == ',') {
                continue;
            } else {
                if (cCharAt != '.' || (i2 = i2 + 1) > 1) {
                    return null;
                }
                sb.append('.');
            }
        }
        if (sb.length() == 0 || AbstractC2894ag3.b(sb.toString(), ".") || (dI = AbstractC7475rn2.i(sb.toString())) == null) {
            return null;
        }
        double dDoubleValue2 = dI.doubleValue() * dDoubleValue;
        if (Double.isNaN(dDoubleValue2) || Double.isInfinite(dDoubleValue2) || dDoubleValue2 < 0.0d) {
            return null;
        }
        return Double.valueOf(dDoubleValue2);
    }
}
