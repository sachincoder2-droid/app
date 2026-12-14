package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: wC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8656wC0 {
    public static final List a = AbstractC6820pM.i("CLOCK", "SCREEN", "SYSTEM", "SESSION CONTEXT", "PROACTIVE", "USER", "MEMORY", "LANGUAGE REMINDER", "DUET", "CAMERA FACES", "WHATSAPP CHAT", "TOOL KA NATEEJA", "BATTERY", "WHEN YOU SPEAK", "APP NOTE");
    public static final Set b = B52.i("monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "mon", "tue", "tues", "wed", "thu", "thur", "thurs", "fri", "sat", "sun");
    public static final Set c = B52.i("jan", "feb", "mar", "apr", "may", "jun", "jul", "aug", "sep", "sept", "oct", "nov", "dec", "january", "february", "march", "april", "june", "july", "august", "september", "october", "november", "december");
    public static final Set d = B52.i('*', '_', '`', '~', '>', '#', '-', 8226, '\"', 8220, 8216, '\'', '(', 171);
    public static final Set e = B52.i('*', '_', '`', '~', '\"', 8221, 8217, '\'', ')', 187);

    public static int a(String str, int i, boolean z) {
        int i2;
        int iD = d(i, str);
        if (!str.regionMatches(true, iD, "isi ko use karo", 0, 15)) {
            return i;
        }
        while (iD < str.length() && str.charAt(iD) != '\n' && (str.charAt(iD) != '.' || ((i2 = iD + 1) < str.length() && str.charAt(i2) != ' '))) {
            iD++;
        }
        if (iD < str.length()) {
            return str.charAt(iD) == '.' ? iD + 1 : iD;
        }
        if (z) {
            return -2;
        }
        return str.length();
    }

    public static boolean b(StringBuilder sb) {
        int length = sb.length();
        while (length > 0) {
            int i = length - 1;
            if (sb.charAt(i) != ' ' && sb.charAt(i) != '\t') {
                break;
            }
            length--;
        }
        int i2 = length;
        while (i2 > 0) {
            int i3 = i2 - 1;
            if (!d.contains(Character.valueOf(sb.charAt(i3))) && sb.charAt(i3) != ' ' && sb.charAt(i3) != '\t') {
                break;
            }
            i2--;
        }
        while (i2 < length && (sb.charAt(i2) == ' ' || sb.charAt(i2) == '\t')) {
            i2++;
        }
        if (i2 >= length) {
            return false;
        }
        sb.setLength(i2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0358  */
    /* JADX WARN: Code duplicated, block: B:258:0x03d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x03de A[LOOP:5: B:261:0x03de->B:265:0x03f4, LOOP_START, PHI: r15
  0x03de: PHI (r15v11 int) = (r15v9 int), (r15v12 int) binds: [B:260:0x03dc, B:265:0x03f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:263:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f4 A[LOOP:5: B:261:0x03de->B:265:0x03f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:269:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:271:0x0404  */
    /* JADX WARN: Code duplicated, block: B:282:0x0429 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x03f7 A[EDGE_INSN: B:324:0x03f7->B:266:0x03f7 BREAK  A[LOOP:5: B:261:0x03de->B:265:0x03f4], SYNTHETIC] */
    public static String c(String str, boolean z) {
        char c2;
        boolean z2;
        char c3;
        char c4;
        char c5;
        Object next;
        int i;
        int i2;
        int iA;
        int i3;
        int i4;
        int i5;
        char cCharAt;
        char c6 = '[';
        boolean z3 = false;
        char c7 = 6;
        if (AbstractC5868ln2.K(str, '[', 0, false, 6) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i6 = 0;
        boolean z4 = false;
        while (i6 < str.length()) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 == c6) {
                int length = sb.length() - 1;
                while (true) {
                    c3 = ' ';
                    if (length < 0) {
                        break;
                    }
                    if (sb.charAt(length) != ' ' && sb.charAt(length) != '\t') {
                        if (!d.contains(Character.valueOf(sb.charAt(length)))) {
                            char cCharAt3 = sb.charAt(length);
                            if (!Character.isSurrogate(cCharAt3) && ((9728 > cCharAt3 || cCharAt3 >= 10176) && cCharAt3 != 65039 && cCharAt3 != 8205)) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    length--;
                }
                char c8 = '\n';
                if (length < 0 || (cCharAt = sb.charAt(length)) == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == 2404) {
                    int i7 = i6 + 1;
                    while (i7 < str.length() && str.charAt(i7) == ' ') {
                        i7++;
                    }
                    List list = a;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c4 = c8;
                            c5 = c3;
                            next = null;
                            break;
                        }
                        next = it.next();
                        String str2 = (String) next;
                        c4 = c8;
                        int i8 = i7;
                        c5 = c3;
                        if (str.regionMatches(true, i7, str2, 0, str2.length())) {
                            i7 = i8;
                            int length2 = str2.length() + i7;
                            if (length2 >= str.length() || !Character.isLetter(str.charAt(length2))) {
                                break;
                            }
                        } else {
                            i7 = i8;
                        }
                        c8 = c4;
                        c3 = c5;
                    }
                    String str3 = (String) next;
                    int i9 = -1;
                    if (str3 == null) {
                        if (z) {
                            String strSubstring = str.substring(i7);
                            if (strSubstring.length() != 0) {
                                if (!list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            String str4 = (String) it2.next();
                                            if (str4.length() <= strSubstring.length() || !str4.regionMatches(true, 0, strSubstring, 0, strSubstring.length())) {
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = -2;
                            i = -2;
                        }
                        c2 = c7;
                        z2 = false;
                        if (i == i2) {
                            b(sb);
                            break;
                        }
                        if (i > i6) {
                            if (b(sb)) {
                                while (i < str.length()) {
                                    if (!e.contains(Character.valueOf(str.charAt(i)))) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            i6 = i;
                            while (i6 < str.length()) {
                                if (str.charAt(i6) == c5 && str.charAt(i6) != '\t') {
                                    if (!AbstractC8011tn2.o(sb)) {
                                        break;
                                    }
                                    if (str.charAt(i6) != '\n') {
                                        if (str.charAt(i6) != '\r') {
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                                i6++;
                            }
                            z3 = z2;
                            c7 = c2;
                            c6 = '[';
                            z4 = true;
                        } else {
                            sb.append(cCharAt2);
                            i6++;
                            z3 = z2;
                            c7 = c2;
                            c6 = '[';
                        }
                    } else {
                        int length3 = str3.length() + i7;
                        while (true) {
                            if (length3 >= str.length() || str.charAt(length3) == ']') {
                                if (length3 < str.length()) {
                                    int i10 = length3 + 1;
                                    if (str3.equals("CLOCK")) {
                                        int iD = d(i10, str);
                                        int length4 = str.length() - iD;
                                        if (z && 1 <= length4 && length4 < 17) {
                                            if ("abhi ka sahi time".regionMatches(true, 0, str, iD, length4)) {
                                                iA = -2;
                                                c2 = c7;
                                                z2 = false;
                                            }
                                            i = iA;
                                        }
                                        char c9 = ':';
                                        if (str.regionMatches(true, iD, "abhi ka sahi time", 0, 17)) {
                                            int iD2 = d(iD + 17, str);
                                            iD = (iD2 >= str.length() || str.charAt(iD2) != ':') ? iD2 : d(iD2 + 1, str);
                                        }
                                        int i11 = iD;
                                        iA = i11;
                                        boolean z5 = false;
                                        boolean z6 = false;
                                        while (true) {
                                            if (i11 < str.length()) {
                                                char cCharAt4 = str.charAt(i11);
                                                if (Character.isDigit(cCharAt4) && cCharAt4 < 128) {
                                                    while (i11 < str.length() && Character.isDigit(str.charAt(i11))) {
                                                        i11++;
                                                    }
                                                    iA = i11;
                                                    z5 = true;
                                                } else if (cCharAt4 == c9 && z5 && (i5 = i11 + 1) < str.length() && Character.isDigit(str.charAt(i5))) {
                                                    i11 = i5;
                                                    z6 = true;
                                                    c7 = 6;
                                                } else {
                                                    if (cCharAt4 == c9 && z5 && i11 + 1 >= str.length()) {
                                                        if (z) {
                                                            iA = -2;
                                                        }
                                                        z2 = false;
                                                    } else {
                                                        if (cCharAt4 == ',' || cCharAt4 == c5) {
                                                            c2 = 6;
                                                            i11++;
                                                        } else {
                                                            if (Character.isLetter(cCharAt4)) {
                                                                if (cCharAt4 < 128) {
                                                                    int i12 = i11;
                                                                    for (char c10 = 128; i12 < str.length() && Character.isLetter(str.charAt(i12)) && str.charAt(i12) < c10; c10 = 128) {
                                                                        i12++;
                                                                    }
                                                                    if (i12 < str.length() || !z) {
                                                                        String lowerCase = str.substring(i11, i12).toLowerCase(Locale.ROOT);
                                                                        if ((lowerCase.equals("am") || lowerCase.equals("pm")) && z5) {
                                                                            int iD3 = d(i12, str);
                                                                            int i13 = iD3;
                                                                            while (i13 < str.length() && Character.isLetter(str.charAt(i13)) && Character.isUpperCase(str.charAt(i13)) && str.charAt(i13) < 128) {
                                                                                i13++;
                                                                            }
                                                                            if (i13 < str.length() || i13 <= iD3 || !z) {
                                                                                String strSubstring2 = str.substring(iD3, i13);
                                                                                int length5 = strSubstring2.length();
                                                                                c2 = 6;
                                                                                int i14 = (3 > length5 || length5 >= 6 || !(AbstractC5868ln2.N(strSubstring2) == 'T' || strSubstring2.equals("UTC")) || (i13 < str.length() && Character.isLetter(str.charAt(i13)))) ? i12 : i13;
                                                                                int iD4 = d(i14, str);
                                                                                if (iD4 >= str.length() || str.charAt(iD4) != '(') {
                                                                                    z5 = false;
                                                                                    i3 = i14;
                                                                                    i4 = -2;
                                                                                } else {
                                                                                    int i15 = iD4 + 1;
                                                                                    int length6 = str.length() - i15;
                                                                                    if (z && length6 < 3 && "UTC".regionMatches(true, 0, str, i15, length6)) {
                                                                                        i4 = -2;
                                                                                        z5 = false;
                                                                                        i3 = -2;
                                                                                    } else {
                                                                                        if (str.regionMatches(true, i15, "UTC", 0, 3) || str.regionMatches(true, i15, "GMT", 0, 3)) {
                                                                                            z5 = false;
                                                                                            int iK = AbstractC5868ln2.K(str, ')', iD4, false, 4);
                                                                                            if (iK < 0) {
                                                                                                if (z && str.length() - iD4 < 12) {
                                                                                                    i3 = -2;
                                                                                                }
                                                                                            } else if (iK - iD4 <= 12) {
                                                                                                i3 = iK + 1;
                                                                                            }
                                                                                            i4 = -2;
                                                                                        } else {
                                                                                            z5 = false;
                                                                                        }
                                                                                        i3 = i14;
                                                                                        i4 = -2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                i4 = -2;
                                                                                z5 = false;
                                                                                i3 = -2;
                                                                                c2 = 6;
                                                                            }
                                                                            if (i3 == i4) {
                                                                                z2 = z5;
                                                                            } else {
                                                                                if (i3 < str.length() && str.charAt(i3) == '.') {
                                                                                    i3++;
                                                                                }
                                                                                iA = a(str, i3, z);
                                                                            }
                                                                        } else {
                                                                            z5 = false;
                                                                            c2 = 6;
                                                                            if (z6 || !(b.contains(lowerCase) || c.contains(lowerCase))) {
                                                                                iA = a(str, iA, z);
                                                                            } else {
                                                                                i11 = i12;
                                                                                iA = i11;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        z2 = false;
                                                                        iA = -2;
                                                                    }
                                                                }
                                                                z2 = z5;
                                                            }
                                                            z5 = false;
                                                            c2 = 6;
                                                            iA = a(str, iA, z);
                                                            z2 = z5;
                                                        }
                                                        c7 = c2;
                                                        c9 = ':';
                                                    }
                                                    c2 = 6;
                                                }
                                            } else {
                                                c2 = c7;
                                                z2 = false;
                                                iA = (!z || i11 <= i10) ? a(str, iA, z) : -2;
                                            }
                                            i = iA;
                                        }
                                    } else {
                                        i = i10;
                                        c2 = c7;
                                        z2 = false;
                                    }
                                    i2 = -2;
                                } else if (z) {
                                    i9 = -2;
                                }
                                if (i == i2) {
                                    b(sb);
                                    break;
                                }
                                if (i > i6) {
                                    if (b(sb)) {
                                        while (i < str.length()) {
                                            if (!e.contains(Character.valueOf(str.charAt(i)))) {
                                                break;
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                    i6 = i;
                                    while (i6 < str.length()) {
                                        if (str.charAt(i6) == c5) {
                                        }
                                        i6++;
                                    }
                                    z3 = z2;
                                    c7 = c2;
                                    c6 = '[';
                                    z4 = true;
                                } else {
                                    sb.append(cCharAt2);
                                    i6++;
                                    z3 = z2;
                                    c7 = c2;
                                    c6 = '[';
                                }
                            } else if (str.charAt(length3) != c4 && length3 - i6 <= 200) {
                                length3++;
                            }
                        }
                    }
                    i = i9;
                    i2 = -2;
                    c2 = c7;
                    z2 = false;
                    if (i == i2) {
                        b(sb);
                        break;
                    }
                    if (i > i6) {
                        if (b(sb)) {
                            while (i < str.length()) {
                                if (!e.contains(Character.valueOf(str.charAt(i)))) {
                                    break;
                                    break;
                                }
                                i++;
                            }
                        }
                        i6 = i;
                        while (i6 < str.length()) {
                            if (str.charAt(i6) == c5) {
                            }
                            i6++;
                        }
                        z3 = z2;
                        c7 = c2;
                        c6 = '[';
                        z4 = true;
                    } else {
                        sb.append(cCharAt2);
                        i6++;
                        z3 = z2;
                        c7 = c2;
                        c6 = '[';
                    }
                }
            }
            z2 = z3;
            c2 = c7;
            sb.append(cCharAt2);
            i6++;
            z3 = z2;
            c7 = c2;
            c6 = '[';
        }
        return (z4 || sb.length() != str.length()) ? sb.toString() : str;
    }

    public static int d(int i, String str) {
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
            i++;
        }
        return i;
    }
}
