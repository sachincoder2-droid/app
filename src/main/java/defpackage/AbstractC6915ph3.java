package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: ph3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6915ph3 {
    public static String a(MK0 mk0) {
        String strF = AbstractC0707Gu0.f(mk0.b);
        String strConcat = mk0.c.isEmpty() ? " - abhi koi signal nahi" : ": ".concat(AbstractC6552oM.Q(mk0.c, ", ", null, null, null, 62));
        StringBuilder sbI = AbstractC6079mb1.i(strF, " (");
        sbI.append(mk0.a);
        sbI.append(" points)");
        sbI.append(strConcat);
        return sbI.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:90:0x0169  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static MK0 b(JK0 jk0, C5625ku c5625ku, long j, LK0 lk0) {
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        ArrayList arrayList = new ArrayList();
        String lowerCase = AbstractC5868ln2.s0(jk0.j).toString().toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1689629880:
                if (lowerCase.equals("is hafte")) {
                    c(c5230jQ1, arrayList, lk0.d, "jaldi chahiye");
                }
                break;
            case -1078030475:
                if (lowerCase.equals("medium")) {
                    c(c5230jQ1, arrayList, lk0.d, "jaldi chahiye");
                }
                break;
            case -836906175:
                if (lowerCase.equals("urgent")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
            case 96330:
                if (lowerCase.equals("aaj")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
            case 3003361:
                if (lowerCase.equals("asap")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
            case 3202466:
                if (lowerCase.equals("high")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
            case 3536187:
                if (lowerCase.equals("soon")) {
                    c(c5230jQ1, arrayList, lk0.d, "jaldi chahiye");
                }
                break;
            case 100889946:
                if (lowerCase.equals("jaldi")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
            case 110534465:
                if (lowerCase.equals("today")) {
                    c(c5230jQ1, arrayList, lk0.c, "urgent hai");
                }
                break;
        }
        if (!AbstractC8011tn2.o(jk0.h)) {
            c(c5230jQ1, arrayList, lk0.e, "budget bataya");
        }
        if (!AbstractC8011tn2.o(jk0.d)) {
            c(c5230jQ1, arrayList, lk0.f, "phone number hai");
        }
        String str = jk0.g;
        if ((!AbstractC8011tn2.o(str)) && c5625ku != null) {
            List<String> list = c5625ku.f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    if (AbstractC5868ln2.x(str2, str, true) || AbstractC5868ln2.x(str, str2, true)) {
                        c(c5230jQ1, arrayList, lk0.g, "service hamari list me hai");
                    }
                }
            }
        }
        String str3 = jk0.f;
        String lowerCase2 = AbstractC5868ln2.s0(str3).toString().toLowerCase(Locale.ROOT);
        switch (lowerCase2.hashCode()) {
            case -1298996631:
                if (lowerCase2.equals("jaan pehchan")) {
                    c(c5230jQ1, arrayList, lk0.h, "referral se aaya");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case -925155509:
                if (lowerCase2.equals("reference")) {
                    c(c5230jQ1, arrayList, lk0.h, "referral se aaya");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case -795193170:
                if (lowerCase2.equals("walkin")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case -722568291:
                if (lowerCase2.equals("referral")) {
                    c(c5230jQ1, arrayList, lk0.h, "referral se aaya");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 0:
                if (!lowerCase2.equals("")) {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 3045982:
                if (lowerCase2.equals("call")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 3148996:
                if (lowerCase2.equals("form")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 1118757801:
                if (lowerCase2.equals("walk-in")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 1224335515:
                if (lowerCase2.equals("website")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            case 1934780818:
                if (lowerCase2.equals("whatsapp")) {
                    c(c5230jQ1, arrayList, lk0.i, "seedha enquiry ki");
                } else {
                    c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                }
                break;
            default:
                c(c5230jQ1, arrayList, lk0.j, "source: ".concat(str3));
                break;
        }
        long j2 = jk0.m;
        if (j2 > 0 && j - j2 <= 172800000) {
            c(c5230jQ1, arrayList, lk0.k, "2 din se naya");
        }
        int iOrdinal = jk0.k.ordinal();
        if (iOrdinal == 2) {
            c(c5230jQ1, arrayList, lk0.l, "qualified hai");
        } else if (iOrdinal == 3) {
            c(c5230jQ1, arrayList, lk0.m, "quotation ja chuki hai");
        }
        int i = c5230jQ1.O;
        return new MK0(i, i < lk0.a ? i >= lk0.b ? 2 : 3 : 1, arrayList);
    }

    public static final void c(C5230jQ1 c5230jQ1, ArrayList arrayList, int i, String str) {
        if (i != 0) {
            c5230jQ1.O += i;
            arrayList.add(str + " (+" + i + ")");
        }
    }

    public static List d(int i, int i2, int i3, int i4, float f) {
        if (i2 >= i) {
            int i5 = -i4;
            return Collections.singletonList(new PH(e(f, i4, i5), e(f, i4, i2 + i4), i5, i + i4));
        }
        int i6 = -i4;
        int i7 = i3 + 4;
        int i8 = i - i3;
        return AbstractC6820pM.i(new PH(e(f, i4, i6), e(f, i4, i3), i6, i3), new PH(e(f, i4, i3), e(f, i4, i7), i3, i8), new PH(e(f, i4, i7), e(f, i4, i2 + i4), i8, i + i4));
    }

    public static final int e(float f, int i, int i2) {
        return AbstractC7404rY0.l((i2 + i) * f);
    }

    public static int f(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
