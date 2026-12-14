package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: cH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3320cH0 {
    public static final C3320cH0 a = new C3320cH0();
    public static final Set b = B52.i(4, 5, 6, 7);
    public static final Set c = B52.i(15, 16);

    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef A[PHI: r3
  0x00ef: PHI (r3v10 int) = (r3v9 int), (r3v9 int), (r3v11 int) binds: [B:57:0x00e1, B:58:0x00e3, B:64:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3 A[PHI: r2
  0x00f3: PHI (r2v7 int) = (r2v5 int), (r2v6 int) binds: [B:66:0x00f1, B:75:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    public static C3053bH0 a(ZG0 zg0, WG0 wg0, boolean z, boolean z2) {
        int i;
        String str;
        if (wg0 == null) {
            return new C3053bH0(0, -1L, "no_exit_info", false, false, false);
        }
        long j = zg0.g;
        long j2 = wg0.c;
        if (j2 <= j) {
            return new C3053bH0(0, -1L, "seen", false, false, false);
        }
        String str2 = wg0.b;
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        int i2 = wg0.a;
        if (b.contains(Integer.valueOf(i2))) {
            i = 11;
        } else {
            i = 10;
            if (!c.contains(Integer.valueOf(i2)) && !AbstractC5868ln2.x(lowerCase, "installpackageli", false) && !AbstractC5868ln2.x(lowerCase, "killduetopackageupdate", false)) {
                int i3 = 8;
                if (i2 == 8 || AbstractC5868ln2.x(lowerCase, "request_install_packages", false) || (AbstractC5868ln2.x(lowerCase, "[kill uid]", false) && AbstractC5868ln2.x(lowerCase, "changed", false))) {
                    i = 9;
                } else if (AbstractC5868ln2.x(lowerCase, "o-kill", false)) {
                    i = 1;
                } else if (AbstractC5868ln2.x(lowerCase, "swipeupclean", false)) {
                    i = 6;
                } else if (i2 == 10 && (AbstractC5868ln2.x(lowerCase, "force stop", false) || AbstractC5868ln2.x(lowerCase, "clear data", false))) {
                    i = 7;
                } else if (i2 == 10 && AbstractC5868ln2.x(lowerCase, "vivo.abe", false)) {
                    i = 1;
                } else if (i2 == 10 && (AbstractC5868ln2.x(lowerCase, "stop app", false) || AbstractC5868ln2.x(lowerCase, "fully stop", false) || AbstractC5868ln2.x(lowerCase, "by user request", false))) {
                    i = 6;
                } else if (i2 == 10 || i2 == 11) {
                    i = i3;
                } else {
                    i = 13;
                    if (i2 == 13) {
                        i = 1;
                    } else {
                        int i4 = 3;
                        i3 = 2;
                        if (i2 == 3) {
                            i = i3;
                        } else if (i2 == 2) {
                            i = i4;
                        } else if (i2 == 9) {
                            i = 4;
                        } else {
                            i4 = 12;
                            if (i2 == 12 || i2 == 14) {
                                i = 5;
                            } else if (i2 == 1) {
                                i = i4;
                            }
                        }
                    }
                }
            }
        }
        int i5 = (z2 && i == 11) ? 1 : i;
        long j3 = zg0.a;
        long j4 = (j3 <= 0 || j2 <= 0) ? -1L : j2 - j3;
        boolean z3 = zg0.b;
        boolean z4 = z3 && 0 <= j4 && j4 < 90001;
        String strG = AbstractC0707Gu0.g(i5);
        boolean z5 = true;
        switch (i5) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case TYPE_UINT32_VALUE:
                z5 = false;
                break;
            default:
                throw null;
        }
        if (!z5) {
            str = strG;
        } else if (j3 == 0) {
            str = "no_conversation";
        } else if (!z3) {
            str = "ended";
        } else if (j4 < 0) {
            str = "exit_before_turn";
        } else if (j4 > 90000) {
            str = "idle";
        } else {
            str = z ? "storm" : null;
        }
        return new C3053bH0(i5, j4, str == null ? strG : str, true, z4, str == null);
    }

    public static List b(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long jLongValue = j - ((Number) obj).longValue();
            if (0 <= jLongValue && jLongValue < 604800000) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.m0(20, AbstractC6552oM.j0(arrayList));
    }

    public static int c(String str, String str2) {
        if (str == null) {
            str = "";
        }
        Locale locale = Locale.ROOT;
        String string = AbstractC5868ln2.s0(str.toLowerCase(locale)).toString();
        if (str2 == null) {
            str2 = "";
        }
        List listI = AbstractC6820pM.i(string, AbstractC5868ln2.s0(str2.toLowerCase(locale)).toString());
        if (!listI.isEmpty()) {
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                if (B52.i("oppo", "realme", "oneplus").contains((String) it.next())) {
                    return 1;
                }
            }
        }
        if (!listI.isEmpty()) {
            Iterator it2 = listI.iterator();
            while (it2.hasNext()) {
                if (B52.i("xiaomi", "redmi", "poco").contains((String) it2.next())) {
                    return 2;
                }
            }
        }
        if (!listI.isEmpty()) {
            Iterator it3 = listI.iterator();
            while (it3.hasNext()) {
                if (B52.i("vivo", "iqoo").contains((String) it3.next())) {
                    return 3;
                }
            }
        }
        return 4;
    }

    public static String d(C3053bH0 c3053bH0, WG0 wg0, String str, String str2) {
        String strQ;
        String str3 = c3053bH0.c ? "yes" : "no";
        long j = c3053bH0.d;
        String strValueOf = j < 0 ? "-" : String.valueOf(j);
        int i = c3053bH0.b;
        String strG = i != 0 ? AbstractC0707Gu0.g(i) : "-";
        String str4 = wg0.b;
        if (str4 == null) {
            str4 = "";
        }
        String string = AbstractC5868ln2.s0(str4).toString();
        if (string.length() == 0) {
            strQ = "-";
        } else {
            String strP0 = AbstractC5868ln2.p0(40, string);
            ArrayList arrayList = new ArrayList(strP0.length());
            for (int i2 = 0; i2 < strP0.length(); i2++) {
                char cCharAt = strP0.charAt(i2);
                if (Qg3.j(cCharAt)) {
                    cCharAt = '_';
                }
                arrayList.add(Character.valueOf(cCharAt));
            }
            strQ = AbstractC6552oM.Q(arrayList, "", null, null, null, 62);
        }
        if (AbstractC8011tn2.o(str2)) {
            str2 = "-";
        }
        String str5 = c3053bH0.e ? "resume" : "none";
        StringBuilder sbN = AbstractC0094Ax.n("KILL seen reason=", str, " in_conversation=", str3, " since_turn_ms=");
        AbstractC0707Gu0.p(sbN, strValueOf, " kind=", strG, " imp=");
        AbstractC0094Ax.s(wg0.d, " desc=", strQ, " engine=", sbN);
        sbN.append((Object) str2);
        sbN.append(" verdict=");
        sbN.append(str5);
        sbN.append(" why=");
        sbN.append(c3053bH0.f);
        return sbN.toString();
    }
}
