package defpackage;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: eV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3911eV0 {
    public static final ZoneId a = ZoneId.of("Asia/Kolkata");
    public static final ZoneId b = ZoneId.of("America/New_York");
    public static final LocalTime c = LocalTime.of(9, 15);
    public static final LocalTime d = LocalTime.of(15, 30);
    public static final LocalTime e = LocalTime.of(9, 30);
    public static final LocalTime f = LocalTime.of(16, 0);
    public static final Set g = B52.i("^NSEI", "^BSESN", "^NSEBANK", "^CNXIT", "^NSMIDCP", "^NSEMDCP50", "^INDIAVIX");

    public static int a(String str, Long l, long j) {
        if (c(j, str)) {
            return (l == null || l.longValue() <= 0 || j - (l.longValue() * ((long) 1000)) <= 1800000) ? 1 : 3;
        }
        return 2;
    }

    public static boolean b(long j, ZoneId zoneId, LocalTime localTime, LocalTime localTime2) {
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zoneId);
        if (zonedDateTimeAtZone.getDayOfWeek() == DayOfWeek.SATURDAY || zonedDateTimeAtZone.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return false;
        }
        LocalTime localTime3 = zonedDateTimeAtZone.toLocalTime();
        return !localTime3.isBefore(localTime) && localTime3.isBefore(localTime2);
    }

    public static boolean c(long j, String str) {
        int iC = AbstractC0094Ax.C(e(str));
        if (iC == 0) {
            return b(j, a, c, d);
        }
        ZoneId zoneId = b;
        if (iC == 1) {
            return b(j, zoneId, e, f);
        }
        if (iC == 2) {
            return true;
        }
        if (iC != 3) {
            throw new C6288nN();
        }
        DayOfWeek dayOfWeek = Instant.ofEpochMilli(j).atZone(zoneId).getDayOfWeek();
        return (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) ? false : true;
    }

    public static String d(String str, Long l) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = e(str);
        if (iE == 3) {
            return "crypto — trades 24/7";
        }
        int iC = AbstractC0094Ax.C(a(str, l, jCurrentTimeMillis));
        String strE = AbstractC7055qD2.e(iE);
        if (iC == 0) {
            return strE.concat(" open");
        }
        if (iC == 1) {
            return strE.concat(" closed");
        }
        if (iC == 2) {
            return strE.concat(" shows no trading right now (holiday or feed problem) — this is the last close, not a live price");
        }
        throw new C6288nN();
    }

    public static int e(String str) {
        String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
        if (AbstractC5868ln2.y(upperCase, '-') && (AbstractC8011tn2.l(upperCase, "USD", false) || AbstractC8011tn2.l(upperCase, "INR", false) || AbstractC8011tn2.l(upperCase, "USDT", false))) {
            return 3;
        }
        if (AbstractC8011tn2.l(upperCase, "=X", false)) {
            return 4;
        }
        return (AbstractC8011tn2.l(upperCase, ".NS", false) || AbstractC8011tn2.l(upperCase, ".BO", false) || g.contains(upperCase)) ? 1 : 2;
    }

    public static boolean f(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return e(str) == 3 || c(jCurrentTimeMillis, str) || c(jCurrentTimeMillis + 600000, str) || c(jCurrentTimeMillis - 600000, str);
    }
}
