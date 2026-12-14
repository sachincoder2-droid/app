package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Oj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1495Oj1 {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public C1495Oj1(int i) {
        this.a = BY1.a;
        this.b = AbstractC3300cC0.a;
        this.c = AbstractC6190n03.c;
        if (i >= 0) {
            g(BY1.g(i));
        } else {
            Zg3.d("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.a;
        if (jArr != BY1.a) {
            AbstractC0450Ei.x(jArr, -9187201950435737472L);
            long[] jArr2 = this.a;
            int i = this.d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        Arrays.fill(this.c, 0, this.d, (Object) null);
        this.f = BY1.c(this.d) - this.e;
    }

    public final boolean b(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final boolean c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0092  */
    public final int d(int i) {
        long j;
        int i2;
        int[] iArr;
        int i3;
        byte b = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j2 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j3 = i6;
            int i12 = i9;
            long j4 = j2 ^ (j3 * 72340172838076673L);
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j5) >> 3)) & i7;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iE = e(i5);
                long j6 = 128;
                long j7 = 255;
                if (this.f == 0) {
                    long j8 = 254;
                    if (((this.a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                        j = j3;
                    } else {
                        int i13 = this.d;
                        if (i13 > 8) {
                            i2 = i5;
                            if (Long.compareUnsigned(((long) this.e) * 32, ((long) i13) * 25) <= 0) {
                                long[] jArr2 = this.a;
                                int i14 = this.d;
                                int[] iArr2 = this.b;
                                Object[] objArr = this.c;
                                BY1.a(jArr2, i14);
                                int i15 = 0;
                                int iB = -1;
                                while (i15 != i14) {
                                    int i16 = i15 >> 3;
                                    int i17 = (i15 & 7) << 3;
                                    long j9 = (jArr2[i16] >> i17) & 255;
                                    if (j9 == j6) {
                                        iB = i15;
                                        i15++;
                                    } else if (j9 != j8) {
                                        i15++;
                                    } else {
                                        int iHashCode2 = Integer.hashCode(iArr2[i15]) * (-862048943);
                                        int i18 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i19 = i18 >>> 7;
                                        int iE2 = e(i19);
                                        int i20 = i19 & i14;
                                        if (((iE2 - i20) & i14) / 8 == ((i15 - i20) & i14) / 8) {
                                            jArr2[i16] = (jArr2[i16] & (~(255 << i17))) | (((long) (i18 & 127)) << i17);
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i15++;
                                        } else {
                                            int i21 = i15;
                                            int i22 = iE2 >> 3;
                                            long j10 = jArr2[i22];
                                            int i23 = (iE2 & 7) << 3;
                                            if (((j10 >> i23) & 255) == 128) {
                                                iArr = iArr2;
                                                jArr2[i22] = ((~(255 << i23)) & j10) | (((long) (i18 & 127)) << i23);
                                                jArr2[i16] = (jArr2[i16] & (~(255 << i17))) | (128 << i17);
                                                iArr[iE2] = iArr[i21];
                                                iArr[i21] = 0;
                                                objArr[iE2] = objArr[i21];
                                                objArr[i21] = null;
                                                iB = i21;
                                                i3 = i14;
                                            } else {
                                                int i24 = i14;
                                                iArr = iArr2;
                                                jArr2[i22] = (((long) (i18 & 127)) << i23) | ((~(255 << i23)) & j10);
                                                int i25 = iB;
                                                if (i25 == -1) {
                                                    i3 = i24;
                                                    iB = BY1.b(jArr2, i21 + 1, i3);
                                                } else {
                                                    i3 = i24;
                                                    iB = i25;
                                                }
                                                iArr[iB] = iArr[iE2];
                                                iArr[iE2] = iArr[i21];
                                                iArr[i21] = iArr[iB];
                                                objArr[iB] = objArr[iE2];
                                                objArr[iE2] = objArr[i21];
                                                objArr[i21] = objArr[iB];
                                                i21--;
                                            }
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i15 = i21 + 1;
                                            i14 = i3;
                                            j3 = j3;
                                            iArr2 = iArr;
                                        }
                                        j6 = 128;
                                        j8 = 254;
                                    }
                                }
                                j = j3;
                                this.f = BY1.c(this.d) - this.e;
                            }
                            iE = e(i2);
                        } else {
                            i2 = i5;
                        }
                        j = j3;
                        int iE3 = BY1.e(this.d);
                        long[] jArr3 = this.a;
                        int[] iArr3 = this.b;
                        Object[] objArr2 = this.c;
                        int i26 = this.d;
                        g(iE3);
                        long[] jArr4 = this.a;
                        int[] iArr4 = this.b;
                        Object[] objArr3 = this.c;
                        int i27 = this.d;
                        int i28 = 0;
                        while (i28 < i26) {
                            if (((jArr3[i28 >> 3] >> ((i28 & 7) << 3)) & j7) < 128) {
                                int i29 = iArr3[i28];
                                int iHashCode3 = Integer.hashCode(i29) * (-862048943);
                                int i30 = iHashCode3 ^ (iHashCode3 << 16);
                                int iE4 = e(i30 >>> 7);
                                long j11 = i30 & 127;
                                int i31 = iE4 >> 3;
                                int i32 = (iE4 & 7) << 3;
                                long j12 = (jArr4[i31] & (~(255 << i32))) | (j11 << i32);
                                jArr4[i31] = j12;
                                jArr4[(((iE4 - 7) & i27) + (i27 & 7)) >> 3] = j12;
                                iArr4[iE4] = i29;
                                objArr3[iE4] = objArr2[i28];
                            }
                            i28++;
                            jArr3 = jArr3;
                            iArr3 = iArr3;
                            j7 = 255;
                        }
                        iE = e(i2);
                    }
                } else {
                    j = j3;
                }
                this.e++;
                int i33 = this.f;
                long[] jArr5 = this.a;
                int i34 = iE >> 3;
                long j13 = jArr5[i34];
                int i35 = (iE & 7) << 3;
                this.f = i33 - (((j13 >> i35) & 255) != 128 ? 0 : 1);
                int i36 = this.d;
                long j14 = (j13 & (~(255 << i35))) | (j << i35);
                jArr5[i34] = j14;
                jArr5[(((iE - 7) & i36) + (i36 & 7)) >> 3] = j14;
                return iE;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
            b = b;
        }
    }

    public final int e(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1495Oj1)) {
            return false;
        }
        C1495Oj1 c1495Oj1 = (C1495Oj1) obj;
        if (c1495Oj1.e != this.e) {
            return false;
        }
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (c1495Oj1.f(i5) != null || !c1495Oj1.c(i5)) {
                                    return false;
                                }
                            } else if (!obj2.equals(c1495Oj1.f(i5))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public final Object f(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void g(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, BY1.f(i)) : 0;
        this.d = iMax;
        if (iMax == 0) {
            jArr = BY1.a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.f = BY1.c(this.d) - this.e;
        this.b = new int[iMax];
        this.c = new Object[iMax];
    }

    public final Object h(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.e--;
        long[] jArr2 = this.a;
        int i9 = this.d;
        int i10 = iNumberOfTrailingZeros >> 3;
        int i11 = (iNumberOfTrailingZeros & 7) << 3;
        long j4 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
        jArr2[i10] = j4;
        jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j4;
        Object[] objArr = this.c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i6);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iHashCode;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iHashCode;
                }
            }
        }
        return i;
    }

    public final void i(int i, Object obj) {
        int iD = d(i);
        this.b[iD] = i;
        this.c[iD] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[DONT_INVERT, PHI: r8
  0x006c: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002e, B:22:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006e A[LOOP:0: B:9:0x0020->B:24:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071 A[EDGE_INSN: B:28:0x0071->B:25:0x0071 BREAK  A[LOOP:0: B:9:0x0020->B:24:0x006e], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ C1495Oj1() {
        this(6);
    }
}
