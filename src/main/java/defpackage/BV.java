package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BV {
    public static final LQ1 a;

    static {
        new C1018Ju(null, null, 0, false, 15);
        a = new LQ1("\\s+");
    }

    public static void a(HashMap map, C9535zV c9535zV, double d, double d2) {
        AV av = (AV) map.get(c9535zV);
        if (av == null) {
            map.put(c9535zV, new AV(d, d2));
        } else {
            av.a = c(av.a, d);
            av.b = c(av.b, d2);
        }
    }

    public static int b(double[] dArr, int i, int[] iArr, int i2) {
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr2[i3] = -1;
        }
        int length = dArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            double d = dArr[i5];
            if (i4 < i2) {
                int i6 = i4;
                while (i6 > 0) {
                    int i7 = iArr2[i6 - 1];
                    if (dArr[i7] >= d) {
                        break;
                    }
                    iArr2[i6] = i7;
                    i6--;
                }
                iArr2[i6] = i5;
                i4++;
            } else {
                int i8 = i2 - 1;
                if (d > dArr[iArr2[i8]]) {
                    while (i8 > 0) {
                        int i9 = iArr2[i8 - 1];
                        if (dArr[i9] >= d) {
                            break;
                        }
                        iArr2[i8] = i9;
                        i8--;
                    }
                    iArr2[i8] = i5;
                }
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            int i12 = iArr2[i11];
            if (i12 != i && dArr[i12] > -9.0d) {
                iArr[i10] = i12;
                i10++;
            }
        }
        return i10;
    }

    public static double c(double d, double d2) {
        return d > d2 ? Math.log1p(Math.exp(d2 - d)) + d : d2 + Math.log1p(Math.exp(d - d2));
    }

    public static final C9535zV d(List list, C3718dl1 c3718dl1, double d, double d2, PV2 pv2, AbstractC7797t03 abstractC7797t03, C9535zV c9535zV, int i, boolean z) {
        int i2;
        double d3;
        double dMin;
        String str = (String) AbstractC6552oM.L(i, list);
        if (str == null || AbstractC8011tn2.u(str, "<", false)) {
            return null;
        }
        int length = str.length();
        double d4 = c9535zV.i;
        int i3 = c9535zV.h;
        double d5 = c9535zV.f;
        String str2 = c9535zV.c;
        if (length <= 0 || str.charAt(0) != 9601) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (c3718dl1 == null) {
                return new C9535zV(c9535zV, i, AbstractC3708dj.j(str2, lowerCase), c9535zV.d, c9535zV.e, c9535zV.f, c9535zV.g, 384);
            }
            int iA = i3 >= 0 ? c3718dl1.a(i3, lowerCase) : -1;
            if (iA <= 0) {
                if (z) {
                    return null;
                }
                return new C9535zV(c9535zV, i, AbstractC3708dj.j(str2, lowerCase), c9535zV.d, c9535zV.e, d5 - d4, c9535zV.g, -1, 0.0d);
            }
            int length2 = lowerCase.length();
            c3718dl1.e.getClass();
            double dMin2 = Math.min(2.1d, (0.35d * ((double) length2)) + d4);
            return new C9535zV(c9535zV, i, AbstractC3708dj.j(str2, lowerCase), c9535zV.d, c9535zV.e, (dMin2 - d4) + d5, c9535zV.g, iA, dMin2);
        }
        String lowerCase2 = str.substring(1).toLowerCase(Locale.ROOT);
        double d6 = 0.0d;
        if (c3718dl1 != null) {
            int iA2 = c3718dl1.a(0, lowerCase2);
            if (iA2 > 0) {
                int length3 = lowerCase2.length();
                c3718dl1.e.getClass();
                dMin = Math.min(2.1d, (0.35d * ((double) length3)) + 0.0d);
            } else {
                dMin = 0.0d;
            }
            if (z && iA2 <= 0) {
                return null;
            }
            i2 = iA2;
            d3 = dMin;
        } else {
            i2 = 0;
            d3 = 0.0d;
        }
        if (str2.length() <= 0) {
            return new C9535zV(c9535zV, i, lowerCase2, c9535zV.d, c9535zV.e, d5 + d3, c9535zV.g, i2, d3);
        }
        int i4 = PV2.l;
        long jA = Hg3.a(str2);
        double dF = (f(c3718dl1, pv2, abstractC7797t03, c9535zV, jA) * d) + d5 + d2;
        if (c3718dl1 != null) {
            if (i3 <= 0 || !c3718dl1.c[i3]) {
                d6 = -d4;
            } else {
                c3718dl1.e.getClass();
                d6 = 1.0d;
            }
        }
        return new C9535zV(c9535zV, i, lowerCase2, c9535zV.e, jA, d6 + dF + d3, Math.min(2, c9535zV.g + 1), i2, d3);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:158:0x04de  */
    /* JADX WARN: Code duplicated, block: B:159:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:162:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:163:0x04ec  */
    public static C8999xV e(float[] fArr, int i, List list, PV2 pv2, float[] fArr2, C1018Ju c1018Ju) {
        ArrayList arrayList;
        float[] fArr3;
        int i2;
        int i3;
        double d;
        int i4;
        int i5;
        ArrayList arrayList2;
        int i6;
        int i7;
        double d2;
        double d3;
        int i8;
        int i9;
        double[] dArr;
        AV av;
        int i10;
        C9535zV c9535zV;
        int i11;
        int i12;
        double[] dArr2;
        int i13;
        double d4;
        float[] fArr4 = fArr;
        int i14 = i;
        int i15 = 1;
        double d5 = pv2.a;
        double d6 = pv2.b;
        int i16 = i14 + 1;
        int[] iArr = null;
        if (i14 <= 0 || fArr4.length % i16 != 0) {
            return null;
        }
        int length = fArr4.length / i16;
        C3718dl1 c3718dl1 = (C3718dl1) c1018Ju.c;
        C3718dl1 c3718dl2 = (c3718dl1 == null || c3718dl1.d <= 0) ? null : c3718dl1;
        c1018Ju.getClass();
        C9535zV c9535zV2 = new C9535zV(null, -1, "", PV2.k, PV2.k, 0.0d, 0, 448);
        HashMap map = new HashMap();
        double d7 = d6;
        double d8 = -1.0E30d;
        map.put(c9535zV2, new AV(0.0d, -1.0E30d));
        double[] dArr3 = new double[i16];
        HashMap map2 = map;
        int i17 = c3718dl2 != null ? 32 : 16;
        int[] iArr2 = new int[i17];
        int i18 = 0;
        while (i18 < length) {
            int i19 = i18 * i16;
            for (int i20 = 0; i20 < i16; i20 += i15) {
                dArr3[i20] = fArr4[i19 + i20] - fArr2[i20];
            }
            int iB = b(dArr3, i14, iArr2, 16);
            double d9 = dArr3[i14];
            HashMap map3 = new HashMap((iB + 2) * map2.size());
            for (Map.Entry entry : map2.entrySet()) {
                C9535zV c9535zV3 = (C9535zV) entry.getKey();
                AV av2 = (AV) entry.getValue();
                int i21 = i18;
                int i22 = i17;
                double dC = c(av2.a, av2.b);
                a(map3, c9535zV3, dC + d9, -1.0E30d);
                int i23 = c9535zV3.b;
                int i24 = 0;
                while (i24 < iB) {
                    int i25 = i16;
                    int i26 = iArr2[i24];
                    double d10 = dArr3[i26];
                    if (AbstractC6552oM.L(i26, list) != null) {
                        if (i26 == i23) {
                            a(map3, c9535zV3, -1.0E30d, av2.b + d10);
                            d4 = av2.a + d10;
                        } else {
                            d4 = dC + d10;
                        }
                        if (d4 > -5.0E29d) {
                            map3 = map3;
                            length = length;
                            av2 = av2;
                            iB = iB;
                            d7 = d7;
                            d5 = d5;
                            c9535zV3 = c9535zV3;
                            dArr3 = dArr3;
                            c3718dl2 = c3718dl2;
                            dC = dC;
                            iArr2 = iArr2;
                            C9535zV c9535zVD = d(list, c3718dl2, d5, d7, pv2, null, c9535zV3, i26, false);
                            if (c9535zVD != null) {
                                a(map3, c9535zVD, -1.0E30d, d4);
                            }
                        }
                        i24++;
                        iArr2 = iArr2;
                        iB = iB;
                        map3 = map3;
                        av2 = av2;
                        c9535zV3 = c9535zV3;
                        i16 = i25;
                        length = length;
                        d7 = d7;
                        d5 = d5;
                        dArr3 = dArr3;
                        c3718dl2 = c3718dl2;
                        dC = dC;
                        list = list;
                    }
                    i24++;
                    iArr2 = iArr2;
                    iB = iB;
                    map3 = map3;
                    av2 = av2;
                    c9535zV3 = c9535zV3;
                    i16 = i25;
                    length = length;
                    d7 = d7;
                    d5 = d5;
                    dArr3 = dArr3;
                    c3718dl2 = c3718dl2;
                    dC = dC;
                    list = list;
                }
                list = list;
                i17 = i22;
                i18 = i21;
                d7 = d7;
                i15 = 1;
            }
            HashMap map4 = map3;
            int i27 = length;
            int i28 = iB;
            double d11 = d5;
            int i29 = i16;
            double[] dArr4 = dArr3;
            int[] iArr3 = iArr2;
            int i30 = i18;
            int i31 = i17;
            double d12 = d7;
            int i32 = i15;
            C3718dl1 c3718dl3 = c3718dl2;
            if (c3718dl3 != null) {
                int i33 = i31;
                double[] dArr5 = dArr4;
                int iB2 = b(dArr5, i, iArr3, i33);
                if (iB2 > i28) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        C9535zV c9535zV4 = (C9535zV) entry2.getKey();
                        AV av3 = (AV) entry2.getValue();
                        double dC2 = c(av3.a, av3.b);
                        int i34 = i28;
                        while (i34 < iB2) {
                            int i35 = iArr3[i34];
                            double d13 = i35 == c9535zV4.b ? av3.a + dArr5[i35] : dC2 + dArr5[i35];
                            if (d13 > -5.0E29d) {
                                av = av3;
                                i10 = i34;
                                c9535zV = c9535zV4;
                                i11 = iB2;
                                i12 = i33;
                                dArr2 = dArr5;
                                i13 = i32;
                                C9535zV c9535zVD2 = d(list, c3718dl3, d11, d12, pv2, null, c9535zV, i35, true);
                                if (c9535zVD2 != null) {
                                    a(map4, c9535zVD2, -1.0E30d, d13);
                                }
                            } else {
                                av = av3;
                                i10 = i34;
                                c9535zV = c9535zV4;
                                i11 = iB2;
                                i12 = i33;
                                dArr2 = dArr5;
                                i13 = i32;
                            }
                            i34 = i10 + 1;
                            i32 = i13;
                            av3 = av;
                            c9535zV4 = c9535zV;
                            iB2 = i11;
                            i33 = i12;
                            dArr5 = dArr2;
                        }
                    }
                }
                i9 = i33;
                dArr = dArr5;
                i8 = i32;
            } else {
                i8 = i32;
                i9 = i31;
                dArr = dArr4;
            }
            if (map4.size() <= 24) {
                map2 = map4;
            } else {
                List<Map.Entry> listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(map4.entrySet(), new BT(3)), 24);
                HashMap map5 = new HashMap(48);
                for (Map.Entry entry3 : listL0) {
                    map5.put(entry3.getKey(), entry3.getValue());
                }
                map2 = map5;
            }
            iArr2 = iArr3;
            i15 = i8;
            c3718dl2 = c3718dl3;
            i14 = i;
            d8 = -1.0E30d;
            i17 = i9;
            i16 = i29;
            length = i27;
            dArr3 = dArr;
            d7 = d12;
            d5 = d11;
            fArr4 = fArr;
            i18 = i30 + 1;
        }
        int i36 = i14;
        double d14 = d5;
        int i37 = i16;
        int i38 = i15;
        C3718dl1 c3718dl4 = c3718dl2;
        double d15 = d7;
        double d16 = d8;
        ArrayList arrayList3 = new ArrayList(map2.size());
        for (Map.Entry entry4 : map2.entrySet()) {
            C9535zV c9535zV5 = (C9535zV) entry4.getKey();
            AV av4 = (AV) entry4.getValue();
            double dC3 = c(av4.a, av4.b) + c9535zV5.f;
            String str = c9535zV5.c;
            if (str.length() > 0) {
                int i39 = PV2.l;
                double dF = (f(c3718dl4, pv2, null, c9535zV5, Hg3.a(str)) * d14) + d15;
                if (c3718dl4 == null) {
                    d3 = 0.0d;
                } else {
                    int i40 = c9535zV5.h;
                    if (i40 <= 0 || !c3718dl4.c[i40]) {
                        d3 = -c9535zV5.i;
                    } else {
                        c3718dl4.e.getClass();
                        d3 = 1.0d;
                    }
                }
                dC3 += d3 + dF;
            }
            arrayList3.add(new C5911ly1(c9535zV5, Double.valueOf(dC3)));
        }
        List<C5911ly1> listK0 = AbstractC6552oM.k0(arrayList3, new BT(4));
        int iMax = Math.max(i38, c1018Ju.a);
        ArrayList arrayList4 = new ArrayList(iMax);
        HashSet hashSet = new HashSet();
        for (C5911ly1 c5911ly1 : listK0) {
            double dDoubleValue = ((Number) c5911ly1.P).doubleValue();
            ArrayList arrayList5 = new ArrayList();
            for (C9535zV c9535zV6 = (C9535zV) c5911ly1.O; c9535zV6 != null; c9535zV6 = c9535zV6.a) {
                int i41 = c9535zV6.b;
                if (i41 < 0) {
                    break;
                }
                arrayList5.add(Integer.valueOf(i41));
            }
            Collections.reverse(arrayList5);
            int[] iArrP0 = AbstractC6552oM.p0(arrayList5);
            StringBuilder sb = new StringBuilder();
            int length2 = iArrP0.length;
            for (int i42 = 0; i42 < length2; i42 += i38) {
                sb.append((String) list.get(iArrP0[i42]));
            }
            List listH = a.h(0, AbstractC5868ln2.s0(sb.toString().replace((char) 9601, ' ')).toString());
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : listH) {
                if (((String) obj).length() > 0) {
                    arrayList6.add(obj);
                }
            }
            String strQ = AbstractC6552oM.Q(arrayList6, " ", null, null, null, 62);
            if (arrayList4.isEmpty()) {
                iArr = iArrP0;
            }
            if (((arrayList4.isEmpty() ? 1 : 0) ^ i38) == 0 || (strQ.length() != 0 && hashSet.add(strQ))) {
                hashSet.add(strQ);
                arrayList4.add(new C9267yV(strQ, dDoubleValue));
                if (arrayList4.size() >= iMax) {
                    break;
                }
            }
        }
        int[] iArr4 = iArr;
        if (!c1018Ju.b || iArr4 == null) {
            arrayList = arrayList4;
            fArr3 = new float[0];
        } else {
            int length3 = fArr.length / i37;
            int length4 = iArr4.length;
            if (length4 == 0 || length3 == 0) {
                arrayList = arrayList4;
                fArr3 = new float[0];
            } else {
                int i43 = length4 * 2;
                int i44 = i43 + 1;
                double[] dArr6 = new double[i44];
                for (int i45 = 0; i45 < i44; i45 += i38) {
                    dArr6[i45] = d16;
                }
                double[] dArr7 = new double[i44];
                byte[] bArr = new byte[length3 * i44];
                dArr6[0] = fArr[i36];
                dArr6[i38] = fArr[iArr4[0]];
                int i46 = i38;
                while (i46 < length3) {
                    int i47 = i46 * i37;
                    int i48 = 0;
                    while (i48 < i44) {
                        double d17 = dArr6[i48];
                        if (i48 >= i38) {
                            d = dArr6[i48 - 1];
                            if (d > d17) {
                                i5 = i38;
                                i4 = 3;
                            } else {
                                d = d17;
                                i4 = 3;
                                i5 = 0;
                            }
                        } else {
                            d = d17;
                            i4 = 3;
                            i5 = 0;
                        }
                        if (i48 < i4 || i48 % 2 != 1) {
                            arrayList2 = arrayList4;
                        } else {
                            int i49 = i48 / 2;
                            arrayList2 = arrayList4;
                            if (iArr4[i49] != iArr4[i49 - 1]) {
                                double d18 = dArr6[i48 - 2];
                                if (d18 > d) {
                                    i6 = 2;
                                    d = d18;
                                }
                            }
                            if (i48 % 2 == 0) {
                                i7 = i;
                            } else {
                                i7 = iArr4[i48 / 2];
                            }
                            if (d <= -5.0E29d) {
                                d2 = d16;
                            } else {
                                d2 = d + ((double) fArr[i7 + i47]);
                            }
                            dArr7[i48] = d2;
                            bArr[(i46 * i44) + i48] = (byte) i6;
                            i38 = 1;
                            i48++;
                            arrayList4 = arrayList2;
                        }
                        i6 = i5;
                        if (i48 % 2 == 0) {
                            i7 = i;
                        } else {
                            i7 = iArr4[i48 / 2];
                        }
                        if (d <= -5.0E29d) {
                            d2 = d16;
                        } else {
                            d2 = d + ((double) fArr[i7 + i47]);
                        }
                        dArr7[i48] = d2;
                        bArr[(i46 * i44) + i48] = (byte) i6;
                        i38 = 1;
                        i48++;
                        arrayList4 = arrayList2;
                    }
                    i46 += i38;
                    double[] dArr8 = dArr7;
                    dArr7 = dArr6;
                    dArr6 = dArr8;
                }
                arrayList = arrayList4;
                if (i44 >= 2) {
                    i2 = -1;
                    int i50 = i43 - 1;
                    if (dArr6[i50] > dArr6[i43]) {
                        i43 = i50;
                    }
                } else {
                    i2 = -1;
                }
                if (dArr6[i43] <= -5.0E29d) {
                    fArr3 = new float[0];
                } else {
                    double[] dArr9 = new double[length4];
                    for (int i51 = 0; i51 < length4; i51++) {
                        dArr9[i51] = d16;
                    }
                    int i52 = 1;
                    int i53 = length3 - 1;
                    while (i2 < i53) {
                        if (i43 % 2 == i52) {
                            int i54 = i43 / 2;
                            double d19 = fArr[(i53 * i37) + iArr4[i54]];
                            if (d19 > dArr9[i54]) {
                                dArr9[i54] = d19;
                            }
                        }
                        if (i53 > 0) {
                            i43 -= bArr[(i53 * i44) + i43];
                        }
                        i53 += i2;
                        i52 = 1;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    int i55 = 0;
                    double d20 = Double.NaN;
                    for (int i56 = 0; i56 < length4; i56++) {
                        String str2 = (String) list.get(iArr4[i56]);
                        boolean z = str2.length() > 0 && str2.charAt(0) == 9601;
                        if (z) {
                            if (i55 > 0) {
                                arrayList7.add(Float.valueOf(AbstractC9316yf3.h((float) Math.exp(d20), 0.0f, 1.0f)));
                            }
                            i55 = 0;
                            d20 = Double.NaN;
                        }
                        int i57 = 0;
                        int i58 = 0;
                        while (i57 < str2.length()) {
                            char cCharAt = str2.charAt(i57);
                            if (cCharAt == 9601 || Qg3.j(cCharAt)) {
                                i3 = 1;
                            } else {
                                i3 = 1;
                                i58++;
                            }
                            i57 += i3;
                        }
                        if (i58 > 0 || !z) {
                            if (Double.isNaN(d20) || dArr9[i56] < d20) {
                                d20 = dArr9[i56];
                            }
                            i55 += i58;
                        }
                    }
                    if (i55 > 0) {
                        arrayList7.add(Float.valueOf(AbstractC9316yf3.h((float) Math.exp(d20), 0.0f, 1.0f)));
                    }
                    int size = arrayList7.size();
                    float[] fArr5 = new float[size];
                    for (int i59 = 0; i59 < size; i59++) {
                        fArr5[i59] = ((Number) arrayList7.get(i59)).floatValue();
                    }
                    fArr3 = fArr5;
                }
            }
        }
        return new C8999xV(arrayList, fArr3);
    }

    public static final double f(C3718dl1 c3718dl1, PV2 pv2, AbstractC7797t03 abstractC7797t03, C9535zV c9535zV, long j) {
        int i;
        int i2;
        double dB;
        double dB2 = pv2.b(c9535zV.d, c9535zV.e, j);
        if (abstractC7797t03 != null && (i2 = c9535zV.g) < 2) {
            if (i2 == 0) {
                long j2 = PV2.k;
                dB = pv2.b(j2, j2, j);
            } else {
                dB = pv2.b(PV2.k, c9535zV.e, j);
            }
            if (dB > dB2) {
                dB2 = dB;
            }
        }
        if (c3718dl1 == null || (i = c9535zV.h) <= 0 || !c3718dl1.c[i]) {
            return dB2;
        }
        c3718dl1.e.getClass();
        if (dB2 < -4.0d) {
            return -4.0d;
        }
        return dB2;
    }
}
