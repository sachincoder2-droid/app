package defpackage;

import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: ai2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2903ai2 {
    public static final LQ1 a = new LQ1("(\\d{1,2})(?::(\\d{2}))?");
    public static final List b = AbstractC6820pM.i("baje", "baja", "bje", "baj");
    public static final List c = AbstractC6820pM.i("din", "day", "days", "hafta", "hafte", "week", "weeks", "mahina", "mahine", "month", "months", "saal", "year", "years", "ghanta", "ghante", "ghanton", "hour", "hours");

    public static int a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return (int) (calendar.getTimeInMillis() / 86400000);
    }

    public static final boolean b(String str, String str2) {
        if (AbstractC8011tn2.u(str, str2, false)) {
            return str.length() == str2.length() || !Character.isLetterOrDigit(str.charAt(str2.length()));
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        int iL = AbstractC5868ln2.L(str, str2, 0, false, 6);
        while (iL >= 0) {
            boolean z = iL == 0 || !Character.isLetter(str.charAt(iL + (-1)));
            boolean z2 = str2.length() + iL >= str.length() || !Character.isLetter(str.charAt(str2.length() + iL));
            if (z && z2) {
                return true;
            }
            iL = AbstractC5868ln2.L(str, str2, iL + 1, false, 4);
        }
        return false;
    }

    public static long d(C2632Zh2 c2632Zh2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, c2632Zh2.a);
        calendar.set(12, c2632Zh2.b);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= jCurrentTimeMillis) {
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    public static Long e(long j, int i, String str) {
        Object next;
        Object next2;
        C5911ly1 c5911ly1;
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        TimeZone timeZone = TimeZone.getDefault();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        boolean z = AbstractC5868ln2.x(lowerCase, "kal", false) || AbstractC5868ln2.x(lowerCase, "tomorrow", false);
        List listN = Z42.n(LQ1.c(a, lowerCase));
        if (listN.isEmpty()) {
            c5911ly1 = null;
        } else {
            Iterator it = listN.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String string = AbstractC5868ln2.w0(lowerCase.substring(((C6869pY0) next).b().P + 1)).toString();
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (b(string, (String) it2.next())) {
                            break loop0;
                        }
                    }
                }
            }
            C6869pY0 c6869pY0 = (C6869pY0) next;
            Iterator it3 = listN.iterator();
            loop2: while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                String string2 = AbstractC5868ln2.w0(lowerCase.substring(((C6869pY0) next2).b().P + 1)).toString();
                List list2 = c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it4 = list2.iterator();
                    do {
                        if (!it4.hasNext()) {
                            break loop2;
                        }
                    } while (!b(string2, (String) it4.next()));
                } else {
                    break;
                }
            }
            C6869pY0 c6869pY1 = (C6869pY0) next2;
            if (c6869pY0 == null) {
                c6869pY0 = c6869pY1 == null ? (C6869pY0) AbstractC6552oM.I(listN) : c6869pY1;
            }
            Integer numJ = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0.a()).get(1));
            if (numJ != null) {
                Integer numJ2 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0.a()).get(2));
                c5911ly1 = new C5911ly1(numJ, Integer.valueOf(numJ2 != null ? numJ2.intValue() : 0));
            } else {
                c5911ly1 = null;
            }
        }
        if (c5911ly1 == null) {
            return null;
        }
        int iIntValue = ((Number) c5911ly1.O).intValue();
        int iIntValue2 = ((Number) c5911ly1.P).intValue();
        boolean z2 = c(lowerCase, "dopahar") || c(lowerCase, "dopeher") || AbstractC5868ln2.x(lowerCase, "afternoon", false) || AbstractC5868ln2.x(lowerCase, "noon", false);
        boolean z3 = c(lowerCase, "raat") || AbstractC5868ln2.x(lowerCase, "night", false) || AbstractC5868ln2.x(lowerCase, "midnight", false);
        boolean z4 = c(lowerCase, "shaam") || c(lowerCase, "sham") || AbstractC5868ln2.x(lowerCase, "evening", false);
        boolean z5 = c(lowerCase, "subah") || AbstractC5868ln2.x(lowerCase, "morning", false) || c(lowerCase, "am");
        boolean zC = c(lowerCase, "pm");
        if ((z2 || z4 || z3 || zC) && 1 <= iIntValue && iIntValue < 12) {
            iIntValue += 12;
        }
        if ((z3 || z5) && iIntValue == 12) {
            iIntValue = 0;
        }
        if (iIntValue < 0 || iIntValue >= 24 || iIntValue2 < 0 || iIntValue2 >= 60) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, iIntValue);
        calendar.set(12, iIntValue2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (z || calendar.getTimeInMillis() <= j) {
            calendar.add(6, 1);
        }
        return Long.valueOf(calendar.getTimeInMillis());
    }
}
