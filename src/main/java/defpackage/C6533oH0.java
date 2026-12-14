package defpackage;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: oH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6533oH0 {
    public static final List a = AbstractC6820pM.i("last", "pichhle", "pichle", "pichhla", "pichla", "previous", "gaye", "gaya");

    public static String a(long j, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(new Date(j));
        String strE = NK.e(j2, simpleDateFormat);
        return AbstractC2894ag3.b(str, strE) ? str : NK.g(str, " - ", strE);
    }

    public static final Calendar b(TimeZone timeZone, long j, int i) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(6, i);
        return calendar;
    }

    public static C5911ly1 c(long j, String str) {
        boolean z;
        C5911ly1 c5911ly1;
        C5911ly1 c5911ly2;
        TimeZone timeZone = TimeZone.getDefault();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (AbstractC5868ln2.x(lowerCase, "week", false) || AbstractC5868ln2.x(lowerCase, "hafte", false) || AbstractC5868ln2.x(lowerCase, "hafta", false)) {
            Calendar calendarB = b(timeZone, j, 0);
            calendarB.setFirstDayOfWeek(2);
            calendarB.set(7, 2);
            if (calendarB.getTimeInMillis() > j) {
                calendarB.add(6, -7);
            }
            if (z) {
                calendarB.add(6, -7);
            }
            c5911ly1 = new C5911ly1(Long.valueOf(calendarB.getTimeInMillis()), Long.valueOf(calendarB.getTimeInMillis() + 604799999));
        } else {
            if (!AbstractC5868ln2.x(lowerCase, "month", false) && !AbstractC5868ln2.x(lowerCase, "mahine", false) && !AbstractC5868ln2.x(lowerCase, "mahina", false)) {
                if (AbstractC5868ln2.x(lowerCase, "7 day", false) || AbstractC5868ln2.x(lowerCase, "saat din", false)) {
                    c5911ly2 = new C5911ly1(Long.valueOf(b(timeZone, j, -6).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                } else if (AbstractC5868ln2.x(lowerCase, "30 day", false) || AbstractC5868ln2.x(lowerCase, "tees din", false)) {
                    c5911ly2 = new C5911ly1(Long.valueOf(b(timeZone, j, -29).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                } else if (lowerCase.equals("kal") || AbstractC5868ln2.x(lowerCase, "yesterday", false)) {
                    c5911ly2 = new C5911ly1(Long.valueOf(b(timeZone, j, -1).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() - 1));
                } else {
                    if (!AbstractC5868ln2.x(lowerCase, "aaj", false) && !AbstractC5868ln2.x(lowerCase, "today", false)) {
                        return null;
                    }
                    c5911ly2 = new C5911ly1(Long.valueOf(b(timeZone, j, 0).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                }
                return c5911ly2;
            }
            Calendar calendarB2 = b(timeZone, j, 0);
            calendarB2.set(5, 1);
            if (z) {
                calendarB2.add(2, -1);
            }
            Calendar calendar = (Calendar) calendarB2.clone();
            calendar.add(2, 1);
            c5911ly1 = new C5911ly1(Long.valueOf(calendarB2.getTimeInMillis()), Long.valueOf(calendar.getTimeInMillis() - 1));
        }
        return c5911ly1;
    }

    public static C5911ly1 d(long j, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(j2 + 1);
        if (calendar.get(5) != 1 || calendar2.get(5) != 1 || calendar.get(11) != 0 || j2 - j <= 2332800000L) {
            return new C5911ly1(Long.valueOf(j - ((j2 - j) + 1)), Long.valueOf(j - 1));
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.add(2, -1);
        return new C5911ly1(Long.valueOf(calendar3.getTimeInMillis()), Long.valueOf(j - 1));
    }

    public static Hg3 e(EnumC8408vH0 enumC8408vH0, Double d, String str, long j, long j2, long j3) {
        if (enumC8408vH0 == null) {
            return new C6265nH0("metric");
        }
        if (d == null || d.doubleValue() < 0.0d || Double.isNaN(d.doubleValue())) {
            return new C6265nH0("value");
        }
        if (AbstractC8011tn2.o(str)) {
            return new C6265nH0("source");
        }
        if (j <= 0 || j2 <= 0) {
            return new C6265nH0("period");
        }
        if (j2 < j) {
            return new C6265nH0("period_order");
        }
        return j > j3 + 86400000 ? new C6265nH0("period_future") : C5997mH0.b;
    }
}
