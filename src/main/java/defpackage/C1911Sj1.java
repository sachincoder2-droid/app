package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Sj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1911Sj1 {
    public long[] a = BY1.a;
    public long[] b = AbstractC8984xR0.a;
    public int[] c = AbstractC3300cC0.a;
    public int d;
    public int e;
    public int f;

    public C1911Sj1(int i) {
        if (i >= 0) {
            c(BY1.g(i));
        } else {
            Zg3.d("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i) {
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

    public final int b(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.d;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = (((long) i2) * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i4) & i3;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        throw new NoSuchElementException(AbstractC6079mb1.d(j, "Cannot find value for key "));
    }

    public final void c(int i) {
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
        this.b = new long[iMax];
        this.c = new int[iMax];
    }

    public final void d(int i, long j) {
        long j2;
        int i2;
        int i3;
        int i4;
        byte b = -862048943;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.d;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j3 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j4 = i7;
            int i13 = i10;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    i3 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            int i14 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iA = a(i6);
                long j7 = 128;
                long j8 = 255;
                if (this.f != 0 || ((this.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j2 = j4;
                    i2 = 0;
                } else {
                    int i15 = this.d;
                    if (i15 > 8) {
                        i4 = i6;
                        if (Long.compareUnsigned(((long) this.e) * 32, ((long) i15) * 25) <= 0) {
                            long[] jArr2 = this.a;
                            int i16 = this.d;
                            long[] jArr3 = this.b;
                            int[] iArr = this.c;
                            BY1.a(jArr2, i16);
                            int iB = -1;
                            int i17 = 0;
                            while (i17 != i16) {
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j9 = (jArr2[i18] >> i19) & 255;
                                if (j9 == j7) {
                                    int i20 = i17;
                                    i17++;
                                    iB = i20;
                                } else if (j9 != 254) {
                                    i17++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr3[i17]) * (-862048943);
                                    int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i22 = i21 >>> 7;
                                    int iA2 = a(i22);
                                    int i23 = i22 & i16;
                                    if (((iA2 - i23) & i16) / 8 == ((i17 - i23) & i16) / i14) {
                                        jArr2[i18] = (((long) (i21 & 127)) << i19) | (jArr2[i18] & (~(255 << i19)));
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17++;
                                        j7 = 128;
                                    } else {
                                        int i24 = iB;
                                        int i25 = iA2 >> 3;
                                        long j10 = jArr2[i25];
                                        int i26 = (iA2 & 7) << 3;
                                        if (((j10 >> i26) & 255) == 128) {
                                            jArr2[i25] = (j10 & (~(255 << i26))) | (((long) (i21 & 127)) << i26);
                                            jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (128 << i19);
                                            jArr3[iA2] = jArr3[i17];
                                            jArr3[i17] = 0;
                                            iArr[iA2] = iArr[i17];
                                            iArr[i17] = 0;
                                            iB = i17;
                                        } else {
                                            int i27 = i17;
                                            jArr2[i25] = (((long) (i21 & 127)) << i26) | (j10 & (~(255 << i26)));
                                            iB = i24 == -1 ? BY1.b(jArr2, i27 + 1, i16) : i24;
                                            jArr3[iB] = jArr3[iA2];
                                            jArr3[iA2] = jArr3[i27];
                                            jArr3[i27] = jArr3[iB];
                                            iArr[iB] = iArr[iA2];
                                            iArr[iA2] = iArr[i27];
                                            iArr[i27] = iArr[iB];
                                            i17 = i27 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i17++;
                                        j7 = 128;
                                        i14 = 8;
                                    }
                                }
                            }
                            i2 = 0;
                            this.f = BY1.c(this.d) - this.e;
                        }
                        j2 = j4;
                        iA = a(i4);
                    } else {
                        i4 = i6;
                    }
                    i2 = 0;
                    int iE = BY1.e(this.d);
                    long[] jArr4 = this.a;
                    long[] jArr5 = this.b;
                    int[] iArr2 = this.c;
                    int i28 = this.d;
                    c(iE);
                    long[] jArr6 = this.a;
                    long[] jArr7 = this.b;
                    int[] iArr3 = this.c;
                    int i29 = this.d;
                    int i30 = 0;
                    while (i30 < i28) {
                        if (((jArr4[i30 >> 3] >> ((i30 & 7) << 3)) & j8) < 128) {
                            long j11 = jArr5[i30];
                            int iHashCode3 = Long.hashCode(j11) * (-862048943);
                            int i31 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = a(i31 >>> 7);
                            int i32 = iA3 >> 3;
                            int i33 = (iA3 & 7) << 3;
                            long j12 = (((long) (i31 & 127)) << i33) | (jArr6[i32] & (~(255 << i33)));
                            jArr6[i32] = j12;
                            jArr6[(((iA3 - 7) & i29) + (i29 & 7)) >> 3] = j12;
                            jArr7[iA3] = j11;
                            iArr3[iA3] = iArr2[i30];
                        }
                        i30++;
                        jArr4 = jArr4;
                        jArr5 = jArr5;
                        j4 = j4;
                        j8 = 255;
                    }
                    j2 = j4;
                    iA = a(i4);
                }
                this.e++;
                int i34 = this.f;
                long[] jArr8 = this.a;
                int i35 = iA >> 3;
                long j13 = jArr8[i35];
                int i36 = (iA & 7) << 3;
                this.f = i34 - (((j13 >> i36) & 255) != 128 ? i2 : 1);
                int i37 = this.d;
                long j14 = (j13 & (~(255 << i36))) | (j2 << i36);
                jArr8[i35] = j14;
                jArr8[(((iA - 7) & i37) + (i37 & 7)) >> 3] = j14;
                i3 = ~iA;
                break;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
            i6 = i6;
            b = b;
        }
        if (i3 < 0) {
            i3 = ~i3;
        }
        this.b[i3] = j;
        this.c[i3] = i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0063 A[LOOP:0: B:14:0x0023->B:28:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0066 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1911Sj1)) {
            return false;
        }
        C1911Sj1 c1911Sj1 = (C1911Sj1) obj;
        if (c1911Sj1.e != this.e) {
            return false;
        }
        long[] jArr = this.b;
        int[] iArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            if (iArr[i5] != c1911Sj1.b(jArr[i5])) {
                                return false;
                            }
                            i2 = 8;
                        }
                        j >>= i2;
                    }
                    if (i3 == i2) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.b;
        int[] iArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            long j2 = jArr[i5];
                            iHashCode += Integer.hashCode(iArr[i5]) ^ Long.hashCode(j2);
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

    public final String toString() {
        int i;
        int i2;
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.b;
        int[] iArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            i2 = i3;
                            long j2 = jArr[i7];
                            int i8 = iArr[i7];
                            sb.append(j2);
                            sb.append("=");
                            sb.append(i8);
                            i4++;
                            if (i4 < this.e) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i9 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i9;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
