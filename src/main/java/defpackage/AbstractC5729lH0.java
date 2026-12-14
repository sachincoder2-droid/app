package defpackage;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: lH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5729lH0 {
    public static final Map a;
    public static final List b;
    public static final List c;
    public static final List d;

    static {
        EnumC8408vH0 enumC8408vH0 = EnumC8408vH0.SPEND;
        C5911ly1 c5911ly1 = new C5911ly1("amount spent", enumC8408vH0);
        C5911ly1 c5911ly2 = new C5911ly1("amount spent inr", enumC8408vH0);
        C5911ly1 c5911ly3 = new C5911ly1("spend", enumC8408vH0);
        C5911ly1 c5911ly4 = new C5911ly1("cost", enumC8408vH0);
        C5911ly1 c5911ly5 = new C5911ly1("ad spend", enumC8408vH0);
        C5911ly1 c5911ly6 = new C5911ly1("total spend", enumC8408vH0);
        EnumC8408vH0 enumC8408vH1 = EnumC8408vH0.LEADS;
        C5911ly1 c5911ly7 = new C5911ly1("results", enumC8408vH1);
        C5911ly1 c5911ly8 = new C5911ly1("leads", enumC8408vH1);
        C5911ly1 c5911ly9 = new C5911ly1("website leads", enumC8408vH1);
        C5911ly1 c5911ly10 = new C5911ly1("on-facebook leads", enumC8408vH1);
        EnumC8408vH0 enumC8408vH2 = EnumC8408vH0.CONVERSIONS;
        C5911ly1 c5911ly11 = new C5911ly1("conversions", enumC8408vH2);
        C5911ly1 c5911ly12 = new C5911ly1("all conv", enumC8408vH2);
        C5911ly1 c5911ly13 = new C5911ly1("conv", enumC8408vH2);
        C5911ly1 c5911ly14 = new C5911ly1("purchases", enumC8408vH2);
        EnumC8408vH0 enumC8408vH3 = EnumC8408vH0.IMPRESSIONS;
        C5911ly1 c5911ly15 = new C5911ly1("impressions", enumC8408vH3);
        C5911ly1 c5911ly16 = new C5911ly1("impr", enumC8408vH3);
        EnumC8408vH0 enumC8408vH4 = EnumC8408vH0.SESSIONS;
        C5911ly1 c5911ly17 = new C5911ly1("clicks", enumC8408vH4);
        C5911ly1 c5911ly18 = new C5911ly1("link clicks", enumC8408vH4);
        C5911ly1 c5911ly19 = new C5911ly1("sessions", enumC8408vH4);
        C5911ly1 c5911ly20 = new C5911ly1("users", enumC8408vH4);
        EnumC8408vH0 enumC8408vH5 = EnumC8408vH0.REACH;
        C5911ly1 c5911ly21 = new C5911ly1("reach", enumC8408vH5);
        C5911ly1 c5911ly22 = new C5911ly1("accounts reached", enumC8408vH5);
        EnumC8408vH0 enumC8408vH6 = EnumC8408vH0.ENGAGEMENT;
        C5911ly1 c5911ly23 = new C5911ly1("post engagement", enumC8408vH6);
        C5911ly1 c5911ly24 = new C5911ly1("engagements", enumC8408vH6);
        EnumC8408vH0 enumC8408vH7 = EnumC8408vH0.REVENUE;
        a = PU0.g(c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, c5911ly8, c5911ly9, c5911ly10, c5911ly11, c5911ly12, c5911ly13, c5911ly14, c5911ly15, c5911ly16, c5911ly17, c5911ly18, c5911ly19, c5911ly20, c5911ly21, c5911ly22, c5911ly23, c5911ly24, new C5911ly1("revenue", enumC8408vH7), new C5911ly1("conv value", enumC8408vH7), new C5911ly1("purchase conversion value", enumC8408vH7), new C5911ly1("total revenue", enumC8408vH7));
        b = AbstractC6820pM.i("reporting starts", "start date", "week starting", "date start");
        c = AbstractC6820pM.i("reporting ends", "end date", "date end");
        d = AbstractC6820pM.i("date", "day", "reporting date");
    }

    public static AbstractC4927iH0 a(String str) {
        Object next;
        Object next2;
        Object next3;
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"').toLowerCase(Locale.ROOT).replace('_', ' ')).toString();
        if (string.length() == 0) {
            return null;
        }
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(AbstractC5868ln2.l0(string, '(', string)).toString(), '.', ':');
        Iterator it = b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b((String) next, strV0));
        if (((String) next) != null) {
            return C4659hH0.a;
        }
        Iterator it2 = c.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!AbstractC2894ag3.b((String) next2, strV0));
        if (((String) next2) != null) {
            return C4123fH0.a;
        }
        Iterator it3 = d.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!AbstractC2894ag3.b((String) next3, strV0));
        if (((String) next3) != null) {
            return C3855eH0.a;
        }
        EnumC8408vH0 enumC8408vH0 = (EnumC8408vH0) a.get(strV0);
        if (enumC8408vH0 != null) {
            return new C4391gH0(enumC8408vH0);
        }
        EnumC8408vH0.R.getClass();
        EnumC8408vH0 enumC8408vH0M = C0715Gw0.m(strV0);
        if (enumC8408vH0M != null) {
            return new C4391gH0(enumC8408vH0M);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:14:0x003c A[PHI: r5
  0x003c: PHI (r5v1 char A[IMMUTABLE_TYPE]) = (r5v0 char), (r5v6 char) binds: [B:13:0x003a, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    public static Long b(String str, TimeZone timeZone) {
        char c2;
        List listD0;
        Integer numJ;
        int iIntValue;
        Integer numJ2;
        int iIntValue2;
        Integer numJ3;
        int iIntValue3;
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"');
        if (strT0.length() < 8) {
            return null;
        }
        if (strT0.length() > 4) {
            c2 = '-';
            if (strT0.charAt(4) == '-') {
                String strL0 = AbstractC5868ln2.l0(strT0, ' ', strT0);
                listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.l0(strL0, 'T', strL0), new char[]{c2}, 0, 6);
                if (listD0.size() != 3 && (numJ = AbstractC7743sn2.j(10, (String) listD0.get(0))) != null) {
                    iIntValue = numJ.intValue();
                    numJ2 = AbstractC7743sn2.j(10, (String) listD0.get(1));
                    if (numJ2 != null) {
                        iIntValue2 = numJ2.intValue();
                        numJ3 = AbstractC7743sn2.j(10, (String) listD0.get(2));
                        if (numJ3 != null) {
                            iIntValue3 = numJ3.intValue();
                            if (iIntValue >= 2000 && iIntValue <= 2100 && 1 <= iIntValue2 && iIntValue2 < 13 && 1 <= iIntValue3 && iIntValue3 < 32) {
                                Calendar calendar = Calendar.getInstance(timeZone);
                                calendar.clear();
                                calendar.set(iIntValue, iIntValue2 - 1, iIntValue3, 0, 0, 0);
                                return Long.valueOf(calendar.getTimeInMillis());
                            }
                        }
                    }
                }
            } else if (strT0.length() > 4) {
                c2 = '/';
                if (strT0.charAt(4) == '/') {
                    String strL1 = AbstractC5868ln2.l0(strT0, ' ', strT0);
                    listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.l0(strL1, 'T', strL1), new char[]{c2}, 0, 6);
                    if (listD0.size() != 3) {
                        return null;
                    }
                    iIntValue = numJ.intValue();
                    numJ2 = AbstractC7743sn2.j(10, (String) listD0.get(1));
                    if (numJ2 != null) {
                        iIntValue2 = numJ2.intValue();
                        numJ3 = AbstractC7743sn2.j(10, (String) listD0.get(2));
                        if (numJ3 != null) {
                            iIntValue3 = numJ3.intValue();
                            if (iIntValue >= 2000) {
                                Calendar calendar2 = Calendar.getInstance(timeZone);
                                calendar2.clear();
                                calendar2.set(iIntValue, iIntValue2 - 1, iIntValue3, 0, 0, 0);
                                return Long.valueOf(calendar2.getTimeInMillis());
                            }
                        }
                    }
                }
            }
        } else if (strT0.length() > 4) {
            c2 = '/';
            if (strT0.charAt(4) == '/') {
                String strL2 = AbstractC5868ln2.l0(strT0, ' ', strT0);
                listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.l0(strL2, 'T', strL2), new char[]{c2}, 0, 6);
                if (listD0.size() != 3) {
                    return null;
                }
                iIntValue = numJ.intValue();
                numJ2 = AbstractC7743sn2.j(10, (String) listD0.get(1));
                if (numJ2 != null) {
                    iIntValue2 = numJ2.intValue();
                    numJ3 = AbstractC7743sn2.j(10, (String) listD0.get(2));
                    if (numJ3 != null) {
                        iIntValue3 = numJ3.intValue();
                        if (iIntValue >= 2000) {
                            Calendar calendar3 = Calendar.getInstance(timeZone);
                            calendar3.clear();
                            calendar3.set(iIntValue, iIntValue2 - 1, iIntValue3, 0, 0, 0);
                            return Long.valueOf(calendar3.getTimeInMillis());
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 3), ", ", null, null, C0283Cs0.r0, 30);
        return AbstractC8011tn2.o(strQ) ? "CSV" : strQ;
    }

    public static ArrayList d(String str, char c2) {
        int i;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        boolean z = false;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (z && cCharAt == '\"' && (i = i2 + 1) < str.length() && str.charAt(i) == '\"') {
                sb.append('\"');
                i2 = i;
            } else if (cCharAt == '\"') {
                z = !z;
            } else if (cCharAt != c2 || z) {
                sb.append(cCharAt);
            } else {
                AbstractC3708dj.q(sb, arrayList, 0);
            }
            i2++;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }
}
