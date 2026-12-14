package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class OJ1 {
    public int b;
    public int c;
    public int e;
    public long g;
    public int i;
    public int q;
    public final int[] a = new int[64];
    public int d = -1;
    public int f = 1;
    public final int[] h = new int[2];
    public int[] j = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] k = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] l = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] m = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] n = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public long[] o = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public long[] p = new long[512];

    public static void j(int i, int i2, int[] iArr, C5230jQ1 c5230jQ1, int i3, int i4) {
        if (i != i2) {
            int i5 = c5230jQ1.O;
            c5230jQ1.O = i5 + 1;
            iArr[i5] = (i4 << 6) | i3;
            return;
        }
        int i6 = c5230jQ1.O;
        c5230jQ1.O = i6 + 1;
        iArr[i6] = AbstractC4346g63.c(i3, i4, 5, 0);
        int i7 = c5230jQ1.O;
        c5230jQ1.O = i7 + 1;
        iArr[i7] = AbstractC4346g63.c(i3, i4, 4, 0);
        int i8 = c5230jQ1.O;
        c5230jQ1.O = i8 + 1;
        iArr[i8] = AbstractC4346g63.c(i3, i4, 3, 0);
        int i9 = c5230jQ1.O;
        c5230jQ1.O = i9 + 1;
        iArr[i9] = AbstractC4346g63.c(i3, i4, 2, 0);
    }

    public final boolean a(int i, int i2) {
        int i3 = i & 7;
        int i4 = i >> 3;
        int[] iArr = this.a;
        if (i2 == 0) {
            if (i4 > 0) {
                if (i3 > 0 && iArr[i - 9] == 1) {
                    return true;
                }
                if (i3 < 7 && iArr[i - 7] == 1) {
                    return true;
                }
            }
        } else if (i4 < 7) {
            if (i3 > 0 && iArr[i + 7] == 9) {
                return true;
            }
            if (i3 < 7 && iArr[i + 9] == 9) {
                return true;
            }
        }
        int i5 = i2 << 3;
        int i6 = 2 | i5;
        int[][] iArr2 = AbstractC2360Wr2.a;
        for (int i7 : AbstractC2360Wr2.a[i]) {
            if (iArr[i7] == i6) {
                return true;
            }
        }
        int i8 = 6 | i5;
        int[][] iArr3 = AbstractC2360Wr2.a;
        for (int i9 : AbstractC2360Wr2.b[i]) {
            if (iArr[i9] == i8) {
                return true;
            }
        }
        int i10 = 4 | i5;
        int i11 = 3 | i5;
        int i12 = i5 | 5;
        for (int i13 = 0; i13 < 4; i13++) {
            int[][] iArr4 = AbstractC2360Wr2.a;
            for (int i14 : AbstractC2360Wr2.e[i13][i]) {
                int i15 = iArr[i14];
                if (i15 != 0) {
                    if (i15 != i10 && i15 != i12) {
                        break;
                    }
                    return true;
                }
            }
        }
        for (int i16 = 4; i16 < 8; i16++) {
            int[][] iArr5 = AbstractC2360Wr2.a;
            for (int i17 : AbstractC2360Wr2.e[i16][i]) {
                int i18 = iArr[i17];
                if (i18 != 0) {
                    if (i18 != i11 && i18 != i12) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final OJ1 b() {
        OJ1 oj1 = new OJ1();
        System.arraycopy(this.a, 0, oj1.a, 0, 64);
        oj1.b = this.b;
        oj1.c = this.c;
        oj1.d = this.d;
        oj1.e = this.e;
        oj1.f = this.f;
        oj1.g = this.g;
        int[] iArr = this.h;
        int i = iArr[0];
        int[] iArr2 = oj1.h;
        iArr2[0] = i;
        iArr2[1] = iArr[1];
        long[] jArr = this.p;
        oj1.p = Arrays.copyOf(jArr, jArr.length);
        oj1.q = this.q;
        return oj1;
    }

    public final boolean c(int i, int i2) {
        int i3 = i >> 3;
        if (i2 == 0 && i3 != 5) {
            return false;
        }
        if (i2 == 1 && i3 != 2) {
            return false;
        }
        int i4 = i2 == 0 ? i - 8 : i + 8;
        int[] iArr = this.a;
        if (iArr[i4] != (((i2 ^ 1) << 3) | 1)) {
            return false;
        }
        int i5 = (i2 << 3) | 1;
        int i6 = i & 7;
        int i7 = i4 >> 3;
        if (i6 > 0) {
            if (iArr[(i7 * 8) + (i6 - 1)] == i5) {
                return true;
            }
        }
        if (i6 < 7) {
            if (iArr[(i7 * 8) + i6 + 1] == i5) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        int[] iArr = this.j;
        int length = iArr.length * 2;
        this.j = Arrays.copyOf(iArr, length);
        this.k = Arrays.copyOf(this.k, length);
        this.l = Arrays.copyOf(this.l, length);
        this.m = Arrays.copyOf(this.m, length);
        this.n = Arrays.copyOf(this.n, length);
        this.o = Arrays.copyOf(this.o, length);
    }

    public final boolean e() {
        int i = this.b;
        return a(this.h[i], i ^ 1);
    }

    public final boolean f() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i >= 64) {
                if (i2 <= 1) {
                    return true;
                }
                if (i3 == 0) {
                    return i4 == 0 || i5 == 0;
                }
                return false;
            }
            int i6 = this.a[i] & 7;
            if (i6 != 1) {
                if (i6 == 2) {
                    i2++;
                    i3++;
                } else if (i6 == 3) {
                    i2++;
                    if (((i & 7) + (i >> 3)) % 2 == 1) {
                        i4++;
                    } else {
                        i5++;
                    }
                } else if (i6 == 4 || i6 == 5) {
                }
                i++;
            }
            return false;
        }
    }

    public final ArrayList g() {
        int[] iArr = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        int iK = k(iArr, false);
        ArrayList arrayList = new ArrayList(iK);
        for (int i = 0; i < iK; i++) {
            h(iArr[i]);
            int i2 = this.b;
            if (!a(this.h[i2 ^ 1], i2)) {
                arrayList.add(Integer.valueOf(iArr[i]));
            }
            m();
        }
        return arrayList;
    }

    public final void h(int i) {
        C5911ly1 c5911ly1;
        C5911ly1 c5911ly2;
        if (this.i == this.j.length) {
            d();
        }
        int i2 = i & 63;
        int i3 = (i >> 6) & 63;
        int i4 = (i >> 15) & 3;
        int i5 = (i >> 12) & 7;
        int[] iArr = this.a;
        int i6 = iArr[i2];
        int i7 = this.b;
        int i8 = iArr[i3];
        long j = this.g;
        int[] iArr2 = this.j;
        int i9 = this.i;
        iArr2[i9] = i;
        this.l[i9] = this.c;
        int[] iArr3 = this.m;
        int i10 = this.d;
        iArr3[i9] = i10;
        this.n[i9] = this.e;
        this.o[i9] = j;
        if (i10 >= 0) {
            long[][] jArr = AbstractC7139qY2.b;
            j ^= AbstractC7139qY2.e[i10 & 7];
        }
        int i11 = 0;
        if (i4 == 2) {
            int i12 = i7 == 0 ? i3 - 8 : i3 + 8;
            i8 = iArr[i12];
            iArr[i12] = 0;
            long[][] jArr2 = AbstractC7139qY2.b;
            j ^= AbstractC7139qY2.b[i8][i12];
        } else if (i8 != 0) {
            long[][] jArr3 = AbstractC7139qY2.b;
            j ^= AbstractC7139qY2.b[i8][i3];
        }
        this.k[i9] = i8;
        iArr[i2] = 0;
        long[][] jArr4 = AbstractC7139qY2.b;
        long[][] jArr5 = AbstractC7139qY2.b;
        long j2 = j ^ jArr5[i6][i2];
        int i13 = i5 != 0 ? i5 | (i7 << 3) : i6;
        iArr[i3] = i13;
        long j3 = j2 ^ jArr5[i13][i3];
        if (i4 == 3) {
            if (i3 == 2) {
                c5911ly1 = new C5911ly1(0, 3);
            } else if (i3 != 6) {
                if (i3 != 62) {
                    c5911ly2 = new C5911ly1(56, 59);
                } else {
                    c5911ly1 = new C5911ly1(63, 61);
                }
                int iIntValue = ((Number) c5911ly2.O).intValue();
                int iIntValue2 = ((Number) c5911ly2.P).intValue();
                int i14 = iArr[iIntValue];
                iArr[iIntValue] = 0;
                iArr[iIntValue2] = i14;
                long[] jArr6 = jArr5[i14];
                j3 = (j3 ^ jArr6[iIntValue]) ^ jArr6[iIntValue2];
            } else {
                c5911ly1 = new C5911ly1(7, 5);
            }
            c5911ly2 = c5911ly1;
            int iIntValue3 = ((Number) c5911ly2.O).intValue();
            int iIntValue4 = ((Number) c5911ly2.P).intValue();
            int i15 = iArr[iIntValue3];
            iArr[iIntValue3] = 0;
            iArr[iIntValue4] = i15;
            long[] jArr7 = jArr5[i15];
            j3 = (j3 ^ jArr7[iIntValue3]) ^ jArr7[iIntValue4];
        }
        int i16 = i6 & 7;
        if (i16 == 6) {
            this.h[i7] = i3;
        }
        long[] jArr8 = AbstractC7139qY2.d;
        int i17 = this.c;
        long j4 = jArr8[i17] ^ j3;
        int[][] iArr4 = AbstractC2360Wr2.a;
        int[] iArr5 = AbstractC2360Wr2.f;
        int i18 = i17 & iArr5[i2] & iArr5[i3];
        this.c = i18;
        long j5 = j4 ^ jArr8[i18];
        this.d = -1;
        if (i4 == 1) {
            int i19 = (i2 + i3) / 2;
            if (c(i19, i7 ^ 1)) {
                this.d = i19;
                j5 ^= AbstractC7139qY2.e[i19 & 7];
            }
        }
        if (i16 != 1 && i8 == 0) {
            i11 = this.e + 1;
        }
        this.e = i11;
        if (i7 == 1) {
            this.f++;
        }
        this.b = i7 ^ 1;
        long j6 = AbstractC7139qY2.c ^ j5;
        this.g = j6;
        this.i++;
        int i20 = this.q;
        long[] jArr9 = this.p;
        if (i20 == jArr9.length) {
            this.p = Arrays.copyOf(jArr9, jArr9.length * 2);
        }
        long[] jArr10 = this.p;
        int i21 = this.q;
        this.q = 1 + i21;
        jArr10[i21] = j6;
    }

    public final int i(String str) {
        int iK;
        Object next;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() < 4) {
            return 0;
        }
        int iB = Y43.b(lowerCase.substring(0, 2));
        int iB2 = Y43.b(lowerCase.substring(2, 4));
        if (lowerCase.length() < 5 || (iK = AbstractC5868ln2.K(" pnbrqk", lowerCase.charAt(4), 0, false, 6)) < 0) {
            iK = 0;
        }
        Iterator it = g().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if ((iIntValue & 63) == iB && ((iIntValue >> 6) & 63) == iB2 && ((iIntValue >> 12) & 7) == iK) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int k(int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        C5230jQ1 c5230jQ1;
        int i4;
        int i5;
        int i6;
        int i7 = this.b;
        int i8 = i7 ^ 1;
        int i9 = 0;
        int iL = 0;
        int i10 = 0;
        while (i10 < 64) {
            int[] iArr2 = this.a;
            int i11 = iArr2[i10];
            if (i11 != 0 && (i11 >> 3) == i7) {
                switch (i11 & 7) {
                    case 1:
                        C5230jQ1 c5230jQ2 = new C5230jQ1();
                        c5230jQ2.O = iL;
                        int i12 = i10 & 7;
                        int i13 = i10 >> 3;
                        int i14 = i7 == 0 ? 8 : -8;
                        int i15 = i7 == 0 ? 1 : 6;
                        int i16 = i7 != 0 ? 1 : 6;
                        int i17 = i10 + i14;
                        if (i17 >= 0 && i17 < 64) {
                            if (iArr2[i17] != 0 || (z && i13 != i16)) {
                                i = i17;
                                i2 = i16;
                                i3 = i13;
                                c5230jQ1 = c5230jQ2;
                            } else {
                                i = i17;
                                i2 = i16;
                                i3 = i13;
                                int i18 = i15;
                                c5230jQ1 = c5230jQ2;
                                j(i13, i16, iArr, c5230jQ2, i10, i);
                                if (!z && i3 == i18) {
                                    int i19 = i + i14;
                                    if (iArr2[i19] == 0) {
                                        int i20 = c5230jQ1.O;
                                        c5230jQ1.O = i20 + 1;
                                        iArr[i20] = (i19 << 6) | i10 | 32768;
                                    }
                                }
                            }
                            int[] iArr3 = {-1, 1};
                            int i21 = 0;
                            while (i21 < 2) {
                                int i22 = iArr3[i21];
                                int i23 = i12 + i22;
                                if (i23 < 0) {
                                    i4 = i21;
                                } else if (i23 > 7) {
                                    i4 = i21;
                                } else {
                                    int i24 = i + i22;
                                    int i25 = iArr2[i24];
                                    if (i25 == 0 || (i25 >> 3) == i7) {
                                        i4 = i21;
                                        if (i24 == this.d && i25 == 0) {
                                            int i26 = c5230jQ1.O;
                                            c5230jQ1.O = i26 + 1;
                                            iArr[i26] = (i24 << 6) | i10 | 65536;
                                        }
                                    } else {
                                        i4 = i21;
                                        j(i3, i2, iArr, c5230jQ1, i10, i24);
                                    }
                                }
                                i21 = i4 + 1;
                            }
                            iL = c5230jQ1.O;
                        }
                        break;
                    case 2:
                        int[] iArr4 = AbstractC2360Wr2.a[i10];
                        int length = iArr4.length;
                        for (int i27 = i9; i27 < length; i27++) {
                            int i28 = iArr4[i27];
                            int i29 = iArr2[i28];
                            if (i29 == 0) {
                                if (!z) {
                                    i5 = iL + 1;
                                    iArr[iL] = (i28 << 6) | i10;
                                    iL = i5;
                                }
                            } else if ((i29 >> 3) == i8) {
                                i5 = iL + 1;
                                iArr[iL] = (i28 << 6) | i10;
                                iL = i5;
                            }
                        }
                        break;
                    case 3:
                        iL = l(i10, 4, 8, i8, iArr, iL, z);
                        break;
                    case 4:
                        iL = l(i10, 0, 4, i8, iArr, iL, z);
                        break;
                    case 5:
                        iL = l(i10, 0, 8, i8, iArr, iL, z);
                        break;
                    case 6:
                        int[] iArr5 = AbstractC2360Wr2.b[i10];
                        int length2 = iArr5.length;
                        for (int i30 = i9; i30 < length2; i30++) {
                            int i31 = iArr5[i30];
                            int i32 = iArr2[i31];
                            if (i32 == 0) {
                                if (!z) {
                                    iArr[iL] = (i31 << 6) | i10;
                                    iL++;
                                }
                            } else if ((i32 >> 3) == i8) {
                                iArr[iL] = (i31 << 6) | i10;
                                iL++;
                            }
                        }
                        if (!z) {
                            if (i7 == 0) {
                                if ((this.c & 1) != 0 && iArr2[5] == 0 && iArr2[6] == 0 && iArr2[7] == 4 && iArr2[4] == 6 && !a(4, i8) && !a(5, i8) && !a(6, i8)) {
                                    iArr[iL] = 98692;
                                    iL++;
                                }
                                if ((this.c & 2) != 0 && iArr2[3] == 0 && iArr2[2] == 0 && iArr2[1] == 0 && iArr2[i9] == 4 && iArr2[4] == 6 && !a(4, i8) && !a(3, i8) && !a(2, i8)) {
                                    i6 = iL + 1;
                                    iArr[iL] = 98436;
                                    iL = i6;
                                }
                            } else {
                                if ((4 & this.c) != 0 && iArr2[61] == 0 && iArr2[62] == 0 && iArr2[63] == 12 && iArr2[60] == 14 && !a(60, i8) && !a(61, i8) && !a(62, i8)) {
                                    iArr[iL] = 102332;
                                    iL++;
                                }
                                if ((this.c & 8) != 0 && iArr2[59] == 0 && iArr2[58] == 0 && iArr2[57] == 0 && iArr2[56] == 12 && iArr2[60] == 14 && !a(60, i8) && !a(59, i8) && !a(58, i8)) {
                                    i6 = iL + 1;
                                    iArr[iL] = 102076;
                                    iL = i6;
                                }
                            }
                        }
                        break;
                }
            }
            i10++;
            i9 = 0;
        }
        return iL;
    }

    public final int l(int i, int i2, int i3, int i4, int[] iArr, int i5, boolean z) {
        while (i2 < i3) {
            for (int i6 : AbstractC2360Wr2.e[i2][i]) {
                int i7 = this.a[i6];
                if (i7 != 0) {
                    if ((i7 >> 3) != i4) {
                        break;
                    }
                    iArr[i5] = (i6 << 6) | i;
                    i5++;
                    break;
                }
                if (!z) {
                    iArr[i5] = (i6 << 6) | i;
                    i5++;
                }
            }
            i2++;
        }
        return i5;
    }

    public final void m() {
        C5911ly1 c5911ly1;
        int i = this.i - 1;
        this.i = i;
        this.q--;
        int i2 = this.j[i];
        int i3 = i2 & 63;
        int i4 = (i2 >> 6) & 63;
        int i5 = (i2 >> 15) & 3;
        int i6 = (i2 >> 12) & 7;
        int i7 = this.b ^ 1;
        this.b = i7;
        int[] iArr = this.a;
        int i8 = iArr[i4];
        if (i6 != 0) {
            i8 = 1 | (i7 << 3);
        }
        iArr[i3] = i8;
        iArr[i4] = 0;
        int i9 = this.k[this.i];
        if (i5 == 2) {
            iArr[i7 == 0 ? i4 - 8 : i4 + 8] = i9;
        } else {
            iArr[i4] = i9;
        }
        if (i5 == 3) {
            if (i4 == 2) {
                c5911ly1 = new C5911ly1(0, 3);
            } else if (i4 != 6) {
                c5911ly1 = i4 != 62 ? new C5911ly1(56, 59) : new C5911ly1(63, 61);
            } else {
                c5911ly1 = new C5911ly1(7, 5);
            }
            int iIntValue = ((Number) c5911ly1.O).intValue();
            int iIntValue2 = ((Number) c5911ly1.P).intValue();
            iArr[iIntValue] = iArr[iIntValue2];
            iArr[iIntValue2] = 0;
        }
        if ((i8 & 7) == 6) {
            this.h[i7] = i3;
        }
        int[] iArr2 = this.l;
        int i10 = this.i;
        this.c = iArr2[i10];
        this.d = this.m[i10];
        this.e = this.n[i10];
        this.g = this.o[i10];
        if (i7 == 1) {
            this.f--;
        }
    }
}
