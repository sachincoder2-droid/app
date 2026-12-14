package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A80 {
    public static final List a = AbstractC6820pM.i("SEGV_", "BUS_", "ILL_", "FPE_", "TRAP_", "SYS_");

    public static String a(byte[] bArr, C9442z80 c9442z80) {
        int i = c9442z80.d;
        StringBuilder sb = new StringBuilder(Math.min(i, 300));
        int i2 = c9442z80.c;
        int i3 = i + i2;
        while (i2 < i3 && sb.length() < 300) {
            int i4 = bArr[i2] & 255;
            if (32 <= i4 && i4 < 127) {
                sb.append((char) i4);
            }
            i2++;
        }
        return AbstractC6494o8.l(sb);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x011a  */
    public static ArrayList b(byte[] bArr) {
        Object next;
        boolean z;
        int i;
        long j;
        C9442z80 c9442z80;
        Object next2;
        boolean z2;
        Object next3;
        Object next4;
        Object next5;
        long j2;
        int i2;
        Object next6;
        Object next7;
        int i3 = 0;
        ArrayList arrayListD = d(bArr, 0, Math.min(bArr.length, 524288));
        String str = null;
        if (arrayListD == null) {
            return null;
        }
        Iterator it = arrayListD.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C9442z80 c9442z81 = (C9442z80) next;
            if (c9442z81.a == 6 && c9442z81.b == 0) {
                break;
            }
        }
        C9442z80 c9442z82 = (C9442z80) next;
        if (c9442z82 == null) {
            return null;
        }
        Iterator it2 = arrayListD.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            z = true;
            i = 2;
            j = c9442z82.e;
            if (!zHasNext) {
                c9442z80 = null;
                break;
            }
            C9442z80 c9442z83 = (C9442z80) it2.next();
            if (c9442z83.a == 16 && c9442z83.b == 2) {
                int i4 = c9442z83.d;
                int i5 = c9442z83.c;
                ArrayList arrayListD2 = d(bArr, i5, i4 + i5);
                if (arrayListD2 != null) {
                    Iterator it3 = arrayListD2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next6 = null;
                            break;
                        }
                        next6 = it3.next();
                        C9442z80 c9442z84 = (C9442z80) next6;
                        if (c9442z84.a == 1 && c9442z84.b == 0) {
                            break;
                        }
                    }
                    C9442z80 c9442z85 = (C9442z80) next6;
                    if (c9442z85 != null && c9442z85.e == j) {
                        Iterator it4 = arrayListD2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next7 = null;
                                break;
                            }
                            next7 = it4.next();
                            C9442z80 c9442z86 = (C9442z80) next7;
                            if (c9442z86.a == 2 && c9442z86.b == 2) {
                                break;
                            }
                        }
                        c9442z80 = (C9442z80) next7;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (c9442z80 == null) {
            return null;
        }
        int i6 = c9442z80.d;
        int i7 = c9442z80.c;
        ArrayList arrayListD3 = d(bArr, i7, i6 + i7);
        if (arrayListD3 == null) {
            return null;
        }
        Iterator it5 = arrayListD3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            C9442z80 c9442z87 = (C9442z80) next2;
            if (c9442z87.a == 2 && c9442z87.b == 2) {
                break;
            }
        }
        C9442z80 c9442z88 = (C9442z80) next2;
        String strA = c9442z88 != null ? a(bArr, c9442z88) : null;
        if (strA == null) {
            strA = "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it6 = arrayListD3.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            C9442z80 c9442z89 = (C9442z80) it6.next();
            if (c9442z89.b != i) {
                z2 = z;
            } else {
                int i8 = c9442z89.a;
                if (i8 == 7) {
                    String strA2 = a(bArr, c9442z89);
                    if (!(!AbstractC8011tn2.o(strA2))) {
                        strA2 = str;
                    }
                    if (strA2 != null) {
                        arrayList.add("note: ".concat(strA2));
                    }
                }
                if (i8 != 4 || i3 >= 32) {
                    z2 = z;
                } else {
                    int i9 = c9442z89.d;
                    int i10 = c9442z89.c;
                    ArrayList arrayListD4 = d(bArr, i10, i9 + i10);
                    if (arrayListD4 == null) {
                        z2 = z;
                    } else {
                        Iterator it7 = arrayListD4.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it7.next();
                            C9442z80 c9442z810 = (C9442z80) next3;
                            if (c9442z810.a == 4 && c9442z810.b == i) {
                                break;
                            }
                        }
                        C9442z80 c9442z811 = (C9442z80) next3;
                        String strA3 = c9442z811 != null ? a(bArr, c9442z811) : null;
                        if (strA3 == null) {
                            strA3 = "";
                        }
                        Iterator it8 = arrayListD4.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                next4 = null;
                                break;
                            }
                            next4 = it8.next();
                            C9442z80 c9442z812 = (C9442z80) next4;
                            if (c9442z812.a == 6) {
                                i2 = 2;
                                if (c9442z812.b == 2) {
                                    break;
                                }
                            } else {
                                i2 = 2;
                            }
                            i = i2;
                        }
                        C9442z80 c9442z813 = (C9442z80) next4;
                        String strA4 = c9442z813 != null ? a(bArr, c9442z813) : null;
                        if (strA4 == null) {
                            strA4 = "";
                        }
                        if (strA3.length() == 0 && strA4.length() == 0) {
                            z2 = true;
                        } else {
                            if (strA3.length() > 0) {
                                j2 = 0;
                                z2 = true;
                            } else {
                                Iterator it9 = arrayListD4.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        z2 = true;
                                        next5 = null;
                                        break;
                                    }
                                    next5 = it9.next();
                                    C9442z80 c9442z814 = (C9442z80) next5;
                                    z2 = true;
                                    if (c9442z814.a == 1 && c9442z814.b == 0) {
                                        break;
                                    }
                                }
                                C9442z80 c9442z815 = (C9442z80) next5;
                                j2 = c9442z815 != null ? c9442z815.e : 0L;
                            }
                            Integer numValueOf = Integer.valueOf(i3);
                            if (strA3.length() == 0) {
                                strA3 = "?";
                            }
                            String strJ0 = AbstractC5868ln2.j0(strA4, '/', strA4);
                            arrayList.add(String.format("#%02d %s (%s)", Arrays.copyOf(new Object[]{numValueOf, strA3, strJ0.length() != 0 ? strJ0 : "?"}, 3)) + (j2 != 0 ? AbstractC1329Mu.h(" +", Long.toHexString(j2)) : ""));
                            i3++;
                        }
                    }
                }
            }
            z = z2;
            str = null;
            i = 2;
        }
        if (i3 == 0) {
            return null;
        }
        if (strA.length() == 0) {
            strA = "?";
        }
        return AbstractC6552oM.c0(Collections.singletonList("== the other threads =="), AbstractC6552oM.c0(arrayList, Collections.singletonList("== crashed thread: " + ((Object) strA) + " (tid " + j + ") ==")));
    }

    public static String c(byte[] bArr) {
        int i;
        try {
            if (bArr.length == 0) {
                return "";
            }
            int iMin = Math.min(bArr.length, 512);
            for (0; i < iMin; i + 1) {
                int i2 = bArr[i] & 255;
                i = (i2 == 9 || i2 == 10 || i2 == 13 || (i2 >= 32 && i2 != 127)) ? i + 1 : 0;
                return e(6000, bArr);
            }
            if (iMin > 0) {
                String str = new String(bArr, 0, Math.min(bArr.length, 524288), SD.c);
                return (str.length() <= 6000 ? AbstractC5868ln2.s0(str) : AbstractC5868ln2.s0(str.substring(0, 6000))).toString();
            }
            return e(6000, bArr);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ArrayList d(byte[] bArr, int i, int i2) {
        Long lF;
        if (i < 0 || i2 > bArr.length || i > i2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr = {i};
        while (iArr[0] < i2 && arrayList.size() < 20000 && (lF = f(bArr, iArr, i2)) != null) {
            long jLongValue = lF.longValue();
            int i3 = (int) (jLongValue >>> 3);
            int i4 = (int) (jLongValue & 7);
            if (i3 > 0) {
                if (i4 == 0) {
                    Long lF2 = f(bArr, iArr, i2);
                    if (lF2 == null) {
                        break;
                    }
                    arrayList.add(new C9442z80(i3, i4, 0, 0, lF2.longValue()));
                } else if (i4 == 1) {
                    int i5 = iArr[0] + 8;
                    if (i5 > i2) {
                        break;
                    }
                    iArr[0] = i5;
                } else if (i4 == 2) {
                    Long lF3 = f(bArr, iArr, i2);
                    if (lF3 == null) {
                        break;
                    }
                    long jLongValue2 = lF3.longValue();
                    if (jLongValue2 < 0) {
                        break;
                    }
                    int i6 = iArr[0];
                    if (jLongValue2 > i2 - i6) {
                        break;
                    }
                    int i7 = (int) jLongValue2;
                    arrayList.add(new C9442z80(i3, i4, i6, i7, 0L));
                    iArr[0] = iArr[0] + i7;
                } else if (i4 == 5) {
                    int i8 = iArr[0] + 4;
                    if (i8 > i2) {
                        break;
                    }
                    iArr[0] = i8;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00a5 A[SYNTHETIC] */
    public static String e(int i, byte[] bArr) {
        ArrayList<String> arrayListB;
        Iterator it;
        int i2;
        char cCharAt;
        int length;
        ArrayList<String> arrayList = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        StringBuilder sb = new StringBuilder(300);
        int iMin = Math.min(bArr.length, 524288);
        for (int i3 = 0; i3 < iMin; i3++) {
            int i4 = bArr[i3] & 255;
            if (32 > i4 || i4 >= 127) {
                if (sb.length() >= 4) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append((char) i4);
                if (sb.length() >= 300) {
                    AbstractC3708dj.q(sb, arrayList, 0);
                }
            }
        }
        if (sb.length() >= 4) {
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(Math.min(i, 1024));
        HashSet hashSet = new HashSet();
        for (String str : arrayList) {
            if (!AbstractC8011tn2.u(str, "SIG", false) || 6 > (length = str.length()) || length >= 11) {
                it = a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        continue;
                    } else if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                        i2 = 0;
                        while (true) {
                            if (i2 < str.length()) {
                                cCharAt = str.charAt(i2);
                                if (('A' > cCharAt && cCharAt < '[') || cCharAt == '_') {
                                    i2++;
                                }
                            } else if (hashSet.add(str)) {
                                continue;
                            } else {
                                if (str.length() + sb2.length() + 1 <= i) {
                                    break;
                                }
                                sb2.append(str);
                                sb2.append('\n');
                            }
                        }
                    }
                }
            } else {
                int i5 = 0;
                while (true) {
                    if (i5 < str.length()) {
                        char cCharAt2 = str.charAt(i5);
                        if ('A' > cCharAt2 || cCharAt2 >= '[') {
                            it = a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    continue;
                                } else if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < str.length()) {
                                            cCharAt = str.charAt(i2);
                                            if ('A' > cCharAt) {
                                            }
                                            i2++;
                                        }
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                    if (hashSet.add(str)) {
                        continue;
                    } else {
                        if (str.length() + sb2.length() + 1 <= i) {
                            break;
                        }
                        sb2.append(str);
                        sb2.append('\n');
                    }
                }
            }
        }
        try {
            arrayListB = b(bArr);
        } catch (Throwable unused) {
            arrayListB = null;
        }
        if (arrayListB != null) {
            for (String str2 : arrayListB) {
                if (str2.length() + sb2.length() + 1 > i) {
                    break;
                }
                sb2.append(str2);
                sb2.append('\n');
            }
        }
        for (String str3 : arrayList) {
            if (hashSet.add(str3)) {
                if (str3.length() + sb2.length() + 1 > i) {
                    break;
                }
                sb2.append(str3);
                sb2.append('\n');
            }
        }
        return AbstractC6494o8.l(sb2);
    }

    public static Long f(byte[] bArr, int[] iArr, int i) {
        long j = 0;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i3 >= i || i2 > 63) {
                return null;
            }
            iArr[0] = i3 + 1;
            byte b = bArr[i3];
            j |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return Long.valueOf(j);
            }
            i2 += 7;
        }
    }
}
