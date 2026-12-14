package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qd3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7163qd3 {
    public static C6627od3 a;
    public static C6986pz0 b;
    public static C6986pz0 c;

    /* JADX WARN: Code duplicated, block: B:116:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:134:0x0200  */
    /* JADX WARN: Code duplicated, block: B:136:0x0204  */
    /* JADX WARN: Code duplicated, block: B:140:0x0213  */
    /* JADX WARN: Code duplicated, block: B:143:0x0222  */
    /* JADX WARN: Code duplicated, block: B:159:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0169  */
    /* JADX WARN: Code duplicated, block: B:91:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0179  */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x0182  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r2v33, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static OJ1 a(String str) {
        int i;
        char c2;
        int i2;
        Object obj;
        String str2;
        int i3;
        String str3;
        int iIntValue;
        String str4;
        int i4;
        int i5;
        long j;
        int i6;
        long j2;
        int i7;
        ?? r4;
        Integer numJ;
        Integer numJ2;
        int lowerCase;
        int i8;
        boolean z;
        ?? r2;
        int i9;
        char c3 = 7;
        int i10 = 1;
        boolean z2 = false;
        List listO = AbstractC0094Ax.o("\\s+", 0, AbstractC5868ln2.s0(str).toString());
        OJ1 oj1 = null;
        if (listO.size() < 2) {
            return null;
        }
        OJ1 oj2 = new OJ1();
        int i11 = 6;
        List listD0 = AbstractC5868ln2.d0((CharSequence) listO.get(0), new char[]{'/'}, 0, 6);
        if (listD0.size() != 8) {
            return null;
        }
        int[] iArr = new int[2];
        Iterator it = listD0.iterator();
        int i12 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            int[] iArr2 = oj2.h;
            ?? r0 = oj2.a;
            if (!zHasNext) {
                int i13 = i10;
                if (iArr[z2 ? 1 : 0 ? 1 : 0] != i13 || iArr[i13] != i13) {
                    return null;
                }
                String str5 = (String) listO.get(i13);
                if (AbstractC2894ag3.b(str5, "w")) {
                    i = 0;
                } else {
                    if (!AbstractC2894ag3.b(str5, "b")) {
                        return null;
                    }
                    i = 1;
                }
                oj2.b = i;
                String str6 = (String) (2 <= AbstractC6820pM.f(listO) ? listO.get(2) : "-");
                if (AbstractC5868ln2.y(str6, 'K')) {
                    c2 = 4;
                    if (r0[4] == 6 && r0[7] == 4) {
                        i2 = 1;
                    }
                    if (AbstractC5868ln2.y(str6, 'Q') && r0[c2] == 6 && r0[0] == c2) {
                        i2 |= 2;
                    }
                    if (AbstractC5868ln2.y(str6, 'k') && r0[60] == 14 && r0[63] == 12) {
                        i2 |= 4;
                    }
                    if (AbstractC5868ln2.y(str6, 'q') && r0[60] == 14 && r0[56] == 12) {
                        i2 |= 8;
                    }
                    oj2.c = i2;
                    if (3 <= AbstractC6820pM.f(listO)) {
                        obj = listO.get(3);
                    } else {
                        obj = "-";
                    }
                    str2 = (String) obj;
                    i3 = -1;
                    if (!AbstractC2894ag3.b(str2, "-")) {
                        if (str2.length() != 2) {
                            i8 = -1;
                        } else {
                            lowerCase = Character.toLowerCase(str2.charAt(0)) - 'a';
                            int iCharAt = str2.charAt(1) - '1';
                            if (lowerCase >= 0 || lowerCase >= 8 || iCharAt < 0 || iCharAt >= 8) {
                                i8 = -1;
                            } else {
                                i8 = (iCharAt * 8) + lowerCase;
                            }
                        }
                        if (i8 >= 0 && oj2.c(i8, oj2.b)) {
                            i3 = i8;
                        }
                    }
                    oj2.d = i3;
                    str3 = (String) AbstractC6552oM.L(4, listO);
                    if (str3 != null || (numJ2 = AbstractC7743sn2.j(10, str3)) == null || (iIntValue = numJ2.intValue()) < 0) {
                        iIntValue = 0;
                    }
                    oj2.e = iIntValue;
                    str4 = (String) AbstractC6552oM.L(5, listO);
                    if (str4 != null || (numJ = AbstractC7743sn2.j(10, str4)) == null) {
                        i4 = 1;
                    } else {
                        int iIntValue2 = numJ.intValue();
                        i4 = iIntValue2 < 1 ? 1 : iIntValue2;
                    }
                    oj2.f = i4;
                    i5 = oj2.b;
                    if (oj2.a(iArr2[i5 ^ 1], i5)) {
                        return null;
                    }
                    j = 0;
                    for (i6 = 0; i6 < 64; i6++) {
                        r4 = r0[i6];
                        if (r4 != 0) {
                            j ^= AbstractC7139qY2.b[r4][i6];
                        }
                    }
                    if (oj2.b == 1) {
                        j ^= AbstractC7139qY2.c;
                    }
                    j2 = j ^ AbstractC7139qY2.d[oj2.c];
                    i7 = oj2.d;
                    if (i7 >= 0) {
                        j2 ^= AbstractC7139qY2.e[i7 & 7];
                    }
                    oj2.g = j2;
                    oj2.p[0] = j2;
                    oj2.q = 1;
                    return oj2;
                }
                c2 = 4;
                i2 = 0;
                if (AbstractC5868ln2.y(str6, 'Q')) {
                    i2 |= 2;
                }
                if (AbstractC5868ln2.y(str6, 'k')) {
                    i2 |= 4;
                }
                if (AbstractC5868ln2.y(str6, 'q')) {
                    i2 |= 8;
                }
                oj2.c = i2;
                if (3 <= AbstractC6820pM.f(listO)) {
                    obj = listO.get(3);
                } else {
                    obj = "-";
                }
                str2 = (String) obj;
                i3 = -1;
                if (!AbstractC2894ag3.b(str2, "-")) {
                    if (str2.length() != 2) {
                        i8 = -1;
                    } else {
                        lowerCase = Character.toLowerCase(str2.charAt(0)) - 'a';
                        int iCharAt2 = str2.charAt(1) - '1';
                        if (lowerCase >= 0) {
                            i8 = -1;
                        } else {
                            i8 = -1;
                        }
                    }
                    if (i8 >= 0) {
                        i3 = i8;
                    }
                }
                oj2.d = i3;
                str3 = (String) AbstractC6552oM.L(4, listO);
                if (str3 != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                oj2.e = iIntValue;
                str4 = (String) AbstractC6552oM.L(5, listO);
                if (str4 != null) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                oj2.f = i4;
                i5 = oj2.b;
                if (oj2.a(iArr2[i5 ^ 1], i5)) {
                    return null;
                }
                j = 0;
                while (i6 < 64) {
                    r4 = r0[i6];
                    if (r4 != 0) {
                        j ^= AbstractC7139qY2.b[r4][i6];
                    }
                }
                if (oj2.b == 1) {
                    j ^= AbstractC7139qY2.c;
                }
                j2 = j ^ AbstractC7139qY2.d[oj2.c];
                i7 = oj2.d;
                if (i7 >= 0) {
                    j2 ^= AbstractC7139qY2.e[i7 & 7];
                }
                oj2.g = j2;
                oj2.p[0] = j2;
                oj2.q = 1;
                return oj2;
            }
            int i14 = i12 + 1;
            String str7 = (String) it.next();
            int i15 = 7 - i12;
            int length = str7.length();
            int i16 = z2 ? 1 : 0;
            int i17 = i16;
            ?? r7 = z2;
            while (i16 < length) {
                char cCharAt = str7.charAt(i16);
                if (Character.isDigit(cCharAt)) {
                    i17 = (cCharAt - '0') + i17;
                    i9 = 1;
                } else {
                    if (i17 > c3) {
                        return oj1;
                    }
                    int iK = AbstractC5868ln2.K(" pnbrqk", Character.toLowerCase(cCharAt), r7, r7, i11);
                    if (iK <= 0) {
                        r2 = r7;
                        z = true;
                    } else {
                        z = true;
                        r2 = iK | ((!Character.isUpperCase(cCharAt) ? 1 : 0) << 3);
                    }
                    if (r2 == 0) {
                        return null;
                    }
                    int i18 = r2 & 7;
                    if (i18 == z && (i15 == 0 || i15 == 7)) {
                        return null;
                    }
                    int i19 = (i15 * 8) + i17;
                    r0[i19] = r2;
                    if (i18 == 6) {
                        int i20 = r2 >> 3;
                        i9 = 1;
                        iArr[i20] = iArr[i20] + 1;
                        iArr2[i20] = i19;
                    } else {
                        i9 = 1;
                    }
                    i17 += i9;
                }
                i16 += i9;
                c3 = 7;
                r7 = 0;
                oj1 = null;
                i11 = 6;
            }
            if (i17 != 8) {
                return null;
            }
            i10 = 1;
            i12 = i14;
            c3 = 7;
            z2 = false;
            oj1 = null;
            i11 = 6;
        }
    }

    public static NY b(C4273fq1 c4273fq1, LT1 lt1) {
        Object nu1;
        Object obj = null;
        try {
            GU1 gu1F = c4273fq1.b(lt1).f();
            try {
                Integer numValueOf = Integer.valueOf(gu1F.R);
                try {
                    C6026mO1 c6026mO1 = gu1F.U;
                    nu1 = c6026mO1 != null ? c6026mO1.y() : null;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                NY ny = new NY(10, numValueOf, (String) nu1);
                AbstractC8254uh3.a(gu1F, null);
                return ny;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(gu1F, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return new NY(10, obj, obj);
        }
    }
}
