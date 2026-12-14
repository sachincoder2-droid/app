package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: rl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7465rl0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public static C6930pl0 a(C5055il0 c5055il0, OE1 oe1, long j, ZoneId zoneId) {
        long jC;
        C5055il0 c5055il1 = C5055il0.b;
        long jC2 = Ka3.c(j, zoneId);
        if (oe1 != null) {
            long j2 = oe1.g;
            Long lValueOf = Long.valueOf(j2);
            if (1 > j2 || j2 > j) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jC = Ka3.c(lValueOf.longValue(), zoneId);
            } else {
                jC = jC2 - 6;
            }
        } else {
            jC = jC2 - 6;
        }
        Map map = c5055il0.a;
        Long l = (Long) AbstractC6552oM.Y(map.keySet());
        long jMin = Math.min(Math.max(jC, l != null ? l.longValue() : jC2), jC2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            if (jMin <= jLongValue && jLongValue <= jC2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        C5322jl0 c5322jl0 = new C5322jl0();
        Iterator it = collectionValues.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            long j3 = c5322jl0.c;
            if (!zHasNext) {
                return new C6930pl0(c5322jl0.a, c5322jl0.b, jMin, j3 / 60000);
            }
            C5322jl0 c5322jl1 = (C5322jl0) it.next();
            c5322jl0 = new C5322jl0(j3 + c5322jl1.c, c5322jl0.a + c5322jl1.a, c5322jl0.b + c5322jl1.b);
        }
    }

    public static String b(long j, ZoneId zoneId) {
        String str;
        String strValueOf;
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zoneId);
        int hour = zonedDateTimeAtZone.getHour();
        if (4 <= hour && hour < 12) {
            str = "subah";
        } else if (12 > hour || hour >= 16) {
            str = (16 > hour || hour >= 20) ? "raat" : "shaam";
        } else {
            str = "dopahar";
        }
        int hour2 = zonedDateTimeAtZone.getHour() % 12;
        int i = hour2 != 0 ? hour2 : 12;
        if (zonedDateTimeAtZone.getMinute() == 0) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = i + ":" + AbstractC5868ln2.U(String.valueOf(zonedDateTimeAtZone.getMinute()), 2, '0');
        }
        return AbstractC7055qD2.k(str, " ", strValueOf, " baje");
    }

    public static C7198ql0 c(OE1 oe1, long j, ZoneId zoneId) {
        int i;
        if (oe1 != null && oe1.f) {
            long j2 = oe1.a;
            if (j2 <= j || oe1.h > j2) {
                return null;
            }
            C5055il0 c5055il0 = C5055il0.b;
            long jC = Ka3.c(j2 - 14400000, zoneId) - Ka3.c(j, zoneId);
            if (jC <= 0) {
                i = 3;
            } else if (jC == 1) {
                i = 2;
            } else if (jC == 2) {
                i = 1;
            }
            return new C7198ql0(i, j2);
        }
        return null;
    }

    public static String d(C6930pl0 c6930pl0) {
        int i = c6930pl0.c;
        if (i == 0) {
            return null;
        }
        String str = a.format(LocalDate.ofEpochDay(c6930pl0.a));
        String strE = i == 1 ? "1 baat ka jawab diya" : AbstractC0094Ax.e(i, " baaton ka jawab diya");
        int i2 = c6930pl0.b;
        String strG = i2 > 0 ? AbstractC1329Mu.g(", aur unme se ", i2, " kaam poore kiye") : "";
        long j = c6930pl0.d;
        String strF = j >= 1 ? AbstractC2951au1.f(j, " Kul ", " minute baatcheet hui.") : "";
        StringBuilder sbC = AbstractC2868ab2.c(str, " se ab tak is phone pe maine tumhari ", strE, strG, ".");
        sbC.append(strF);
        return sbC.toString();
    }
}
