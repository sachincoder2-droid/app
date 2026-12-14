package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: ci3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3439ci3 {
    public static C6986pz0 a;

    public static final int a(HashMap map, ArrayList arrayList, ArrayList arrayList2, String str, String str2) {
        C5911ly1 c5911ly1 = new C5911ly1(str, str2);
        Object objValueOf = map.get(c5911ly1);
        if (objValueOf == null) {
            arrayList.add(str);
            arrayList2.add(str2);
            objValueOf = Integer.valueOf(arrayList.size() - 1);
            map.put(c5911ly1, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public static int b(String str, int i, String str2) {
        int i2;
        int i3;
        char c = 0;
        if (str.equals(str2)) {
            return 0;
        }
        if (Math.abs(str.length() - str2.length()) > i) {
            return i + 1;
        }
        if (str.length() == 0) {
            return str2.length();
        }
        if (str2.length() == 0) {
            return str.length();
        }
        int[] iArr = new int[str2.length() + 1];
        int length = str2.length() + 1;
        int[] iArr2 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr2[i4] = i4;
        }
        int[] iArr3 = new int[str2.length() + 1];
        int length2 = str.length();
        if (1 <= length2) {
            int i5 = 1;
            while (true) {
                iArr3[c] = i5;
                int length3 = str2.length();
                if (1 <= length3) {
                    int i6 = 1;
                    i3 = i5;
                    while (true) {
                        int i7 = i5 - 1;
                        int i8 = i6 - 1;
                        i2 = length2;
                        int iMin = Math.min(iArr2[i6] + 1, Math.min(iArr3[i8] + 1, iArr2[i8] + (str.charAt(i7) == str2.charAt(i8) ? 0 : 1)));
                        if (i5 > 1 && i6 > 1) {
                            char cCharAt = str.charAt(i7);
                            int i9 = i6 - 2;
                            if (cCharAt == str2.charAt(i9) && str.charAt(i5 - 2) == str2.charAt(i8)) {
                                iMin = Math.min(iMin, iArr[i9] + 1);
                            }
                        }
                        iArr3[i6] = iMin;
                        if (iMin < i3) {
                            i3 = iMin;
                        }
                        if (i6 == length3) {
                            break;
                        }
                        i6++;
                        length2 = i2;
                    }
                } else {
                    i2 = length2;
                    i3 = i5;
                }
                if (i3 > i) {
                    return i + 1;
                }
                int i10 = i2;
                if (i5 != i10) {
                    i5++;
                    length2 = i10;
                    c = 0;
                    int[] iArr4 = iArr3;
                    iArr3 = iArr;
                    iArr = iArr2;
                    iArr2 = iArr4;
                } else {
                    iArr2 = iArr3;
                }
            }
        }
        return iArr2[str2.length()];
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(String str, String str2, D12 d12) {
        ZB0 zb0O;
        int type;
        ArrayList arrayListJ = T12.j(str2, d12);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : arrayListJ) {
            if (!Z52.h.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = T12.j(str2, d12);
        }
        if (arrayList.isEmpty() || str.length() == 0) {
            return Q50.O;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<ZB0> arrayList3 = new ArrayList();
        boolean z = false;
        int iCharCount = 0;
        int i = -1;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            byte b = Character.isLetterOrDigit(iCodePointAt) || (type = Character.getType(iCodePointAt)) == 6 || type == 8;
            if (b != false && i < 0) {
                i = iCharCount;
            }
            if (b == false && i >= 0) {
                arrayList3.add(AbstractC9316yf3.o(i, iCharCount));
                i = -1;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        if (i >= 0) {
            arrayList3.add(AbstractC9316yf3.o(i, str.length()));
        }
        for (ZB0 zb0 : arrayList3) {
            int i2 = zb0.O;
            int i3 = zb0.P;
            String strSubstring = str.substring(i2, i3 + 1);
            String strB = T12.b(T12.g(strSubstring, d12));
            if (strB.length() != 0) {
                for (String str3 : arrayList) {
                    if (strB.equals(str3)) {
                        arrayList2.add(zb0);
                    } else {
                        boolean zU = AbstractC8011tn2.u(strB, str3, z);
                        int i4 = zb0.O;
                        if (zU) {
                            int i5 = i4;
                            while (i5 <= i3) {
                                i5++;
                                Set set = T12.a;
                                if (T12.b(T12.g(str.substring(i4, i5), d12)).length() >= str3.length()) {
                                    break;
                                }
                            }
                            while (i5 <= i3) {
                                int i6 = i5 + 1;
                                Set set2 = T12.a;
                                if (!T12.b(T12.g(str.substring(i4, i6), d12)).equals(T12.b(T12.g(str.substring(i4, i5), d12)))) {
                                    break;
                                }
                                i5 = i6;
                            }
                            arrayList2.add(AbstractC9316yf3.o(i4, i5));
                            z = false;
                        } else {
                            if (e(str3, strB, null, null) < 0.66f || str3.length() < 4) {
                                z = false;
                            } else {
                                z = false;
                                z = false;
                                if (!AbstractC5868ln2.x(strB, str3, false)) {
                                    arrayList2.add(zb0);
                                }
                            }
                            if (str3.length() >= 4 && AbstractC5868ln2.x(strB, str3, z)) {
                                Locale locale = Locale.ROOT;
                                int iL = AbstractC5868ln2.L(strSubstring.toLowerCase(locale), AbstractC5868ln2.s0(str2).toString().toLowerCase(locale), z ? 1 : 0, z, 6);
                                if (iL >= 0) {
                                    int i7 = i4 + iL;
                                    zb0O = AbstractC9316yf3.o(i7, AbstractC5868ln2.s0(str2).toString().length() + i7);
                                } else {
                                    zb0O = zb0;
                                }
                                arrayList2.add(zb0O);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!((ZB0) obj2).isEmpty()) {
                    arrayList4.add(obj2);
                }
            }
            List<ZB0> listK0 = AbstractC6552oM.k0(arrayList4, new C9086xo1(27));
            arrayList2 = new ArrayList();
            for (ZB0 zb1 : listK0) {
                ZB0 zb2 = (ZB0) AbstractC6552oM.S(arrayList2);
                if (zb2 != null) {
                    int i8 = zb1.O;
                    int i9 = zb2.P;
                    if (i8 <= i9 + 1) {
                        arrayList2.set(arrayList2.size() - 1, new ZB0(zb2.O, Math.max(i9, zb1.P), 1));
                    }
                }
                arrayList2.add(zb1);
            }
        }
        return arrayList2;
    }

    public static float e(String str, String str2, String str3, String str4) {
        int iMax;
        int iMin;
        int iB;
        float fMax = 0.0f;
        if (str.length() == 0 || str2.length() == 0) {
            return 0.0f;
        }
        if (str.equals(str2)) {
            return 1.0f;
        }
        int length = str.length();
        int length2 = str2.length();
        if (length2 > length && AbstractC8011tn2.u(str2, str, false)) {
            if (length == 1) {
                return 0.55f;
            }
            return 0.8f + ((length * 0.12f) / length2);
        }
        int i = 3;
        if (length <= 3) {
            i = 0;
        } else if (length <= 5) {
            i = 1;
        } else if (length <= 8) {
            i = 2;
        }
        if (i > 0 && Math.abs(length - length2) <= i && (iB = b(str, i, str2)) <= i) {
            fMax = 0.86f - (iB * 0.1f);
        }
        if (i > 0 && length2 > length && ((str.charAt(0) == str2.charAt(0) || (length > 1 && str.charAt(0) == str2.charAt(1) && str.charAt(1) == str2.charAt(0))) && (iMax = Math.max(2, length - 1)) <= (iMin = Math.min(length2 - 1, length + 1)))) {
            while (true) {
                int iB2 = b(str, i, str2.substring(0, iMax));
                if (1 <= iB2 && iB2 <= i) {
                    fMax = Math.max(fMax, 0.76f - ((iB2 - 1) * 0.1f));
                }
                if (iMax == iMin) {
                    break;
                }
                iMax++;
            }
        }
        if (length >= 4 && length2 > length && AbstractC5868ln2.x(str2, str, false)) {
            fMax = Math.max(fMax, 0.62f);
        }
        if (str3 == null) {
            return fMax;
        }
        if (str4 == null) {
            str4 = T12.h(str2);
        }
        return str4.equals(str3) ? Math.max(fMax, 0.7f) : fMax;
    }
}
