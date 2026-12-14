package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Ku0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1123Ku0 {
    public static final byte[] a = {1, 2, 3};
    public static final LQ1 b = new LQ1("\\s+");

    public static int a(float[] fArr, int i, int i2, byte[] bArr, byte b2) {
        byte b3;
        int i3 = -1;
        float f = Float.NEGATIVE_INFINITY;
        for (int i4 = 0; i4 < i2; i4++) {
            if (b2 == 0 || (b3 = bArr[i4]) == 0 || b3 == b2) {
                float f2 = fArr[i + i4];
                if (i3 < 0 || f2 > f) {
                    i3 = i4;
                    f = f2;
                }
            }
        }
        return i3;
    }

    public static float b(float[] fArr, int i, List list) {
        byte[] bArr;
        int i2 = i + 1;
        if (i <= 0 || fArr.length % i2 != 0) {
            return 0.0f;
        }
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr2[i3] = f((String) AbstractC6552oM.L(i3, list));
        }
        for (int i4 = 0; i4 < i2; i4++) {
            if (bArr2[i4] == 3) {
                int length = fArr.length / i2;
                double d = 0.0d;
                double d2 = 0.0d;
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = 0;
                    while (i6 < i2) {
                        byte b2 = bArr2[i6];
                        if (b2 != 0) {
                            bArr = bArr2;
                            double dExp = Math.exp(fArr[(i5 * i2) + i6]);
                            if (b2 == 3) {
                                d += dExp;
                            } else {
                                d2 += dExp;
                            }
                        } else {
                            bArr = bArr2;
                        }
                        i6++;
                        bArr2 = bArr;
                    }
                }
                double d3 = d2 + d;
                if (d3 > 0.0d) {
                    return (float) (d / d3);
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public static String c(int[] iArr, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i : iArr) {
            String str = (String) AbstractC6552oM.L(i, list);
            if (str != null && (!AbstractC8011tn2.u(str, "<", false) || !AbstractC8011tn2.l(str, ">", false))) {
                sb.append(str);
            }
        }
        return AbstractC5868ln2.s0(b.g(sb.toString().replace((char) 9601, ' '), " ")).toString();
    }

    public static C0915Iu0 d(float[] fArr, int i, List list, C1019Ju0 c1019Ju0) {
        int i2;
        ArrayList arrayList;
        String strQ;
        Set set;
        int i3;
        int i4;
        ArrayList arrayList2;
        byte[] bArr;
        int i5;
        int i6 = i + 1;
        if (i <= 0 || fArr.length % i6 != 0) {
            return null;
        }
        int length = fArr.length / i6;
        byte[] bArr2 = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr2[i7] = f((String) AbstractC6552oM.L(i7, list));
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        for (int i8 = 0; i8 < i6; i8++) {
            if (bArr2[i8] == c1019Ju0.a) {
                for (int i9 = 0; i9 < length; i9++) {
                    int i10 = (i9 * i6) + i8;
                    fArrCopyOf[i10] = fArrCopyOf[i10] - c1019Ju0.b;
                }
            }
        }
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = a(fArrCopyOf, i11 * i6, i6, bArr2, (byte) 0);
        }
        ArrayList arrayList3 = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = -1;
        double dExp = 0.0d;
        while (i13 < length) {
            int i15 = iArr[i13];
            if (i15 == i || i15 == i14 || h((String) AbstractC6552oM.L(i15, list))) {
                i5 = length;
            } else {
                i5 = length;
                dExp = Math.exp(fArr[(i13 * i6) + i15]) + dExp;
                i12++;
                if (arrayList3.isEmpty() || AbstractC5868ln2.f0((CharSequence) list.get(i15), (char) 9601)) {
                    arrayList3.add(new C5911ly1(Integer.valueOf(i13), AbstractC6820pM.k(Integer.valueOf(i15))));
                } else {
                    ((List) ((C5911ly1) AbstractC6552oM.R(arrayList3)).P).add(Integer.valueOf(i15));
                }
            }
            i13++;
            i14 = i15;
            length = i5;
        }
        int i16 = length;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList3.iterator();
        int i17 = 0;
        int i18 = 0;
        while (it.hasNext()) {
            int i19 = i17 + 1;
            C5911ly1 c5911ly1 = (C5911ly1) it.next();
            int iIntValue = ((Number) c5911ly1.O).intValue();
            List list2 = (List) c5911ly1.P;
            int iIntValue2 = i19 < arrayList3.size() ? ((Number) ((C5911ly1) arrayList3.get(i19)).O).intValue() : i16;
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Byte.valueOf(bArr2[((Number) it2.next()).intValue()]));
                it = it;
            }
            Iterator it3 = it;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                if (((Number) obj).byteValue() != 0) {
                    arrayList5.add(obj);
                }
            }
            Set setT0 = AbstractC6552oM.t0(arrayList5);
            if (setT0.size() < 2) {
                strQ = AbstractC6552oM.Q(list2, "", null, null, new C2393Xa(22, list), 30);
                i2 = i6;
                arrayList = arrayList3;
            } else {
                i18++;
                byte[] bArr3 = a;
                int i20 = 0;
                C5911ly1 c5911ly2 = null;
                while (i20 < 3) {
                    byte b2 = bArr3[i20];
                    int i21 = i18;
                    if (setT0.contains(Byte.valueOf(b2))) {
                        StringBuilder sb2 = new StringBuilder();
                        set = setT0;
                        arrayList2 = arrayList3;
                        int i22 = iIntValue;
                        int i23 = -1;
                        double d = 0.0d;
                        while (i22 < iIntValue2) {
                            int i24 = iIntValue2;
                            int i25 = i22 * i6;
                            byte[] bArr4 = bArr3;
                            int iA = a(fArrCopyOf, i25, i6, bArr2, b2);
                            int i26 = i6;
                            byte b3 = b2;
                            d += (double) fArrCopyOf[i25 + iA];
                            if (iA != i && iA != i23 && !h((String) AbstractC6552oM.L(iA, list))) {
                                sb2.append((String) list.get(iA));
                            }
                            i22++;
                            i23 = iA;
                            iIntValue2 = i24;
                            bArr3 = bArr4;
                            i6 = i26;
                            b2 = b3;
                        }
                        i3 = i6;
                        i4 = iIntValue2;
                        bArr = bArr3;
                        Double dValueOf = Double.valueOf(d);
                        C5911ly1 c5911ly3 = new C5911ly1(dValueOf, sb2.toString());
                        if (c5911ly2 == null || dValueOf.doubleValue() > ((Number) c5911ly2.O).doubleValue()) {
                            c5911ly2 = c5911ly3;
                        }
                    } else {
                        set = setT0;
                        i3 = i6;
                        i4 = iIntValue2;
                        arrayList2 = arrayList3;
                        bArr = bArr3;
                    }
                    i20++;
                    i18 = i21;
                    setT0 = set;
                    arrayList3 = arrayList2;
                    iIntValue2 = i4;
                    bArr3 = bArr;
                    i6 = i3;
                }
                i2 = i6;
                arrayList = arrayList3;
                strQ = (String) c5911ly2.P;
            }
            sb.append(' ');
            sb.append(strQ.replace((char) 9601, ' '));
            it = it3;
            i17 = i19;
            arrayList3 = arrayList;
            i6 = i2;
        }
        List listH = b.h(0, sb.toString());
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : listH) {
            if (((String) obj2).length() > 0) {
                arrayList6.add(obj2);
            }
        }
        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList6, 10));
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            arrayList7.add(i((String) it4.next()));
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            if (((String) obj3).length() > 0) {
                arrayList8.add(obj3);
            }
        }
        return new C0915Iu0(AbstractC6552oM.Q(arrayList8, " ", null, null, null, 62), i12 == 0 ? 0.0f : (float) (dExp / ((double) i12)), i18, 56);
    }

    public static ArrayList e(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.v0((String) it.next(), '\r'));
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        for (String str2 : arrayList2) {
            arrayList3.add(AbstractC5868ln2.l0(str2, '\t', str2));
        }
        return arrayList3;
    }

    public static byte f(String str) {
        if (str == null || h(str)) {
            return (byte) 0;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (2304 <= cCharAt && cCharAt < 2432) {
                return (byte) 2;
            }
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt2 = str.charAt(i2);
            if (2432 <= cCharAt2 && cCharAt2 < 2560) {
                return (byte) 3;
            }
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt3 = str.charAt(i3);
            if ('a' <= cCharAt3 && cCharAt3 < '{') {
                return (byte) 1;
            }
        }
        return (byte) 0;
    }

    public static boolean g(List list) {
        String str = (String) AbstractC6552oM.K(list);
        String lowerCase = str != null ? AbstractC5868ln2.l0(str, '-', str).toLowerCase(Locale.ROOT) : null;
        return AbstractC2894ag3.b(lowerCase, "hi") || AbstractC2894ag3.b(lowerCase, "bn");
    }

    public static boolean h(String str) {
        return str == null || (AbstractC8011tn2.u(str, "<", false) && AbstractC8011tn2.l(str, ">", false));
    }

    public static String i(String str) {
        String strSubstring;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                strSubstring = "";
                break;
            }
            char cCharAt = str.charAt(i);
            if ((2304 > cCharAt || cCharAt >= 2308) && ((2362 > cCharAt || cCharAt >= 2384 || cCharAt == 2365) && ((2385 > cCharAt || cCharAt >= 2392) && ((2402 > cCharAt || cCharAt >= 2404) && ((2433 > cCharAt || cCharAt >= 2436) && cCharAt != 2492 && ((2494 > cCharAt || cCharAt >= 2510) && cCharAt != 2519 && (2530 > cCharAt || cCharAt >= 2532))))))) {
                strSubstring = str.substring(i);
                break;
            }
            i++;
        }
        StringBuilder sb = new StringBuilder(strSubstring.length());
        int length2 = strSubstring.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char cCharAt2 = strSubstring.charAt(i2);
            if (!j(cCharAt2) || sb.length() <= 0) {
                sb.append(cCharAt2);
            } else {
                char cCharAt3 = sb.charAt(sb.length() - 1);
                if (cCharAt3 == 2381 || cCharAt3 == 2509) {
                    sb.setLength(sb.length() - 1);
                } else if (!j(cCharAt3)) {
                }
                sb.append(cCharAt2);
            }
        }
        return sb.toString();
    }

    public static boolean j(char c) {
        return (2366 <= c && c < 2381) || (2389 <= c && c < 2392) || ((2402 <= c && c < 2404) || ((2494 <= c && c < 2509) || c == 2519 || (2530 <= c && c < 2532)));
    }
}
