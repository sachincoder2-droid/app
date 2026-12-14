package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Yg3 {
    public static C6986pz0 a;

    public static final long a(float f, int i, long j, boolean z) {
        int iMin = Reader.READ_DONE;
        int i2 = ((z || Ma3.m(i, 2)) && C5772lS.e(j)) ? C5772lS.i(j) : Integer.MAX_VALUE;
        if (C5772lS.k(j) != i2) {
            i2 = AbstractC9316yf3.i(Z93.d(f), C5772lS.k(j), i2);
        }
        int iH = C5772lS.h(j);
        int iMin2 = Math.min(0, 262142);
        int iMin3 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin2 : iMin3);
        if (iH != Integer.MAX_VALUE) {
            iMin = Math.min(iC, iH);
        }
        return AbstractC5848li3.a(iMin2, iMin3, Math.min(iC, 0), iMin);
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C1555Oy1(9.0f, 16.17f));
        arrayList.add(new C1451Ny1(4.83f, 12.0f));
        arrayList.add(new C2283Vy1(-1.42f, 1.41f));
        arrayList.add(new C1451Ny1(9.0f, 19.0f));
        arrayList.add(new C1451Ny1(21.0f, 7.0f));
        arrayList.add(new C2283Vy1(-1.41f, -1.41f));
        arrayList.add(C1140Ky1.c);
        C6450nz0.a(c6450nz0, arrayList, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v41 */
    public static final InterfaceC2877ad1 c(YW1 yw1, int i, int i2, int i3, int i4, int i5, InterfaceC3145bd1 interfaceC3145bd1, List list, AbstractC4380gE1[] abstractC4380gE1Arr, int i6, int i7, int[] iArr, int i8) throws Throwable {
        int[] iArr2;
        String str;
        float f;
        String str2;
        String str3;
        long j;
        long j2;
        int i9;
        int i10;
        int i11;
        int i12;
        String str4;
        int i13;
        int i14;
        long j3;
        String str5;
        boolean z;
        boolean z2;
        int i15;
        int i16;
        ?? r1;
        int i17 = i3;
        int i18 = i7;
        long j4 = i5;
        int i19 = i18 - i6;
        int[] iArr3 = new int[i19];
        int i20 = i6;
        float f2 = 0.0f;
        int i21 = 0;
        int i22 = 0;
        int iMin = 0;
        int i23 = 0;
        while (i20 < i18) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i20);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            if (fB > 0.0f) {
                f2 += fB;
                i21++;
                j4 = j4;
                i19 = i19;
            } else {
                int i24 = i17 - i22;
                AbstractC4380gE1 abstractC4380gE1B = abstractC4380gE1Arr[i20];
                if (abstractC4380gE1B == null) {
                    if (i17 == Integer.MAX_VALUE) {
                        r1 = 0;
                        i16 = Reader.READ_DONE;
                    } else {
                        i16 = i24 < 0 ? 0 : i24;
                        r1 = 0;
                    }
                    abstractC4380gE1B = interfaceC2299Wc1.b(yw1.d(r1, i16, i4, r1));
                } else {
                    j4 = j4;
                }
                AbstractC4380gE1 abstractC4380gE1 = abstractC4380gE1B;
                int iH = yw1.h(abstractC4380gE1);
                int iE = yw1.e(abstractC4380gE1);
                iArr3[i20 - i6] = iH;
                int i25 = i24 - iH;
                if (i25 < 0) {
                    i25 = 0;
                }
                iMin = Math.min(i5, i25);
                i22 += iH + iMin;
                int iMax = Math.max(i23, iE);
                abstractC4380gE1Arr[i20] = abstractC4380gE1;
                i23 = iMax;
            }
            i20++;
            i19 = i19;
            j4 = j4;
        }
        long j5 = j4;
        int i26 = i19;
        int i27 = i23;
        if (i21 == 0) {
            i12 = i22 - iMin;
            i9 = i;
            iArr2 = iArr3;
            i11 = 0;
            i10 = 0;
        } else {
            int i28 = i17 != Integer.MAX_VALUE ? i17 : i;
            long j6 = ((long) (i21 - 1)) * j5;
            int[] iArr4 = iArr3;
            long jC = AbstractC9316yf3.c(((long) (i28 - i22)) - j6, 0L);
            float f3 = jC / f2;
            int i29 = i6;
            long jRound = jC;
            while (true) {
                iArr2 = iArr4;
                str = "weightedSize ";
                f = f2;
                str2 = "totalWeight ";
                str3 = "weightChildrenCount ";
                j = jC;
                j2 = j6;
                if (i29 >= i18) {
                    break;
                }
                float fB2 = Vg3.b(Vg3.a((InterfaceC2299Wc1) list.get(i29)));
                float f4 = f3 * fB2;
                try {
                    jRound -= (long) Math.round(f4);
                    i29++;
                    i18 = i7;
                    iArr4 = iArr2;
                    f2 = f;
                    jC = j;
                    j6 = j2;
                } catch (IllegalArgumentException e) {
                    StringBuilder sbK = AbstractC1329Mu.k(i17, i, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                    sbK.append(i28);
                    sbK.append("arrangementSpacingPx ");
                    sbK.append(j5);
                    sbK.append("weightChildrenCount ");
                    sbK.append(i21);
                    sbK.append("fixedSpace ");
                    sbK.append(i22);
                    PU1.h(sbK, "arrangementSpacingTotal ", j2, "remainingToTarget ");
                    sbK.append(j);
                    sbK.append(str2);
                    sbK.append(f);
                    sbK.append("weightUnitSpace ");
                    sbK.append(f3);
                    sbK.append("itemWeight ");
                    sbK.append(fB2);
                    sbK.append(str);
                    sbK.append(f4);
                    throw new IllegalArgumentException(sbK.toString()).initCause(e);
                }
            }
            i9 = i;
            String str6 = "weightUnitSpace ";
            long j7 = j5;
            float f5 = f;
            long j8 = j;
            long j9 = j2;
            String str7 = "remainingToTarget ";
            String str8 = "fixedSpace ";
            int i30 = i22;
            int i31 = 0;
            int i32 = i6;
            int i33 = i27;
            String str9 = "arrangementSpacingTotal ";
            while (i32 < i7) {
                if (abstractC4380gE1Arr[i32] == null) {
                    InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i32);
                    int i34 = i21;
                    ZW1 zw1A = Vg3.a(interfaceC2299Wc2);
                    String str10 = str3;
                    float fB3 = Vg3.b(zw1A);
                    if (fB3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    long j10 = j7;
                    int i35 = jRound < 0 ? -1 : jRound > 0 ? 1 : 0;
                    jRound -= (long) i35;
                    float f6 = f3 * fB3;
                    int iMax2 = Math.max(0, Math.round(f6) + i35);
                    if (zw1A != null) {
                        try {
                            z = zw1A.b;
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            f6 = f6;
                            str5 = str2;
                            StringBuilder sbK2 = AbstractC1329Mu.k(i3, i9, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                            sbK2.append(i28);
                            sbK2.append("arrangementSpacingPx ");
                            sbK2.append(j10);
                            sbK2.append(str10);
                            sbK2.append(i34);
                            sbK2.append(str8);
                            sbK2.append(i30);
                            PU1.h(sbK2, str9, j9, str7);
                            sbK2.append(j8);
                            sbK2.append(str5);
                            sbK2.append(f5);
                            sbK2.append(str6);
                            sbK2.append(f3);
                            sbK2.append("weight ");
                            sbK2.append(fB3);
                            sbK2.append(str);
                            sbK2.append(f6);
                            sbK2.append("crossAxisDesiredSize nullremainderUnit ");
                            sbK2.append(i35);
                            sbK2.append("childMainAxisSize ");
                            sbK2.append(iMax2);
                            throw new IllegalArgumentException(sbK2.toString()).initCause(e);
                        }
                    } else {
                        z = true;
                    }
                    if (!z || iMax2 == Integer.MAX_VALUE) {
                        z2 = true;
                        i15 = 0;
                    } else {
                        i15 = iMax2;
                        z2 = true;
                    }
                    str5 = str2;
                    try {
                        AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc2.b(yw1.d(i15, iMax2, i4, z2));
                        int iH2 = yw1.h(abstractC4380gE1B2);
                        int iE2 = yw1.e(abstractC4380gE1B2);
                        iArr2[i32 - i6] = iH2;
                        i31 += iH2;
                        int iMax3 = Math.max(i33, iE2);
                        abstractC4380gE1Arr[i32] = abstractC4380gE1B2;
                        i14 = i3;
                        i33 = iMax3;
                        i13 = i34;
                        j3 = j10;
                        str4 = str10;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        StringBuilder sbK3 = AbstractC1329Mu.k(i3, i9, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                        sbK3.append(i28);
                        sbK3.append("arrangementSpacingPx ");
                        sbK3.append(j10);
                        sbK3.append(str10);
                        sbK3.append(i34);
                        sbK3.append(str8);
                        sbK3.append(i30);
                        PU1.h(sbK3, str9, j9, str7);
                        sbK3.append(j8);
                        sbK3.append(str5);
                        sbK3.append(f5);
                        sbK3.append(str6);
                        sbK3.append(f3);
                        sbK3.append("weight ");
                        sbK3.append(fB3);
                        sbK3.append(str);
                        sbK3.append(f6);
                        sbK3.append("crossAxisDesiredSize nullremainderUnit ");
                        sbK3.append(i35);
                        sbK3.append("childMainAxisSize ");
                        sbK3.append(iMax2);
                        throw new IllegalArgumentException(sbK3.toString()).initCause(e);
                    }
                } else {
                    str4 = str3;
                    i13 = i21;
                    i14 = i17;
                    j3 = j7;
                    str5 = str2;
                }
                i32++;
                str6 = str6;
                j9 = j9;
                j8 = j8;
                str9 = str9;
                str8 = str8;
                str2 = str5;
                j7 = j3;
                i17 = i14;
                i28 = i28;
                i21 = i13;
                str = str;
                str3 = str4;
                f5 = f5;
                i30 = i30;
                str7 = str7;
            }
            int i36 = i30;
            i10 = 0;
            i11 = AbstractC9316yf3.i((int) (((long) i31) + j9), 0, i17 - i36);
            i27 = i33;
            i12 = i36;
        }
        int i37 = i11 + i12;
        if (i37 < 0) {
            i37 = i10;
        }
        int iMax4 = Math.max(i37, i9);
        int iMax5 = Math.max(i27, Math.max(i2, i10));
        int[] iArr5 = new int[i26];
        for (int i38 = i10; i38 < i26; i38++) {
            iArr5[i38] = i10;
        }
        yw1.c(iMax4, iArr2, iArr5, interfaceC3145bd1);
        return yw1.j(abstractC4380gE1Arr, interfaceC3145bd1, iArr5, iMax4, iMax5, iArr, i8, i6, i7);
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
