package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: Qq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1730Qq0 {
    public static final C1522Oq0 a = C1522Oq0.a;

    public static boolean a(int i, CharSequence charSequence) {
        return (i > 0 && i(charSequence.charAt(i + (-1)))) != (i < charSequence.length() && i(charSequence.charAt(i)));
    }

    public static int b(String str, int i, boolean z) {
        if (i < str.length() && str.charAt(i) == ',') {
            for (int i2 = 3; 1 < i2; i2--) {
                int i3 = i + 1;
                int i4 = i3 + i2;
                if (i4 <= str.length()) {
                    while (true) {
                        if (i3 >= i4) {
                            int iB = b(str, i4, false);
                            if (iB <= 0) {
                                break;
                            }
                            return iB;
                        }
                        if (!g(str.charAt(i3))) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        if (z || !a(i, str)) {
            return -1;
        }
        return i;
    }

    public static final boolean c(int i, String str) {
        return i < str.length() && g(str.charAt(i));
    }

    public static final boolean d(int i, String str) {
        return i < str.length() && (str.charAt(i) == '/' || str.charAt(i) == '.' || str.charAt(i) == '-');
    }

    public static int e(char c) {
        int iDigit = Character.digit(c, 10);
        if (iDigit < 0) {
            return 0;
        }
        return iDigit;
    }

    public static String f(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (Character.isDigit(cCharAt)) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                a.getClass();
                sb.append(C1522Oq0.b[e(cCharAt)]);
            }
        }
        return sb.toString();
    }

    public static boolean g(char c) {
        return '0' <= c && c < ':';
    }

    public static boolean h(char c) {
        if (c == 133 || c == 160 || c == 5760 || c == 8239 || c == 8287 || c == 12288 || c == 8232 || c == 8233) {
            return true;
        }
        switch (c) {
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case TYPE_UINT32_VALUE:
                return true;
            default:
                switch (c) {
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case ' ':
                        return true;
                    default:
                        return 8192 <= c && c < 8203;
                }
        }
    }

    public static boolean i(char c) {
        int type;
        return c == '_' || Character.isLetterOrDigit(c) || (type = Character.getType(c)) == 10 || type == 11;
    }

    public static String j(long j) {
        C1522Oq0 c1522Oq0 = a;
        if (1 <= j && j < 11) {
            c1522Oq0.getClass();
            return C1522Oq0.e[(int) j];
        }
        String strR = r(j, false);
        c1522Oq0.getClass();
        return AbstractC3708dj.j(strR, C1522Oq0.f);
    }

    public static final Integer k(int i, String str) {
        char cCharAt;
        if (i >= str.length() || '6' > (cCharAt = str.charAt(i)) || cCharAt >= ':') {
            return null;
        }
        int i2 = i + 1;
        if (i2 < str.length() && Character.isDigit(str.charAt(i2))) {
            int i3 = i + 2;
            boolean[] zArr = {true, false};
            for (int i4 = 0; i4 < 2; i4++) {
                int iL = zArr[i4] ? l(i3, str) : i3;
                int i5 = 0;
                while (true) {
                    if (i5 >= 4) {
                        boolean[] zArr2 = {true, false};
                        for (int i6 = 0; i6 < 2; i6++) {
                            int iL2 = zArr2[i6] ? l(iL, str) : iL;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= 5) {
                                    if (!a(iL2, str)) {
                                        break;
                                    }
                                    return Integer.valueOf(iL2);
                                }
                                if (iL2 >= str.length() || !Character.isDigit(str.charAt(iL2))) {
                                    break;
                                }
                                iL2++;
                                i7++;
                            }
                        }
                        break;
                    }
                    if (iL >= str.length() || !Character.isDigit(str.charAt(iL))) {
                        break;
                    }
                    iL++;
                    i5++;
                }
            }
        }
        for (int i8 = 0; i8 < 9; i8++) {
            if (i2 >= str.length() || !Character.isDigit(str.charAt(i2))) {
                return null;
            }
            i2++;
        }
        if (a(i2, str)) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    public static final int l(int i, String str) {
        if (i < str.length()) {
            return (str.charAt(i) == '-' || h(str.charAt(i))) ? i + 1 : i;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0318  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:215:0x03de  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:358:0x069a  */
    /* JADX WARN: Code duplicated, block: B:361:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:536:0x06cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v79, types: [int] */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r4v64, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    public static String m(String str) {
        C1522Oq0 c1522Oq0;
        int i;
        int i2;
        int[] iArr;
        C1626Pq0 c1626Pq0;
        char c;
        String strR;
        String str2;
        int[] iArr2;
        int iB;
        C7866tF2 c7866tF2;
        boolean zBooleanValue;
        int i3;
        int i4;
        boolean zH;
        int type;
        Integer numValueOf;
        char cCharAt;
        int i5;
        int i6;
        String strI;
        String str3;
        int i7;
        String str4;
        int i8 = 10;
        int i9 = 3;
        ?? r5 = 1;
        boolean z = false;
        int i10 = 0;
        while (i10 < str.length()) {
            if (Character.isDigit(str.charAt(i10))) {
                StringBuilder sb = new StringBuilder(str.length() + 16);
                int length = z ? 1 : 0;
                while (true) {
                    int length2 = str.length();
                    c1522Oq0 = a;
                    if (length >= length2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(length);
                    if (!Character.isDigit(cCharAt2) || (length != 0 && Character.isDigit(str.charAt(length - 1)))) {
                        sb.append(cCharAt2);
                        length += r5;
                    } else {
                        int i11 = length;
                        while (i11 < str.length() && Character.isDigit(str.charAt(i11))) {
                            i11 += r5;
                        }
                        int i12 = i11 - length;
                        if (r5 <= i12 && i12 < i9 && (i5 = i11 + 2) < str.length() && str.charAt(i11) == ':') {
                            int i13 = i11 + 1;
                            if (Character.isDigit(str.charAt(i13)) && Character.isDigit(str.charAt(i5)) && ((i6 = i11 + 3) >= str.length() || !Character.isDigit(str.charAt(i6)))) {
                                int iE = z ? 1 : 0;
                                while (length < i11) {
                                    iE = e(str.charAt(length)) + (iE * i8);
                                    length += r5;
                                }
                                int iE2 = e(str.charAt(i5)) + (e(str.charAt(i13)) * i8);
                                int i14 = i6;
                                while (i14 < str.length() && h(str.charAt(i14))) {
                                    i14 += r5;
                                }
                                c1522Oq0.getClass();
                                String str5 = C1522Oq0.r;
                                length = str.startsWith(str5, i14) ? str5.length() + i14 : i6;
                                if (iE2 != 0) {
                                    if (iE2 == 15) {
                                        str3 = C1522Oq0.u;
                                        i7 = iE;
                                    } else if (iE2 == 30) {
                                        if (iE == r5) {
                                            str4 = C1522Oq0.s;
                                        } else if (iE != 2) {
                                            str3 = C1522Oq0.q;
                                            i7 = iE;
                                        } else {
                                            str4 = C1522Oq0.t;
                                        }
                                        strI = NK.g(str4, " ", str5);
                                    } else if (iE2 != 45) {
                                        String str6 = C1522Oq0.w;
                                        String str7 = C1522Oq0.x;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(iE);
                                        sb2.append(" ");
                                        sb2.append(str6);
                                        sb2.append(" ");
                                        sb2.append(iE2);
                                        strI = NK.h(sb2, " ", str7);
                                    } else {
                                        str3 = C1522Oq0.v;
                                        i7 = (iE % 12) + r5;
                                    }
                                    strI = AbstractC1258Mc0.i(str3, i7, " ", " ", str5);
                                } else {
                                    strI = iE + " " + str5;
                                }
                                sb.append(strI);
                            }
                        }
                        sb.append((CharSequence) str, length, i11);
                        length = i11;
                    }
                }
                String string = sb.toString();
                if (AbstractC5868ln2.K(string, '%', z ? 1 : 0, z, 6) >= 0) {
                    StringBuilder sb3 = new StringBuilder(string.length() + 16);
                    int i15 = z ? 1 : 0;
                    while (i15 < string.length()) {
                        char cCharAt3 = string.charAt(i15);
                        sb3.append(cCharAt3);
                        i15 += r5;
                        if (Character.isDigit(cCharAt3)) {
                            int i16 = i15;
                            while (i16 < string.length() && h(string.charAt(i16))) {
                                i16 += r5;
                            }
                            if (i16 < string.length() && string.charAt(i16) == '%') {
                                sb3.append(' ');
                                c1522Oq0.getClass();
                                sb3.append(C1522Oq0.y);
                                i15 = i16 + 1;
                            }
                        }
                    }
                    string = sb3.toString();
                }
                char c2 = 8377;
                if (AbstractC5868ln2.K(string, (char) 8377, z ? 1 : 0, z, 6) >= 0) {
                    StringBuilder sb4 = new StringBuilder(string.length() + 16);
                    int iE3 = z ? 1 : 0;
                    while (iE3 < string.length()) {
                        if (string.charAt(iE3) == c2) {
                            int i17 = iE3 + 1;
                            while (i17 < string.length() && h(string.charAt(i17))) {
                                i17 += r5;
                            }
                            if (i17 >= string.length() || !Character.isDigit(string.charAt(i17))) {
                                iE3 = AbstractC3708dj.e(string, iE3, sb4, iE3, r5);
                            } else {
                                iE3 = i17;
                                while (iE3 < string.length() && (Character.isDigit(string.charAt(iE3)) || string.charAt(iE3) == ',')) {
                                    iE3 += r5;
                                }
                                sb4.append((CharSequence) string, i17, iE3);
                                sb4.append(' ');
                                c1522Oq0.getClass();
                                sb4.append(C1522Oq0.z);
                            }
                        } else {
                            iE3 = AbstractC3708dj.e(string, iE3, sb4, iE3, r5);
                        }
                        c2 = 8377;
                    }
                    string = sb4.toString();
                }
                for (int i18 = z ? 1 : 0; i18 < string.length(); i18 += r5) {
                    char cCharAt4 = string.charAt(i18);
                    if (2406 <= cCharAt4 && cCharAt4 < 2416) {
                        StringBuilder sb5 = new StringBuilder(string.length() + 16);
                        int iE4 = z ? 1 : 0;
                        while (iE4 < string.length()) {
                            char cCharAt5 = string.charAt(iE4);
                            if (2406 > cCharAt5 || cCharAt5 >= 2416) {
                                iE4 = AbstractC3708dj.e(string, iE4, sb5, iE4, r5);
                            } else {
                                int i19 = iE4;
                                while (i19 < string.length() && 2406 <= (cCharAt = string.charAt(i19)) && cCharAt < 2416) {
                                    i19 += r5;
                                }
                                sb5.append(f(string.subSequence(iE4, i19)));
                                iE4 = i19;
                            }
                        }
                        string = sb5.toString();
                        break;
                    }
                }
                String strQ = q(string);
                if (AbstractC5868ln2.K(strQ, 'C', z ? 1 : 0, r5, 2) >= 0 || AbstractC5868ln2.K(strQ, 'F', z ? 1 : 0, r5, 2) >= 0) {
                    c1522Oq0.getClass();
                    strQ = o(o(strQ, 'C', C1522Oq0.n), 'F', C1522Oq0.o);
                }
                c1522Oq0.getClass();
                for (C5911ly1 c5911ly1 : C1522Oq0.p) {
                    String str8 = (String) c5911ly1.O;
                    String str9 = (String) c5911ly1.P;
                    int iIntValue = z ? 1 : 0;
                    int iIntValue2 = iIntValue == true ? 1 : 0;
                    StringBuilder sb6 = null;
                    while (iIntValue < strQ.length()) {
                        if (Character.isDigit(strQ.charAt(iIntValue)) && a(iIntValue, strQ)) {
                            int i20 = iIntValue;
                            while (i20 < strQ.length() && Character.isDigit(strQ.charAt(i20))) {
                                i20 += r5;
                            }
                            int i21 = (i20 >= strQ.length() || !h(strQ.charAt(i20))) ? i20 : i20 + 1;
                            if (strQ.regionMatches(true, i21 == true ? 1 : 0, str8, 0, str8.length())) {
                                int length3 = str8.length() + i21;
                                if (a(length3, strQ)) {
                                    numValueOf = Integer.valueOf(length3);
                                } else {
                                    numValueOf = null;
                                }
                            } else {
                                numValueOf = null;
                            }
                            C5911ly1 c5911ly2 = numValueOf != null ? new C5911ly1(Integer.valueOf(numValueOf.intValue()), str9) : null;
                            if (c5911ly2 != null) {
                                if (sb6 == null) {
                                    sb6 = new StringBuilder(strQ.length() + 32);
                                }
                                sb6.append((CharSequence) strQ, iIntValue2, iIntValue);
                                sb6.append(n(strQ.subSequence(iIntValue, i20)));
                                sb6.append(' ');
                                sb6.append((String) c5911ly2.P);
                                Number number = (Number) c5911ly2.O;
                                iIntValue2 = number.intValue();
                                iIntValue = number.intValue();
                            } else {
                                iIntValue = i20;
                            }
                        } else {
                            iIntValue += r5;
                        }
                    }
                    if (sb6 != null) {
                        sb6.append((CharSequence) strQ, iIntValue2, strQ.length());
                        strQ = sb6.toString();
                    }
                }
                int i22 = z ? 1 : 0;
                int i23 = i22 == true ? 1 : 0;
                StringBuilder sb7 = null;
                while (i22 < strQ.length()) {
                    String str10 = C1522Oq0.l;
                    int length4 = strQ.startsWith(str10, i22) ? str10.length() : strQ.regionMatches(true, i22 == true ? 1 : 0, "Rs", 0, 2) ? 2 : z ? 1 : 0;
                    if (length4 > 0) {
                        if (i22 != 0) {
                            int i24 = i22 - 1;
                            if (!i(strQ.charAt(i24)) && (type = Character.getType(strQ.charAt(i24))) != 6 && type != 8 && type != 7) {
                                i3 = length4 + i22;
                                i4 = i3;
                                if (i3 < strQ.length()) {
                                    zH = h(strQ.charAt(i3));
                                    i4 = i3;
                                    if (zH) {
                                        i4 = i3 + r5;
                                    }
                                }
                                if (i4 >= strQ.length() && g(strQ.charAt(i4))) {
                                    int i25 = i4;
                                    while (i25 < strQ.length() && (g(strQ.charAt(i25)) || strQ.charAt(i25) == ',')) {
                                        i25 += r5;
                                    }
                                    if (sb7 == null) {
                                        sb7 = new StringBuilder(strQ.length() + 32);
                                    }
                                    sb7.append((CharSequence) strQ, i23 == true ? 1 : 0, i22);
                                    sb7.append(C1522Oq0.k);
                                    sb7.append(' ');
                                    sb7.append(n(strQ.subSequence(i4, i25)));
                                    i22 = i25;
                                    i23 = i22;
                                }
                            }
                        } else {
                            i3 = length4 + i22;
                            i4 = i3;
                            if (i3 < strQ.length()) {
                                zH = h(strQ.charAt(i3));
                                i4 = i3;
                                if (zH) {
                                    i4 = i3 + r5;
                                }
                            }
                            if (i4 >= strQ.length()) {
                            }
                        }
                    }
                    i22 += r5;
                }
                if (sb7 != null) {
                    sb7.append((CharSequence) strQ, i23 == true ? 1 : 0, strQ.length());
                    strQ = sb7.toString();
                }
                if (AbstractC5868ln2.K(strQ, '/', z ? 1 : 0, z, 6) >= 0 || AbstractC5868ln2.K(strQ, '-', z ? 1 : 0, z, 6) >= 0) {
                    int i26 = z ? 1 : 0;
                    int i27 = i26 == true ? 1 : 0;
                    StringBuilder sb8 = null;
                    int i28 = r5;
                    boolean z2 = z;
                    while (i26 < strQ.length()) {
                        if (g(strQ.charAt(i26)) && a(i26, strQ)) {
                            char cCharAt6 = strQ.charAt(i26);
                            char c3 = '0';
                            if ('0' > cCharAt6 || cCharAt6 >= '4' || !c(i26 + 1, strQ)) {
                                iArr = new int[i28];
                                iArr[z2 ? 1 : 0] = i28;
                            } else {
                                iArr = new int[2];
                                iArr[z2 ? 1 : 0] = 2;
                                iArr[i28] = i28;
                            }
                            int length5 = iArr.length;
                            int i29 = z2 ? 1 : 0;
                            ?? r6 = z2;
                            while (true) {
                                if (i29 >= length5) {
                                    c1626Pq0 = null;
                                    break;
                                }
                                int i30 = iArr[i29] + i26;
                                if (d(i30, strQ)) {
                                    int i31 = i30 + 1;
                                    if (c(i31, strQ)) {
                                        char cCharAt7 = strQ.charAt(i31);
                                        if (c3 > cCharAt7 || cCharAt7 >= '2' || !c(i30 + 2, strQ)) {
                                            iArr2 = new int[i28];
                                            iArr2[r6] = i28;
                                        } else {
                                            iArr2 = new int[2];
                                            iArr2[r6] = 2;
                                            iArr2[i28] = i28;
                                        }
                                        int length6 = iArr2.length;
                                        for (?? r9 = r6; r9 < length6; r9 += i28) {
                                            int i32 = i31 + iArr2[r9];
                                            if (d(i32, strQ) && c(i32 + 1, strQ)) {
                                                if (c(i32 + 2, strQ) && c(i32 + 3, strQ) && c(i32 + 4, strQ)) {
                                                    int i33 = i32 + 5;
                                                    if (a(i33, strQ)) {
                                                        c1626Pq0 = new C1626Pq0(i30, i31, i32, i33);
                                                        break;
                                                    }
                                                }
                                                i28 = 1;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i29 += i28;
                                r6 = 0;
                                c3 = '0';
                            }
                            if (c1626Pq0 != null) {
                                Long lP = p(strQ.subSequence(i26, c1626Pq0.a));
                                long jLongValue = lP != null ? lP.longValue() : 0L;
                                int i34 = c1626Pq0.b;
                                int i35 = c1626Pq0.c;
                                String strSubstring = strQ.substring(i34, i35);
                                String strX0 = AbstractC5868ln2.x0(strSubstring, '0');
                                if (strX0.length() != 0) {
                                    strSubstring = strX0;
                                }
                                Integer numJ = AbstractC7743sn2.j(10, strSubstring);
                                if (numJ != null) {
                                    int iIntValue3 = numJ.intValue();
                                    if (1 > iIntValue3 || iIntValue3 >= 13) {
                                        numJ = null;
                                    }
                                    if (numJ != null && (str2 = C1522Oq0.d[numJ.intValue()]) != null) {
                                        strSubstring = str2;
                                    }
                                }
                                int i36 = c1626Pq0.d;
                                Long lP2 = p(strQ.subSequence(i35 + 1, i36));
                                long jLongValue2 = lP2 != null ? lP2.longValue() : 0L;
                                if (sb8 == null) {
                                    c = ' ';
                                    sb8 = new StringBuilder(strQ.length() + 32);
                                } else {
                                    c = ' ';
                                }
                                sb8.append((CharSequence) strQ, i27 == true ? 1 : 0, i26);
                                sb8.append(j(jLongValue));
                                sb8.append(c);
                                sb8.append(strSubstring);
                                sb8.append(c);
                                if (1000 > jLongValue2 || jLongValue2 >= 2000) {
                                    strR = r(jLongValue2, false);
                                } else {
                                    strR = NK.g(r(jLongValue2 / 100, false), " ", C1522Oq0.g);
                                    long j = jLongValue2 % 100;
                                    if (j != 0) {
                                        strR = NK.g(strR, " ", r(j, false));
                                    }
                                }
                                sb8.append(strR);
                                i26 = i36;
                                i27 = i26;
                                i2 = 1;
                            } else {
                                i = 1;
                            }
                            z2 = false;
                            i28 = i2;
                        } else {
                            i = i28;
                        }
                        i26 += i;
                        i2 = i;
                        z2 = false;
                        i28 = i2;
                    }
                    if (sb8 != null) {
                        sb8.append((CharSequence) strQ, i27 == true ? 1 : 0, strQ.length());
                        strQ = sb8.toString();
                    }
                }
                int i37 = 0;
                StringBuilder sb9 = null;
                int i38 = 0;
                while (i38 < strQ.length()) {
                    if (strQ.startsWith("+91", i38)) {
                        int i39 = i38 + 3;
                        int[] iArr3 = {l(i39, strQ), i39};
                        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(2));
                        for (int i40 = 0; i40 < 2; i40++) {
                            linkedHashSet.add(Integer.valueOf(iArr3[i40]));
                        }
                        Iterator it = AbstractC6552oM.q0(linkedHashSet).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                int iIntValue4 = ((Number) it.next()).intValue();
                                Integer numK = k(iIntValue4, strQ);
                                if (numK != null) {
                                    c7866tF2 = new C7866tF2(Integer.valueOf(iIntValue4), Integer.valueOf(numK.intValue()), Boolean.TRUE);
                                }
                            }
                            if (c7866tF2 != null) {
                                int iIntValue5 = ((Number) c7866tF2.O).intValue();
                                int iIntValue6 = ((Number) c7866tF2.P).intValue();
                                zBooleanValue = ((Boolean) c7866tF2.Q).booleanValue();
                                if (sb9 == null) {
                                    sb9 = new StringBuilder(strQ.length() + 64);
                                }
                                sb9.append((CharSequence) strQ, i37, i38);
                                if (zBooleanValue) {
                                    sb9.append(C1522Oq0.m);
                                    sb9.append(' ');
                                    sb9.append(f("91"));
                                    sb9.append(' ');
                                }
                                sb9.append(f(strQ.subSequence(iIntValue5, iIntValue6)));
                                i37 = iIntValue6;
                                i38 = i37;
                            } else {
                                i38++;
                            }
                        }
                    }
                    Integer numK2 = k(i38, strQ);
                    c7866tF2 = numK2 != null ? new C7866tF2(Integer.valueOf(i38), Integer.valueOf(numK2.intValue()), Boolean.FALSE) : null;
                    if (c7866tF2 != null) {
                        int iIntValue7 = ((Number) c7866tF2.O).intValue();
                        int iIntValue8 = ((Number) c7866tF2.P).intValue();
                        zBooleanValue = ((Boolean) c7866tF2.Q).booleanValue();
                        if (sb9 == null) {
                            sb9 = new StringBuilder(strQ.length() + 64);
                        }
                        sb9.append((CharSequence) strQ, i37, i38);
                        if (zBooleanValue) {
                            sb9.append(C1522Oq0.m);
                            sb9.append(' ');
                            sb9.append(f("91"));
                            sb9.append(' ');
                        }
                        sb9.append(f(strQ.subSequence(iIntValue7, iIntValue8)));
                        i37 = iIntValue8;
                        i38 = i37;
                    } else {
                        i38++;
                    }
                }
                if (sb9 != null) {
                    sb9.append((CharSequence) strQ, i37, strQ.length());
                    strQ = sb9.toString();
                }
                if (AbstractC5868ln2.K(strQ, ',', 0, false, 6) >= 0) {
                    int i41 = 0;
                    int i42 = 0;
                    StringBuilder sb10 = null;
                    while (i41 < strQ.length()) {
                        if (g(strQ.charAt(i41)) && a(i41, strQ)) {
                            int i43 = 3;
                            while (true) {
                                if (i43 <= 0) {
                                    iB = -1;
                                    break;
                                }
                                int i44 = i41 + i43;
                                if (i44 <= strQ.length()) {
                                    int i45 = i41;
                                    while (true) {
                                        if (i45 >= i44) {
                                            iB = b(strQ, i44, true);
                                            if (iB <= 0) {
                                                break;
                                            }
                                            break;
                                        }
                                        if (!g(strQ.charAt(i45))) {
                                            break;
                                        }
                                        i45++;
                                    }
                                }
                                i43--;
                            }
                            if (iB > 0) {
                                if (sb10 == null) {
                                    sb10 = new StringBuilder(strQ.length() + 32);
                                }
                                sb10.append((CharSequence) strQ, i42, i41);
                                sb10.append(n(strQ.subSequence(i41, iB)));
                                i41 = iB;
                                i42 = i41;
                            }
                        }
                        i41++;
                    }
                    if (sb10 != null) {
                        sb10.append((CharSequence) strQ, i42, strQ.length());
                        strQ = sb10.toString();
                    }
                }
                int i46 = 0;
                int i47 = 0;
                StringBuilder sb11 = null;
                while (i46 < strQ.length()) {
                    if (g(strQ.charAt(i46))) {
                        int i48 = i46;
                        while (i48 < strQ.length() && g(strQ.charAt(i48))) {
                            i48++;
                        }
                        if (a(i46, strQ) && a(i48, strQ)) {
                            if (sb11 == null) {
                                sb11 = new StringBuilder(strQ.length() + 32);
                            }
                            sb11.append((CharSequence) strQ, i47, i46);
                            sb11.append(n(strQ.subSequence(i46, i48)));
                            i47 = i48;
                        }
                        i46 = i48;
                    } else {
                        i46++;
                    }
                }
                if (sb11 != null) {
                    sb11.append((CharSequence) strQ, i47, strQ.length());
                    strQ = sb11.toString();
                }
                String strQ2 = q(strQ);
                int length7 = strQ2.length() - 1;
                int i49 = 0;
                boolean z3 = false;
                while (i49 <= length7) {
                    boolean zH2 = h(strQ2.charAt(!z3 ? i49 : length7));
                    if (z3) {
                        if (!zH2) {
                            break;
                        }
                        length7--;
                    } else if (zH2) {
                        i49++;
                    } else {
                        z3 = true;
                    }
                }
                String string2 = strQ2.subSequence(i49, length7 + 1).toString();
                StringBuilder sb12 = new StringBuilder(string2.length());
                int iE5 = 0;
                while (iE5 < string2.length()) {
                    if (Character.isDigit(string2.charAt(iE5))) {
                        while (iE5 < string2.length() && Character.isDigit(string2.charAt(iE5))) {
                            iE5++;
                        }
                        sb12.append(' ');
                    } else {
                        iE5 = AbstractC3708dj.e(string2, iE5, sb12, iE5, 1);
                    }
                }
                return sb12.toString();
            }
            ?? r2 = r5;
            boolean z4 = z ? 1 : 0;
            i10 += r2 == true ? 1 : 0;
            i9 = i9;
            z = z4 ? 1 : 0;
            i8 = 10;
            r5 = r2 == true ? 1 : 0;
        }
        return str;
    }

    public static String n(CharSequence charSequence) {
        String strR;
        Long lP = p(charSequence);
        return (lP == null || (strR = r(lP.longValue(), true)) == null) ? f(charSequence) : strR;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    public static final String o(String str, char c, String str2) {
        C5911ly1 c5911ly1;
        int iIntValue = 0;
        StringBuilder sb = null;
        int iIntValue2 = 0;
        while (iIntValue < str.length()) {
            if (Character.isDigit(str.charAt(iIntValue)) && a(iIntValue, str)) {
                int i = iIntValue;
                while (i < str.length() && Character.isDigit(str.charAt(i))) {
                    i++;
                }
                int i2 = (i >= str.length() || !h(str.charAt(i))) ? i : i + 1;
                if (i2 < str.length() && str.charAt(i2) == 176) {
                    do {
                        i2++;
                        if (i2 >= str.length()) {
                            break;
                        }
                    } while (h(str.charAt(i2)));
                }
                if (i2 >= str.length() || !Qg3.h(str.charAt(i2), c, true)) {
                    c5911ly1 = null;
                } else {
                    int i3 = i2 + 1;
                    if (a(i3, str)) {
                        c5911ly1 = new C5911ly1(Integer.valueOf(i3), str2);
                    } else {
                        c5911ly1 = null;
                    }
                }
                if (c5911ly1 != null) {
                    if (sb == null) {
                        sb = new StringBuilder(str.length() + 32);
                    }
                    sb.append((CharSequence) str, iIntValue2, iIntValue);
                    sb.append(n(str.subSequence(iIntValue, i)));
                    sb.append(' ');
                    sb.append((String) c5911ly1.P);
                    Number number = (Number) c5911ly1.O;
                    iIntValue2 = number.intValue();
                    iIntValue = number.intValue();
                } else {
                    iIntValue = i;
                }
            } else {
                iIntValue++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, iIntValue2, str.length());
        return sb.toString();
    }

    public static Long p(CharSequence charSequence) {
        long jE = 0;
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != ',') {
                i++;
                if (i > 18) {
                    return null;
                }
                jE = (jE * 10) + ((long) e(cCharAt));
            }
        }
        return Long.valueOf(jE);
    }

    public static String q(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (h(cCharAt)) {
                z = true;
            } else {
                if (z) {
                    if (cCharAt != '.' && cCharAt != ',' && cCharAt != '!' && cCharAt != '?' && cCharAt != ';' && cCharAt != ':' && cCharAt != 2404) {
                        sb.append(' ');
                    }
                    z = false;
                }
                sb.append(cCharAt);
            }
        }
        if (z) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String r(long j, boolean z) {
        C1522Oq0 c1522Oq0 = a;
        if (j == 0) {
            c1522Oq0.getClass();
            return C1522Oq0.b[0];
        }
        if (j < 0) {
            return r(-j, z);
        }
        if (z) {
            c1522Oq0.getClass();
            String str = (String) C1522Oq0.c.get(Long.valueOf(j));
            if (str != null) {
                return str;
            }
        }
        if (j <= 100) {
            c1522Oq0.getClass();
            return j == 100 ? NK.g(C1522Oq0.b[1], " ", C1522Oq0.g) : C1522Oq0.b[(int) j];
        }
        C5498kQ1 c5498kQ1 = new C5498kQ1();
        c5498kQ1.O = j;
        ArrayList arrayList = new ArrayList(5);
        c1522Oq0.getClass();
        s(c5498kQ1, arrayList, 10000000L, C1522Oq0.j);
        s(c5498kQ1, arrayList, 100000L, C1522Oq0.i);
        s(c5498kQ1, arrayList, 1000L, C1522Oq0.h);
        long j2 = c5498kQ1.O;
        if (j2 >= 100) {
            long j3 = j2 / 100;
            c5498kQ1.O = j2 % 100;
            String str2 = j3 == 1 ? C1522Oq0.b[1] : C1522Oq0.b[(int) j3];
            arrayList.add(str2 + " " + C1522Oq0.g);
        }
        long j4 = c5498kQ1.O;
        if (j4 > 0) {
            arrayList.add(C1522Oq0.b[(int) j4]);
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static final void s(C5498kQ1 c5498kQ1, ArrayList arrayList, long j, String str) {
        String strG;
        long j2 = c5498kQ1.O;
        if (j2 < j) {
            return;
        }
        long j3 = j2 / j;
        c5498kQ1.O = j2 % j;
        C1522Oq0 c1522Oq0 = a;
        if (j3 == 1) {
            c1522Oq0.getClass();
            strG = NK.g(C1522Oq0.b[1], " ", str);
        } else if (j3 <= 100) {
            c1522Oq0.getClass();
            strG = NK.g(C1522Oq0.b[(int) j3], " ", str);
        } else {
            strG = NK.g(r(j3, false), " ", str);
        }
        arrayList.add(strG);
    }
}
