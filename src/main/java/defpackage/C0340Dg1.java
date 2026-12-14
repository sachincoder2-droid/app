package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Dg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340Dg1 {
    public static final int[] o = {0, 120, 300, 320, 530, 940, 0};
    public static final int[] p = {0, 0, 1, 1, 2, 4, 0};
    public static final int[] q = {0, 5, 8, 14, 24, 40, 60, 0};
    public static final int[] r = {0, 10, 16, 28, 48, 80, 120, 0};
    public final int a;
    public final long[] b;
    public final int[] c;
    public final int[] d;
    public final byte[] e;
    public final byte[] f;
    public final int[][] g;
    public final int[][] h;
    public final int[][] i;
    public final int[][] j;
    public long k;
    public long l;
    public long m;
    public InterfaceC0035Ai0 n;

    public C0340Dg1(int i) {
        int i2 = 1 << i;
        this.a = i2 - 1;
        this.b = new long[i2];
        this.c = new int[i2];
        this.d = new int[i2];
        this.e = new byte[i2];
        this.f = new byte[i2];
        int[][] iArr = new int[64][];
        for (int i3 = 0; i3 < 64; i3++) {
            iArr[i3] = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        this.g = iArr;
        int[][] iArr2 = new int[64][];
        for (int i4 = 0; i4 < 64; i4++) {
            iArr2[i4] = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        this.h = iArr2;
        int[][] iArr3 = new int[64][];
        for (int i5 = 0; i5 < 64; i5++) {
            iArr3[i5] = new int[2];
        }
        this.i = iArr3;
        int[][] iArr4 = new int[16][];
        for (int i6 = 0; i6 < 16; i6++) {
            iArr4[i6] = new int[64];
        }
        this.j = iArr4;
        this.n = EZ0.f0;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x0116  */
    /* JADX WARN: Code duplicated, block: B:80:0x0118  */
    public static int b(OJ1 oj1) {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5 = 2;
        int[] iArr2 = new int[2];
        int[][] iArr3 = new int[2][];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = 8;
            if (i7 >= 2) {
                break;
            }
            iArr3[i7] = new int[8];
            i7++;
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iArr = oj1.a;
            if (i8 >= 64) {
                break;
            }
            int i12 = iArr[i8];
            if (i12 != 0) {
                int i13 = i12 & 7;
                int i14 = i12 >> 3;
                int i15 = i14 == 0 ? i8 : i8 ^ 56;
                int i16 = i14 == 0 ? 1 : -1;
                i9 = ((S53.a[i13] + PM1.a[i13][i15]) * i16) + i9;
                i10 = ((o[i13] + PM1.b[i13][i15]) * i16) + i10;
                i11 += p[i13];
                if (i13 == 3) {
                    iArr2[i14] = iArr2[i14] + 1;
                }
                if (i13 == 1) {
                    int[] iArr4 = iArr3[i14];
                    int i17 = i8 & 7;
                    iArr4[i17] = iArr4[i17] + 1;
                }
            }
            i8++;
        }
        if (iArr2[0] >= 2) {
            i9 += 30;
            i10 += 45;
        }
        if (iArr2[1] >= 2) {
            i9 -= 30;
            i10 -= 45;
        }
        int i18 = 0;
        while (i18 < i5) {
            int i19 = i18 == 0 ? 1 : -1;
            int i20 = i6;
            while (i20 < 8) {
                int[] iArr5 = iArr3[i18];
                int i21 = iArr5[i20];
                if (i21 > 1) {
                    int i22 = i21 - 1;
                    i9 -= (i19 * 12) * i22;
                    i10 -= (i19 * 20) * i22;
                }
                if (i21 > 0) {
                    int i23 = i20 > 0 ? iArr5[i20 - 1] : 0;
                    int i24 = i20 < 7 ? iArr5[i20 + 1] : 0;
                    if (i23 == 0 && i24 == 0) {
                        i9 -= i19 * 10;
                        i10 -= i19 * 14;
                    }
                }
                i20++;
            }
            i18++;
            i5 = 2;
            i6 = 0;
        }
        int i25 = 0;
        for (i2 = 64; i25 < i2; i2 = 64) {
            int i26 = iArr[i25];
            if ((i26 & 7) == 1) {
                int i27 = i26 >> 3;
                int i28 = i25 & 7;
                int i29 = i25 >> 3;
                int i30 = 1 | ((i27 ^ 1) << 3);
                ZB0 zb0 = i27 == 0 ? new ZB0(i29 + 1, 6, 1) : AbstractC9316yf3.o(1, i29);
                int i31 = zb0.O;
                int i32 = zb0.P;
                if (i31 <= i32) {
                    while (true) {
                        int i33 = i28 - 1;
                        int i34 = i28 + 1;
                        if (i33 <= i34) {
                            while (true) {
                                if (i33 < 0 || i33 >= i || iArr[(i31 * 8) + i33] != i30) {
                                    if (i33 != i34) {
                                        i33++;
                                        i = 8;
                                    }
                                }
                            }
                        }
                        if (i31 != i32) {
                            i31++;
                            i = 8;
                        } else {
                            if (i27 != 0) {
                                i29 = 7 - i29;
                            }
                            if (i27 == 0) {
                                i4 = 1;
                            } else {
                                i4 = -1;
                            }
                            int i35 = (q[i29] * i4) + i9;
                            i10 = (i4 * r[i29]) + i10;
                            i9 = i35;
                        }
                    }
                } else {
                    if (i27 != 0) {
                        i29 = 7 - i29;
                    }
                    if (i27 == 0) {
                        i4 = 1;
                    } else {
                        i4 = -1;
                    }
                    int i36 = (q[i29] * i4) + i9;
                    i10 = (i4 * r[i29]) + i10;
                    i9 = i36;
                }
            }
            i25++;
            i = 8;
        }
        if (i11 > 24) {
            i11 = 24;
        }
        int i37 = (((24 - i11) * i10) + (i9 * i11)) / 24;
        if (i11 <= 6) {
            if (Math.abs(i37) < 300) {
                i3 = 0;
            } else {
                char c = i37 > 0 ? (char) 0 : (char) 1;
                int[] iArr6 = oj1.h;
                int i38 = iArr6[c];
                int i39 = iArr6[c ^ 1];
                int i40 = i39 & 7;
                int i41 = i39 >> 3;
                int iMax = ((7 - Math.max(Math.abs((i38 & 7) - i40), Math.abs((i38 >> 3) - i41))) * 6) + (Math.max(3 - Math.min(i40, 7 - i40), 3 - Math.min(i41, 7 - i41)) * 15);
                i3 = c == 0 ? iMax : -iMax;
            }
            i37 += i3;
        }
        if (oj1.b != 0) {
            i37 = -i37;
        }
        return i37 + 10;
    }

    public static void e(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = i;
        for (int i4 = i + 1; i4 < i2; i4++) {
            if (iArr2[i4] > iArr2[i3]) {
                i3 = i4;
            }
        }
        if (i3 != i) {
            int i5 = iArr[i];
            iArr[i] = iArr[i3];
            iArr[i3] = i5;
            int i6 = iArr2[i];
            iArr2[i] = iArr2[i3];
            iArr2[i3] = i6;
        }
    }

    public final void a(C0236Cg1 c0236Cg1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.k = 0L;
        long j = c0236Cg1.b;
        this.l = j > 0 ? System.nanoTime() + (j * ((long) 1000000)) : 0L;
        this.m = c0236Cg1.c;
        this.n = interfaceC0035Ai0;
        for (int[] iArr : this.i) {
            AbstractC0450Ei.s(0, iArr);
        }
        for (int[] iArr2 : this.j) {
            int length = iArr2.length;
            for (int i = 0; i < length; i++) {
                iArr2[i] = iArr2[i] >> 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0352  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
    
        if (r1 >= r46) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(defpackage.OJ1 r43, int r44, int r45, int r46, int r47, boolean r48) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0340Dg1.c(OJ1, int, int, int, int, boolean):int");
    }

    public final void d(OJ1 oj1, int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        int[] iArr3 = this.i[i3];
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = iArr[i5];
            int i7 = (i6 >> 6) & 63;
            int[] iArr4 = oj1.a;
            int i8 = iArr4[i7];
            int i9 = iArr4[i6 & 63];
            if (i6 == i2) {
                i4 = 1000000;
            } else if (i8 != 0) {
                int[] iArr5 = S53.a;
                i4 = ((iArr5[i8 & 7] * 10) + 100000) - (iArr5[i9 & 7] / 10);
            } else {
                int i10 = (i6 >> 12) & 7;
                if (i10 != 0) {
                    i4 = 90000 + i10;
                } else if (((i6 >> 15) & 3) == 2) {
                    i4 = 100990;
                } else if (i6 == iArr3[0]) {
                    i4 = 80000;
                } else if (i6 == iArr3[1]) {
                    i4 = 79000;
                } else {
                    i4 = this.j[i9][i7];
                    if (i4 > 70000) {
                        i4 = 70000;
                    }
                }
            }
            iArr2[i5] = i4;
        }
    }

    public final int f(OJ1 oj1, int i, int i2, int i3, boolean z) {
        if (z) {
            this.k++;
        } else {
            long j = this.k + 1;
            this.k = j;
            if ((1023 & j) == 0 && i()) {
                throw C9587zg1.O;
            }
        }
        int iB = b(oj1);
        if (iB >= i2) {
            return iB;
        }
        int i4 = iB > i ? iB : i;
        if (i3 >= 62) {
            return iB;
        }
        int[] iArr = this.g[i3];
        int[] iArr2 = this.h[i3];
        int iK = oj1.k(iArr, true);
        d(oj1, iArr, iArr2, iK, 0, i3);
        int i5 = iB;
        for (int i6 = 0; i6 < iK; i6++) {
            e(i6, iK, iArr, iArr2);
            int i7 = iArr[i6];
            if (S53.a[oj1.a[(i7 >> 6) & 63] & 7] + (((i7 >> 12) & 7) != 0 ? 800 : 0) + iB + 200 >= i4 || ((i7 >> 15) & 3) == 2) {
                oj1.h(i7);
                int i8 = oj1.b;
                if (oj1.a(oj1.h[i8 ^ 1], i8)) {
                    oj1.m();
                } else {
                    int i9 = i5;
                    int i10 = -f(oj1, -i2, -i4, i3 + 1, z);
                    oj1.m();
                    if (i10 > i9) {
                        i9 = i10;
                    }
                    if (i10 > i4) {
                        if (i10 >= i2) {
                            return i9;
                        }
                        i4 = i10;
                    }
                    i5 = i9;
                }
            }
        }
        return i5;
    }

    public final List g(OJ1 oj1, C0236Cg1 c0236Cg1, int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i2;
        boolean z;
        List list;
        List listK0;
        int i3;
        int i4;
        int i5;
        a(c0236Cg1, interfaceC0035Ai0);
        OJ1 oj1B = oj1.b();
        ArrayList arrayListG = oj1B.g();
        if (arrayListG.isEmpty()) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
        Iterator it = arrayListG.iterator();
        while (true) {
            i2 = 0;
            if (it.hasNext()) {
                arrayList.add(new C0132Bg1(((Number) it.next()).intValue(), 0));
            } else {
                try {
                    break;
                } catch (C9587zg1 unused) {
                }
            }
        }
        int i6 = 1;
        int i7 = AbstractC9316yf3.i(c0236Cg1.a, 1, 56);
        if (1 <= i7) {
            List list2 = arrayList;
            boolean z2 = false;
            int i8 = 1;
            while (true) {
                try {
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    Iterator it2 = list2.iterator();
                    int i9 = -32000;
                    int i10 = i2;
                    while (it2.hasNext()) {
                        int i11 = i10 + 1;
                        int i12 = ((C0132Bg1) it2.next()).a;
                        oj1B.h(i12);
                        if (i10 == 0) {
                            i3 = i9;
                            i5 = -c(oj1B, i8 - 1, -32000, 32000, 1, true);
                            i4 = i8;
                        } else {
                            i3 = i9;
                            int i13 = i8;
                            int i14 = (i3 - i) - i6;
                            if (i14 < -31999) {
                                i14 = -31999;
                            }
                            i4 = i13;
                            i5 = -c(oj1B, i13 - 1, -32000, -i14, 1, true);
                        }
                        oj1B.m();
                        i9 = i5 > i3 ? i5 : i3;
                        C0132Bg1 c0132Bg1 = new C0132Bg1(i12, i5);
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(c0132Bg1);
                        arrayList2 = arrayList3;
                        i8 = i4;
                        i10 = i11;
                        i6 = 1;
                    }
                    int i15 = i8;
                    listK0 = AbstractC6552oM.k0(arrayList2, new C6793pF0(24));
                    try {
                        if (i() || i15 == i7) {
                            break;
                        }
                        i8 = i15 + 1;
                        i2 = 0;
                        i6 = 1;
                        z2 = true;
                        list2 = listK0;
                    } catch (C9587zg1 unused2) {
                    }
                } catch (C9587zg1 unused3) {
                    list = list2;
                    z = z2;
                }
            }
            list = listK0;
            z = true;
        } else {
            z = false;
            list = arrayList;
        }
        if (z) {
            return list;
        }
        OJ1 oj1B2 = oj1.b();
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
        Iterator it3 = arrayListG.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            oj1B2.h(iIntValue);
            int i16 = -f(oj1B2, -32000, 32000, 1, true);
            oj1B2.m();
            arrayList4.add(new C0132Bg1(iIntValue, i16));
        }
        return AbstractC6552oM.k0(arrayList4, new C6793pF0(25));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0140  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    public final C0028Ag1 h(OJ1 oj1, C0236Cg1 c0236Cg1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int i;
        int i2;
        int i3;
        int iB;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iC;
        a(c0236Cg1, interfaceC0035Ai0);
        OJ1 oj1B = oj1.b();
        ArrayList arrayListG = oj1B.g();
        int i11 = 0;
        if (arrayListG.isEmpty()) {
            return new C0028Ag1(0, oj1B.e() ? -30000 : 0, 0, 0L);
        }
        int iIntValue = ((Number) arrayListG.get(0)).intValue();
        ArrayList arrayList = new ArrayList(arrayListG);
        int i12 = -32000;
        try {
            int i13 = AbstractC9316yf3.i(c0236Cg1.a, 1, 56);
            i3 = iIntValue;
            if (1 <= i13) {
                ArrayList arrayList2 = arrayList;
                i2 = 1;
                int i14 = 0;
                int i15 = -32000;
                while (true) {
                    try {
                        int iIntValue2 = ((Number) arrayList2.get(i11)).intValue();
                        Iterator it = arrayList2.iterator();
                        int i16 = iIntValue2;
                        int i17 = i11;
                        int i18 = -32000;
                        while (it.hasNext()) {
                            i17++;
                            int iIntValue3 = ((Number) it.next()).intValue();
                            oj1B.h(iIntValue3);
                            if (i17 == 0) {
                                i7 = iIntValue3;
                                i8 = i18;
                                i9 = i16;
                                iC = c(oj1B, i2 - 1, -32000, -i18, 1, true);
                            } else {
                                i7 = iIntValue3;
                                i8 = i18;
                                i9 = i16;
                                int i19 = i2 - 1;
                                int i20 = -i8;
                                i10 = -c(oj1B, i19, i20 - 1, i20, 1, true);
                                if (i10 > i8) {
                                    iC = c(oj1B, i19, -32000, i20, 1, true);
                                }
                                i18 = i10;
                                oj1B.m();
                                if (i18 > i8) {
                                    i16 = i7;
                                } else {
                                    i16 = i9;
                                    i18 = i8;
                                }
                            }
                            i10 = -iC;
                            i18 = i10;
                            oj1B.m();
                            if (i18 > i8) {
                                i16 = i7;
                            } else {
                                i16 = i9;
                                i18 = i8;
                            }
                        }
                        i4 = i18;
                        int i21 = i16;
                        try {
                            List listSingletonList = Collections.singletonList(Integer.valueOf(i21));
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : arrayList2) {
                                i5 = i21;
                                if (((Number) obj).intValue() != i5) {
                                    try {
                                        arrayList3.add(obj);
                                    } catch (C9587zg1 unused) {
                                        iIntValue = i5;
                                        i12 = i4;
                                        i = i2;
                                        i3 = iIntValue;
                                        i2 = i;
                                        if (i2 == 0) {
                                            iB = b(oj1.b());
                                        } else {
                                            iB = i12;
                                        }
                                        return new C0028Ag1(i3, iB, i2, this.k);
                                    }
                                }
                                i21 = i5;
                            }
                            i6 = i21;
                            arrayList2 = new ArrayList(AbstractC6552oM.c0(arrayList3, listSingletonList));
                            if (i4 >= 29936 || i() || i2 == i13) {
                                break;
                            }
                            i3 = i6;
                            i15 = i4;
                            i14 = i2;
                            i11 = 0;
                            i2++;
                        } catch (C9587zg1 unused2) {
                            i5 = i21;
                        }
                    } catch (C9587zg1 unused3) {
                        iIntValue = i3;
                        i12 = i15;
                        i = i14;
                    }
                }
                i3 = i6;
                i12 = i4;
            } else {
                i2 = 0;
            }
        } catch (C9587zg1 unused4) {
            i = 0;
        }
        if (i2 == 0) {
            iB = b(oj1.b());
        } else {
            iB = i12;
        }
        return new C0028Ag1(i3, iB, i2, this.k);
    }

    public final boolean i() {
        if (this.l == 0 || System.nanoTime() <= this.l) {
            long j = this.m;
            if ((j <= 0 || this.k < j) && !((Boolean) this.n.a()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
