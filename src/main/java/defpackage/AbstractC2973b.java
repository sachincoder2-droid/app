package defpackage;

import java.io.EOFException;

/* JADX INFO: renamed from: b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2973b {
    public static final byte[] a = "0123456789abcdef".getBytes(SD.a);

    public static final String a(C0702Gt c0702Gt, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (c0702Gt.g(j2) == 13) {
                String strO = c0702Gt.O(j2, SD.a);
                c0702Gt.r(2L);
                return strO;
            }
        }
        String strO2 = c0702Gt.O(j, SD.a);
        c0702Gt.r(1L);
        return strO2;
    }

    public static final int b(C0702Gt c0702Gt, C6971pv1 c6971pv1, boolean z) {
        int i;
        int i2;
        A22 a22;
        byte[] bArr;
        int i3;
        A22 a23 = c0702Gt.O;
        int i4 = -2;
        if (a23 == null) {
            return z ? -2 : -1;
        }
        int i5 = a23.b;
        int i6 = a23.c;
        byte[] bArr2 = a23.a;
        A22 a24 = a23;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int[] iArr = c6971pv1.P;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (a24 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr2[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            a24 = a24.f;
                            i2 = a24.b;
                            i6 = a24.c;
                            bArr2 = a24.a;
                            if (a24 == a23) {
                                a24 = null;
                            }
                        } else {
                            i2 = i13;
                        }
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i16 = (i10 * (-1)) + i11;
            while (true) {
                int i17 = i5 + 1;
                int i18 = i11 + 1;
                if ((bArr2[i5] & 255) != iArr[i11]) {
                    return i7;
                }
                boolean z2 = i18 == i16;
                if (i17 == i6) {
                    A22 a25 = a24.f;
                    i3 = a25.b;
                    int i19 = a25.c;
                    bArr = a25.a;
                    if (a25 != a23) {
                        a22 = a25;
                        i6 = i19;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        i6 = i19;
                        a22 = null;
                    }
                } else {
                    a22 = a24;
                    bArr = bArr2;
                    i3 = i17;
                }
                if (z2) {
                    i = iArr[i18];
                    i2 = i3;
                    bArr2 = bArr;
                    a24 = a22;
                    break;
                }
                i5 = i3;
                bArr2 = bArr;
                a24 = a22;
                i11 = i18;
            }
            if (i >= 0) {
                return i;
            }
            i8 = -i;
            i5 = i2;
            i4 = -2;
        }
        return z ? i4 : i7;
    }
}
