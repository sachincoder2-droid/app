package defpackage;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: kZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5534kZ1 {
    public static final Map a;
    public static final Set b;
    public static final List c;

    static {
        DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
        C5911ly1 c5911ly1 = new C5911ly1("monday", dayOfWeek);
        C5911ly1 c5911ly2 = new C5911ly1("somvar", dayOfWeek);
        C5911ly1 c5911ly3 = new C5911ly1("somwar", dayOfWeek);
        DayOfWeek dayOfWeek2 = DayOfWeek.TUESDAY;
        C5911ly1 c5911ly4 = new C5911ly1("tuesday", dayOfWeek2);
        C5911ly1 c5911ly5 = new C5911ly1("mangalvar", dayOfWeek2);
        C5911ly1 c5911ly6 = new C5911ly1("mangalwar", dayOfWeek2);
        DayOfWeek dayOfWeek3 = DayOfWeek.WEDNESDAY;
        C5911ly1 c5911ly7 = new C5911ly1("wednesday", dayOfWeek3);
        C5911ly1 c5911ly8 = new C5911ly1("budhvar", dayOfWeek3);
        C5911ly1 c5911ly9 = new C5911ly1("budhwar", dayOfWeek3);
        DayOfWeek dayOfWeek4 = DayOfWeek.THURSDAY;
        C5911ly1 c5911ly10 = new C5911ly1("thursday", dayOfWeek4);
        C5911ly1 c5911ly11 = new C5911ly1("guruvar", dayOfWeek4);
        C5911ly1 c5911ly12 = new C5911ly1("guruwar", dayOfWeek4);
        DayOfWeek dayOfWeek5 = DayOfWeek.FRIDAY;
        C5911ly1 c5911ly13 = new C5911ly1("friday", dayOfWeek5);
        C5911ly1 c5911ly14 = new C5911ly1("shukravar", dayOfWeek5);
        C5911ly1 c5911ly15 = new C5911ly1("shukrawar", dayOfWeek5);
        DayOfWeek dayOfWeek6 = DayOfWeek.SATURDAY;
        C5911ly1 c5911ly16 = new C5911ly1("saturday", dayOfWeek6);
        C5911ly1 c5911ly17 = new C5911ly1("shanivar", dayOfWeek6);
        C5911ly1 c5911ly18 = new C5911ly1("shaniwar", dayOfWeek6);
        DayOfWeek dayOfWeek7 = DayOfWeek.SUNDAY;
        a = PU0.g(c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, c5911ly8, c5911ly9, c5911ly10, c5911ly11, c5911ly12, c5911ly13, c5911ly14, c5911ly15, c5911ly16, c5911ly17, c5911ly18, new C5911ly1("sunday", dayOfWeek7), new C5911ly1("ravivar", dayOfWeek7), new C5911ly1("raviwar", dayOfWeek7));
        b = B52.i("find_tool", "run_tool", "get_current_time", "list_scheduled_tasks", "list_reminders", "get_lock_state", "read_screen_text", "read_screen_elements", "wait");
        c = AbstractC6820pM.i("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec");
    }

    public static Long a(long j, long j2, long j3) {
        if (j2 <= 0) {
            return null;
        }
        long j4 = j2 * 60000;
        return j > j3 ? Long.valueOf(j) : Long.valueOf(((((j3 - j) / j4) + 1) * j4) + j);
    }

    public static Long b(C7409rZ1 c7409rZ1, long j, ZoneId zoneId) {
        if (!c7409rZ1.b()) {
            return null;
        }
        C6606oZ1 c6606oZ1C = c7409rZ1.c();
        if (c6606oZ1C != null) {
            long j2 = c7409rZ1.e;
            if (j2 < 1440) {
                C3208br2 c3208br2 = C6874pZ1.a;
                return Long.valueOf(C6874pZ1.e(c6606oZ1C, j2, j, zoneId));
            }
        }
        return a(c7409rZ1.d, c7409rZ1.e, j);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a2 A[PHI: r4
  0x00a2: PHI (r4v12 int) = (r4v10 int), (r4v10 int), (r4v9 int) binds: [B:33:0x00af, B:34:0x00b1, B:24:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    public static LocalTime c(String str) {
        boolean z;
        boolean z2;
        Integer numJ;
        int iIntValue;
        int i;
        String strReplace = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT).replace('.', ':');
        if (AbstractC8011tn2.l(strReplace, "pm", false)) {
            strReplace = AbstractC5868ln2.s0(AbstractC5868ln2.Z(strReplace, "pm")).toString();
            z = true;
            z2 = false;
        } else if (AbstractC8011tn2.l(strReplace, "am", false)) {
            strReplace = AbstractC5868ln2.s0(AbstractC5868ln2.Z(strReplace, "am")).toString();
            z2 = true;
            z = false;
        } else {
            z = false;
            z2 = false;
        }
        List listD0 = AbstractC5868ln2.d0(strReplace, new char[]{':'}, 0, 6);
        if (!listD0.isEmpty() && listD0.size() <= 2 && (numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) listD0.get(0)).toString())) != null) {
            int iIntValue2 = numJ.intValue();
            if (listD0.size() == 2) {
                Integer numJ2 = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) listD0.get(1)).toString());
                if (numJ2 == null) {
                    return null;
                }
                iIntValue = numJ2.intValue();
            } else {
                iIntValue = 0;
            }
            if (!z && !z2) {
                if (i >= 0) {
                    return LocalTime.of(i, iIntValue);
                }
            } else if (1 <= iIntValue2 && iIntValue2 < 13) {
                if (z && iIntValue2 != 12) {
                    iIntValue2 += 12;
                }
                i = (z2 && iIntValue2 == 12) ? 0 : iIntValue2;
                if (i >= 0 && i < 24 && iIntValue >= 0 && iIntValue < 60) {
                    return LocalTime.of(i, iIntValue);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static AbstractC6647oh3 d(String str) {
        String strSubstring;
        long jLongValue;
        int i;
        String string;
        Long l = null;
        String lowerCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
        if (lowerCase == null) {
            lowerCase = "";
        }
        String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.X("har ", AbstractC5868ln2.X("every ", lowerCase))).toString();
        int length = string2.length();
        C3928eZ1 c3928eZ1 = C3928eZ1.a;
        if (length == 0 || string2.equals("none") || string2.equals("once") || string2.equals("0") || string2.equals("no")) {
            return c3928eZ1;
        }
        switch (string2.hashCode()) {
            case -1247119429:
                if (string2.equals("ghanta")) {
                    l = 60L;
                }
                break;
            case -1247119425:
                if (string2.equals("ghante")) {
                    l = 60L;
                }
                break;
            case -1211426191:
                if (string2.equals("hourly")) {
                    l = 60L;
                }
                break;
            case -925002025:
                if (string2.equals("rozana")) {
                    l = 1440L;
                }
                break;
            case -791707519:
                if (string2.equals("weekly")) {
                    l = 10080L;
                }
                break;
            case 99228:
                if (string2.equals("day")) {
                    l = 1440L;
                }
                break;
            case 99465:
                if (string2.equals("din")) {
                    l = 1440L;
                }
                break;
            case 113117:
                if (string2.equals("roz")) {
                    l = 1440L;
                }
                break;
            case 3208676:
                if (string2.equals("hour")) {
                    l = 60L;
                }
                break;
            case 3645428:
                if (string2.equals("week")) {
                    l = 10080L;
                }
                break;
            case 95346201:
                if (string2.equals("daily")) {
                    l = 1440L;
                }
                break;
            case 99037626:
                if (string2.equals("hafta")) {
                    l = 10080L;
                }
                break;
            case 99037630:
                if (string2.equals("hafte")) {
                    l = 10080L;
                }
                break;
            case 281966241:
                if (string2.equals("everyday")) {
                    l = 1440L;
                }
                break;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            int length2 = string2.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    strSubstring = string2;
                } else if (Character.isDigit(string2.charAt(i2))) {
                    i2++;
                } else {
                    strSubstring = string2.substring(0, i2);
                }
            }
            Long lK = AbstractC7743sn2.k(strSubstring);
            if (lK == null) {
                if (str == null) {
                    str = "";
                }
                return new C4464gZ1(str);
            }
            long jLongValue2 = lK.longValue();
            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.A(strSubstring.length(), string2)).toString();
            if (string3.length() != 0 && !AbstractC8011tn2.u(string3, "m", false)) {
                if (AbstractC8011tn2.u(string3, "h", false) || AbstractC8011tn2.u(string3, "g", false)) {
                    i = 60;
                } else if (AbstractC8011tn2.u(string3, "d", false)) {
                    i = 1440;
                } else {
                    if (!AbstractC8011tn2.u(string3, "w", false)) {
                        if (str == null) {
                            str = "";
                        }
                        return new C4464gZ1(str);
                    }
                    i = 10080;
                }
                jLongValue2 *= (long) i;
            }
            jLongValue = jLongValue2;
        }
        if (jLongValue <= 0) {
            return c3928eZ1;
        }
        return jLongValue < 15 ? new C4196fZ1(jLongValue) : new C3661dZ1(jLongValue);
    }

    public static String e(long j) {
        String str;
        if (j <= 0) {
            return "";
        }
        if (j == 60) {
            return "har ghante";
        }
        if (j == 1440) {
            return "roz";
        }
        if (j == 10080) {
            return "har hafte";
        }
        if (j % 1440 == 0) {
            j /= (long) 1440;
            str = " din";
        } else if (j % 60 == 0) {
            j /= (long) 60;
            str = " ghante";
        } else {
            str = " minute";
        }
        return AbstractC2951au1.f(j, "har ", str);
    }

    public static boolean f(int i, long j, C7409rZ1 c7409rZ1) {
        if (!c7409rZ1.m) {
            return false;
        }
        long j2 = c7409rZ1.j;
        if (j2 <= 0 || c7409rZ1.k > 0 || j - j2 > 1800000) {
            return false;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0 || iC == 1) {
            if (c7409rZ1.b()) {
                return false;
            }
        } else if (iC != 2) {
            throw new C6288nN();
        }
        return true;
    }

    public static String g(long j, long j2, ZoneId zoneId) {
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zoneId);
        LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate();
        String str = String.format("%d:%02d %s", Arrays.copyOf(new Object[]{Integer.valueOf(((zonedDateTimeAtZone.getHour() + 11) % 12) + 1), Integer.valueOf(zonedDateTimeAtZone.getMinute()), zonedDateTimeAtZone.getHour() < 12 ? "AM" : "PM"}, 3));
        LocalDate localDate2 = zonedDateTimeAtZone.toLocalDate();
        if (AbstractC2894ag3.b(localDate2, localDate)) {
            return "aaj ".concat(str);
        }
        if (AbstractC2894ag3.b(localDate2, localDate.plusDays(1L))) {
            return "kal ".concat(str);
        }
        return localDate2.getDayOfMonth() + " " + c.get(localDate2.getMonthValue() - 1) + " " + str;
    }

    public static int h(int i, EnumC7142qZ1 enumC7142qZ1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z) {
            return 1;
        }
        if (!z3 && !z2 && !z4 && i >= 30) {
            if (z5) {
                return 3;
            }
            if (i >= 34 || enumC7142qZ1 != EnumC7142qZ1.TASK) {
                return 4;
            }
        }
        return 2;
    }
}
