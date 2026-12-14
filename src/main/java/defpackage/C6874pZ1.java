package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: pZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6874pZ1 {
    public static final C3208br2 a = new C3208br2(C0828Hy1.n0);
    public static final C3208br2 b = new C3208br2(C0828Hy1.q0);
    public static final C3208br2 c = new C3208br2(C0828Hy1.o0);
    public static final C3208br2 d = new C3208br2(C0828Hy1.p0);
    public static final List e = AbstractC6820pM.i("subah", "suba ", "savere", "sawere", "sakare", "morning", "सुबह", "सवेरे", "सकारे");
    public static final List f = AbstractC6820pM.i("shaam", "sham ", "raat", "dopahar", "evening", "night", "afternoon", "शाम", "रात", "दोपहर");

    public static final LQ1 a(String str) {
        Object nu1;
        try {
            nu1 = new LQ1(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (LQ1) nu1;
    }

    public static C6070mZ1 b(String str, String str2, String str3) {
        int iIntValue;
        Integer numJ = AbstractC7743sn2.j(10, str);
        if (numJ != null) {
            int iIntValue2 = numJ.intValue();
            if (str2 == null || str2.length() == 0) {
                iIntValue = 0;
            } else {
                Integer numJ2 = AbstractC7743sn2.j(10, str2);
                if (numJ2 == null) {
                    return null;
                }
                iIntValue = numJ2.intValue();
            }
            if (iIntValue >= 0 && iIntValue < 60) {
                if (str3 != null && str3.length() != 0) {
                    if (1 > iIntValue2 || iIntValue2 >= 13) {
                        return null;
                    }
                    if (str3.equals("pm") && iIntValue2 != 12) {
                        iIntValue2 += 12;
                    }
                    return new C6070mZ1((str3.equals("am") && iIntValue2 == 12) ? 0 : iIntValue2, iIntValue, true);
                }
                if (iIntValue2 >= 0 && iIntValue2 < 24) {
                    return new C6070mZ1(iIntValue2, iIntValue, iIntValue2 >= 13 || iIntValue2 == 0);
                }
            }
        }
        return null;
    }

    public static String c(C6606oZ1 c6606oZ1) {
        return AbstractC7055qD2.k(d(c6606oZ1.a), " se ", d(c6606oZ1.b), " tak");
    }

    public static final String d(int i) {
        int i2 = i / 60;
        return String.format("%d:%02d %s", Arrays.copyOf(new Object[]{Integer.valueOf(((i2 + 11) % 12) + 1), Integer.valueOf(i % 60), i2 < 12 ? "AM" : "PM"}, 3));
    }

    public static long e(C6606oZ1 c6606oZ1, long j, long j2, ZoneId zoneId) {
        LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate();
        int i = c6606oZ1.a;
        LocalTime localTimeOf = LocalTime.of(i / 60, i % 60);
        long jC = AbstractC9316yf3.c(j, 1L);
        long epochMilli = j2;
        for (long j3 = -1; j3 < 3; j3++) {
            epochMilli = ZonedDateTime.of(localDate.plusDays(j3), localTimeOf, zoneId).toInstant().toEpochMilli();
            long j4 = 0;
            while (true) {
                long j5 = j4 * jC;
                if (j5 <= (((c6606oZ1.b - i) % 1440) + 1440) % 1440) {
                    long j6 = (j5 * 60000) + epochMilli;
                    if (j6 > j2) {
                        return j6;
                    }
                    j4++;
                }
            }
        }
        return epochMilli + 86400000;
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (2406 <= cCharAt && cCharAt < 2416) {
                cCharAt = (char) (cCharAt - 2358);
            }
            sb.append(cCharAt);
        }
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(sb.toString(), "a.m.", "am", false), "p.m.", "pm", false), "a.m", "am", false), "p.m", "pm", false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x015a A[EDGE_INSN: B:56:0x015a->B:44:0x015a BREAK  A[LOOP:0: B:3:0x0004->B:57:0x0004], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0004 A[SYNTHETIC] */
    public static C6338nZ1 g(List list) {
        C6070mZ1 c6070mZ1B;
        String strF;
        LQ1 lq1;
        C5911ly1 c5911ly1;
        C6869pY0 c6869pY0A;
        C6869pY0 c6869pY0;
        C6869pY0 c6869pY0A2;
        Iterator it = list.iterator();
        while (true) {
            c6070mZ1B = null;
            if (!it.hasNext()) {
                return null;
            }
            String str = (String) it.next();
            if (str != null) {
                strF = f(str);
                LQ1 lq2 = (LQ1) c.getValue();
                if (lq2 != null && (c6869pY0A2 = AbstractC3697dg3.a(lq2.O.matcher(strF), 0, strF)) != null) {
                    C6070mZ1 c6070mZ1B2 = b((String) ((C6333nY0) c6869pY0A2.a()).get(4), (String) ((C6333nY0) c6869pY0A2.a()).get(5), (String) ((C6333nY0) c6869pY0A2.a()).get(6));
                    String str2 = (String) ((C6333nY0) c6869pY0A2.a()).get(1);
                    String str3 = (String) ((C6333nY0) c6869pY0A2.a()).get(2);
                    CharSequence charSequence = (CharSequence) ((C6333nY0) c6869pY0A2.a()).get(3);
                    if (charSequence.length() == 0) {
                        charSequence = (String) ((C6333nY0) c6869pY0A2.a()).get(6);
                    }
                    C6070mZ1 c6070mZ1B3 = b(str2, str3, (String) charSequence);
                    if (c6070mZ1B2 != null) {
                        return new C6338nZ1(c6070mZ1B3, c6070mZ1B2);
                    }
                }
                LQ1 lq3 = (LQ1) a.getValue();
                if (lq3 == null) {
                    lq1 = (LQ1) d.getValue();
                    if (lq1 != null) {
                        c5911ly1 = null;
                    } else {
                        c5911ly1 = null;
                    }
                    if (c5911ly1 == null) {
                        break;
                        break;
                    }
                } else {
                    C1083Kk0 c1083Kk0 = new C1083Kk0(LQ1.c(lq3, strF));
                    do {
                        if (!c1083Kk0.hasNext()) {
                            c5911ly1 = null;
                            break;
                        }
                        C6869pY0 c6869pY1 = (C6869pY0) c1083Kk0.next();
                        C6070mZ1 c6070mZ1B4 = b((String) ((C6333nY0) c6869pY1.a()).get(1), (String) ((C6333nY0) c6869pY1.a()).get(2), (String) ((C6333nY0) c6869pY1.a()).get(3));
                        c5911ly1 = c6070mZ1B4 != null ? new C5911ly1(c6070mZ1B4, Integer.valueOf(c6869pY1.b().O)) : null;
                    } while (c5911ly1 == null);
                    if (c5911ly1 != null) {
                        break;
                    }
                    lq1 = (LQ1) d.getValue();
                    if (lq1 != null || (c6869pY0A = AbstractC3697dg3.a(lq1.O.matcher(strF), 0, strF)) == null) {
                        c5911ly1 = null;
                    } else {
                        C6070mZ1 c6070mZ1B5 = b((String) ((C6333nY0) c6869pY0A.a()).get(1), (String) ((C6333nY0) c6869pY0A.a()).get(2), (String) ((C6333nY0) c6869pY0A.a()).get(3));
                        c5911ly1 = c6070mZ1B5 != null ? new C5911ly1(c6070mZ1B5, Integer.valueOf(c6869pY0A.b().O)) : null;
                    }
                    if (c5911ly1 == null) {
                        break;
                    }
                }
            }
        }
        LQ1 lq4 = (LQ1) b.getValue();
        if (lq4 != null && (c6869pY0 = (C6869pY0) Z42.j(Z42.f(LQ1.c(lq4, strF), new C8006tm1(c5911ly1, 19)))) != null) {
            c6070mZ1B = b((String) ((C6333nY0) c6869pY0.a()).get(1), (String) ((C6333nY0) c6869pY0.a()).get(2), (String) ((C6333nY0) c6869pY0.a()).get(3));
        }
        return new C6338nZ1(c6070mZ1B, (C6070mZ1) c5911ly1.O);
    }

    public static C6606oZ1 h(int i, C6070mZ1 c6070mZ1) {
        Object obj;
        boolean z = c6070mZ1.c;
        int i2 = c6070mZ1.b;
        int i3 = c6070mZ1.a;
        if (z) {
            return new C6606oZ1(i, (i3 * 60) + i2);
        }
        int iIntValue = ((i3 % 12) * 60) + i2;
        List listI = AbstractC6820pM.i(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue + 720));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listI) {
            if ((((((Number) obj2).intValue() - i) % 1440) + 1440) % 1440 > 0) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iIntValue2 = (((((Number) next).intValue() - i) % 1440) + 1440) % 1440;
                do {
                    Object next2 = it.next();
                    int iIntValue3 = (((((Number) next2).intValue() - i) % 1440) + 1440) % 1440;
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return new C6606oZ1(i, iIntValue);
    }
}
