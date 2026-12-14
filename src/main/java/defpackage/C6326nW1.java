package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: nW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6326nW1 {
    public static final C6594oW1 a = C6594oW1.a;
    public static final Set b = B52.i("st", "nd", "rd", "th", "rs", "s");

    public static String a(int i, String str) {
        if (str.length() <= i) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if ('A' <= cCharAt && cCharAt < '[') {
                }
            }
            return d(str);
        }
        return null;
    }

    public static boolean b(char c) {
        return '0' <= c && c < ':';
    }

    public static boolean c(char c) {
        return ('a' <= c && c < '{') || ('A' <= c && c < '[');
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length() * 4);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            int lowerCase = Character.toLowerCase(str.charAt(i)) - 'a';
            if (lowerCase >= 0 && lowerCase < 26) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                a.getClass();
                sb.append(C6594oW1.b[lowerCase]);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:214:0x0376  */
    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [int] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v20, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static C0991Jn0 e(String str, boolean z) {
        char c;
        ?? r13;
        char c2;
        int i;
        String strA;
        ?? r14;
        char c3;
        int type;
        int type2;
        ?? r5;
        String strF;
        int i2;
        char cCharAt;
        int i3;
        char cCharAt2;
        int iF;
        int i4 = 1;
        ?? sb = new StringBuilder(str.length() + 32);
        ArrayList arrayList = new ArrayList(2);
        int length = str.length();
        ?? r7 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            char cCharAt3 = str.charAt(i5);
            if (cCharAt3 == '[' && (iF = f(i5, str)) > i5) {
                sb.append(str, i5, iF);
                i5 = iF;
            } else {
                if (c(cCharAt3) || b(cCharAt3)) {
                    int length2 = str.length();
                    i5 = i5;
                    while (true) {
                        c = '.';
                        if (i5 >= length2) {
                            break;
                        }
                        char cCharAt4 = str.charAt(i5);
                        if (!c(cCharAt4) && !b(cCharAt4)) {
                            if ((cCharAt4 != '.' && cCharAt4 != '_' && cCharAt4 != '-') || (i2 = i5 + 1) >= length2 || ((!c(str.charAt(i2)) && !b(str.charAt(i2))) || (cCharAt4 == '.' && 'A' <= (cCharAt = str.charAt(i2)) && cCharAt < '[' && (i3 = i5 + 2) < length2 && 'a' <= (cCharAt2 = str.charAt(i3)) && cCharAt2 < '{'))) {
                                break;
                            }
                            i5 = i2;
                        } else {
                            i5 += i4;
                        }
                    }
                    ?? Substring = str.substring(i5, i5);
                    int i7 = r7 == true ? 1 : 0;
                    ?? r8 = r7;
                    while (true) {
                        if (i7 >= Substring.length()) {
                            r13 = r8 == true ? 1 : 0;
                            c2 = ' ';
                            i = i4;
                            sb.append(Substring);
                        } else if (c(Substring.charAt(i7))) {
                            int i8 = 6;
                            if (z) {
                                int i9 = r8 == true ? 1 : 0;
                                while (i9 < Substring.length() && b(Substring.charAt(i9))) {
                                    i9 += i4;
                                }
                                if (i9 == 0 || i9 > 6 || Substring.length() != i9 + 2 || Substring.charAt(r8 == true ? 1 : 0) == '0') {
                                    strA = null;
                                } else {
                                    long j = Long.parseLong(Substring.substring(r8 == true ? 1 : 0, i9));
                                    String lowerCase = Substring.substring(i9).toLowerCase(Locale.ROOT);
                                    long j2 = j % 100;
                                    String str2 = "th";
                                    if (11 > j2 || j2 >= 14) {
                                        long j3 = j % 10;
                                        if (j3 == 1) {
                                            str2 = "st";
                                        } else if (j3 == 2) {
                                            str2 = "nd";
                                        } else if (j3 == 3) {
                                            str2 = "rd";
                                        }
                                    }
                                    if (lowerCase.equals(str2)) {
                                        strA = AbstractC1730Qq0.j(j);
                                    } else {
                                        strA = null;
                                    }
                                }
                            } else {
                                strA = null;
                            }
                            int i10 = 8;
                            if (strA == null) {
                                C6594oW1 c6594oW1 = a;
                                c6594oW1.getClass();
                                String str3 = (String) C6594oW1.c.get(Substring.toLowerCase(Locale.ROOT));
                                if (str3 == null) {
                                    int i11 = r8 == true ? 1 : 0;
                                    ?? r9 = r8;
                                    while (true) {
                                        if (i11 >= Substring.length()) {
                                            r14 = r9;
                                            i = i4;
                                            strA = a(5, Substring);
                                            break;
                                        }
                                        if (!c(Substring.charAt(i11))) {
                                            ?? r6 = r9;
                                            while (true) {
                                                if (r6 >= Substring.length()) {
                                                    ArrayList arrayList2 = new ArrayList(3);
                                                    r14 = 0;
                                                    r14 = 0;
                                                    Iterator it = AbstractC5868ln2.d0(Substring, new char[]{'-'}, 0, 6).iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            String strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                                                            strA = strQ.length() > 0 ? strQ : null;
                                                            i = 1;
                                                            break;
                                                        }
                                                        String str4 = (String) it.next();
                                                        if (str4.length() != 0) {
                                                            c6594oW1.getClass();
                                                            String strA2 = (String) C6594oW1.c.get(str4.toLowerCase(Locale.ROOT));
                                                            if (strA2 == null && (strA2 = a(5, str4)) == null) {
                                                                i = 1;
                                                                strA = null;
                                                                break;
                                                            }
                                                            arrayList2.add(strA2);
                                                        }
                                                    }
                                                } else {
                                                    char cCharAt5 = Substring.charAt(r6);
                                                    if (b(cCharAt5) || cCharAt5 == c || cCharAt5 == '_') {
                                                        if (AbstractC5868ln2.K(Substring, c, r9, r9, i8) >= 0) {
                                                            char[] cArr = new char[i4];
                                                            cArr[r9] = c;
                                                            List listD0 = AbstractC5868ln2.d0(Substring, cArr, r9, i8);
                                                            if (!listD0.isEmpty()) {
                                                                Iterator it2 = listD0.iterator();
                                                                while (true) {
                                                                    if (it2.hasNext()) {
                                                                        ?? r10 = (String) it2.next();
                                                                        if (r10.length() != i4 || !c(r10.charAt(r9))) {
                                                                            r5 = r9;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            r5 = i4;
                                                        } else {
                                                            r5 = r9;
                                                        }
                                                        ArrayList arrayList3 = new ArrayList(i10);
                                                        int length3 = Substring.length();
                                                        ?? r15 = r9;
                                                        while (true) {
                                                            if (r15 >= length3) {
                                                                String strQ2 = AbstractC6552oM.Q(arrayList3, " ", null, null, null, 62);
                                                                if (strQ2.length() > 0) {
                                                                    strA = strQ2;
                                                                    break;
                                                                }
                                                            } else {
                                                                char cCharAt6 = Substring.charAt(r15);
                                                                if (c(cCharAt6)) {
                                                                    ?? r16 = r15;
                                                                    while (r16 < length3 && c(Substring.charAt(r16))) {
                                                                        r16 += i4;
                                                                    }
                                                                    String strSubstring = Substring.substring(r15, r16);
                                                                    String lowerCase2 = strSubstring.toLowerCase(Locale.ROOT);
                                                                    if (r15 <= 0 || !b(Substring.charAt(r15 - i4)) || !b.contains(lowerCase2)) {
                                                                        c6594oW1.getClass();
                                                                        String strA3 = (String) C6594oW1.c.get(lowerCase2);
                                                                        if (strA3 == null && (strA3 = a(6, strSubstring)) == null) {
                                                                            strA3 = strSubstring.length() <= 4 ? d(strSubstring) : null;
                                                                            if (strA3 == null) {
                                                                            }
                                                                        }
                                                                        arrayList3.add(strA3);
                                                                        r15 = r16;
                                                                    }
                                                                } else if (b(cCharAt6)) {
                                                                    ?? r17 = r15;
                                                                    while (r17 < length3 && b(Substring.charAt(r17))) {
                                                                        r17 += i4;
                                                                    }
                                                                    String strSubstring2 = Substring.substring(r15, r17);
                                                                    if (strSubstring2.charAt(0) == '0' || strSubstring2.length() > 4) {
                                                                        strF = AbstractC1730Qq0.f(strSubstring2);
                                                                    } else {
                                                                        C1522Oq0 c1522Oq0 = AbstractC1730Qq0.a;
                                                                        strF = AbstractC1730Qq0.r(Long.parseLong(strSubstring2), false);
                                                                    }
                                                                    arrayList3.add(strF);
                                                                    r15 = r17;
                                                                    i4 = 1;
                                                                } else {
                                                                    if (cCharAt6 == '.' && r5 == 0) {
                                                                        c6594oW1.getClass();
                                                                        arrayList3.add("डॉट");
                                                                    }
                                                                    r15++;
                                                                    i4 = 1;
                                                                }
                                                            }
                                                            strA = null;
                                                            break;
                                                        }
                                                        i = 1;
                                                        r14 = 0;
                                                        break;
                                                    }
                                                    r6 += i4;
                                                }
                                            }
                                        } else {
                                            ?? r26 = r9;
                                            int i12 = i4;
                                            i11 += i12;
                                            i8 = 6;
                                            i10 = 8;
                                            c = c;
                                            i4 = i12;
                                            r9 = r26 == true ? 1 : 0;
                                        }
                                    }
                                } else {
                                    strA = str3;
                                    r14 = r8 == true ? 1 : 0;
                                    i = i4;
                                }
                            } else {
                                r14 = r8 == true ? 1 : 0;
                                i = i4;
                            }
                            if (strA != null) {
                                i6 += i;
                                if (sb.length() > 0) {
                                    char cCharAt7 = sb.charAt(sb.length() - i);
                                    if (Character.isLetterOrDigit(cCharAt7) || (type2 = Character.getType(cCharAt7)) == 6 || type2 == 8) {
                                        sb.append(' ');
                                    }
                                }
                                sb.append(strA);
                                if (i5 < length) {
                                    char cCharAt8 = str.charAt(i5);
                                    if (Character.isLetterOrDigit(cCharAt8) || (type = Character.getType(cCharAt8)) == 6 || type == 8) {
                                        c3 = ' ';
                                        sb.append(' ');
                                    } else {
                                        c3 = ' ';
                                    }
                                } else {
                                    c3 = ' ';
                                }
                                r7 = r14 == true ? 1 : 0;
                                i4 = 1;
                                break;
                            }
                            arrayList.add(Substring);
                            sb.append(Substring);
                            c2 = ' ';
                            r13 = r14;
                        } else {
                            boolean z2 = r8 == true ? 1 : 0;
                            int i13 = i4;
                            i7 += i13;
                            c = c;
                            i4 = i13;
                            r8 = z2 ? 1 : 0;
                        }
                        i4 = i;
                        r7 = r13;
                        break;
                    }
                }
                sb.append(cCharAt3);
                i5 += i4;
            }
        }
        return new C0991Jn0(i6, sb.toString(), arrayList);
    }

    public static int f(int i, String str) {
        int i2 = i + 1;
        int i3 = i2;
        while (i3 < str.length() && (c(str.charAt(i3)) || str.charAt(i3) == '_')) {
            i3++;
        }
        return (i3 <= i2 || i3 >= str.length() || str.charAt(i3) != ']') ? i : i3 + 1;
    }
}
