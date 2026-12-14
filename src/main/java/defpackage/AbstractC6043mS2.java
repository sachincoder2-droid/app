package defpackage;

import java.net.URI;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: mS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6043mS2 {
    public static final Set a = B52.i("true", "yes", "haan", "han", "ha", "on", "check", "checked", "tick", "select", "1", "y", "agree");
    public static final Set b = B52.i("false", "no", "nahi", "nahin", "na", "off", "uncheck", "unchecked", "untick", "unselect", "0", "n");
    public static final LQ1 c = new LQ1("\\s+");
    public static final LQ1 d = new LQ1("^[a-z][a-z0-9+.-]*:");
    public static final LQ1 e = new LQ1("^[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+(:[0-9]+)?([/?#].*)?$");
    public static final LQ1 f = new LQ1("^#?\\s*([0-9]+)\\s*[:=]\\s*(.*)$");

    public static String a(String str) {
        Object nu1;
        try {
            nu1 = new URI(AbstractC5868ln2.s0(str).toString()).getHost();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String strL0 = (String) nu1;
        if (strL0 == null) {
            String strI0 = AbstractC5868ln2.i0(AbstractC5868ln2.s0(str).toString(), "://", "");
            String strL1 = AbstractC5868ln2.l0(strI0, '/', strI0);
            String strL2 = AbstractC5868ln2.l0(strL1, '?', strL1);
            String strL3 = AbstractC5868ln2.l0(strL2, '#', strL2);
            String strJ0 = AbstractC5868ln2.j0(strL3, '@', strL3);
            strL0 = AbstractC5868ln2.l0(strJ0, ':', strJ0);
        }
        return AbstractC5868ln2.X("www.", strL0.toLowerCase(Locale.ROOT));
    }

    public static String b(String str) {
        return c.g(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static Integer c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            if (((Number) obj).intValue() <= 0) {
                obj = null;
            }
            return (Integer) obj;
        }
        boolean z = obj instanceof Long;
        if (z) {
            Number number = (Number) obj;
            int iLongValue = (int) number.longValue();
            Integer numValueOf = Integer.valueOf(iLongValue);
            if (iLongValue <= 0) {
                return null;
            }
            long j = iLongValue;
            if (z && j == number.longValue()) {
                return numValueOf;
            }
            return null;
        }
        if (!(obj instanceof Number)) {
            Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(AbstractC5868ln2.X("#", AbstractC5868ln2.s0(String.valueOf(obj)).toString())).toString());
            if (numJ == null || numJ.intValue() <= 0) {
                return null;
            }
            return numJ;
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue <= 0.0d || dDoubleValue != Math.floor(dDoubleValue) || dDoubleValue >= 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) dDoubleValue);
    }

    public static String d(C4973iS2 c4973iS2) {
        String strP0 = AbstractC5868ln2.p0(60, AbstractC6552oM.Q(AbstractC6642og3.j(c4973iS2.a()), " ", null, null, null, 62));
        String lowerCase = c4973iS2.h.toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        sb.append(c4973iS2.b);
        sb.append("|");
        AbstractC0707Gu0.p(sb, c4973iS2.c, "|", strP0, "|");
        sb.append(lowerCase);
        return sb.toString();
    }

    public static AbstractC3429cg3 e(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return new C5507kS2("khaali");
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        if (AbstractC8011tn2.u(lowerCase, "http://", false) || AbstractC8011tn2.u(lowerCase, "https://", false)) {
            return a(string).length() == 0 ? new C5507kS2("address samajh nahi aaya") : new C5775lS2(string, false);
        }
        int i = 0;
        while (true) {
            if (i >= string.length()) {
                if (!e.e(string)) {
                    break;
                }
                return new C5775lS2("https://".concat(string), false);
            }
            if (Qg3.j(string.charAt(i))) {
                break;
            }
            i++;
        }
        return d.a(lowerCase) ? new C5507kS2("sirf http/https website khulti hai") : new C5775lS2(AbstractC1329Mu.h("https://www.google.com/search?q=", URLEncoder.encode(string, "UTF-8")), true);
    }

    public static String f(C4973iS2 c4973iS2, String str) {
        String str2 = c4973iS2.c;
        if (!AbstractC2894ag3.b(str2, "number")) {
            if (AbstractC2894ag3.b(str2, "email")) {
                return AbstractC8011tn2.r(AbstractC5868ln2.s0(str).toString(), " ", "", false);
            }
            return AbstractC2894ag3.b(c4973iS2.b, "input") ? AbstractC5868ln2.s0(str).toString().replace('\n', ' ').replace('\r', ' ') : AbstractC5868ln2.s0(str).toString();
        }
        String string = AbstractC5868ln2.s0(str).toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (Character.isDigit(cCharAt) || cCharAt == '.' || cCharAt == '-') {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
