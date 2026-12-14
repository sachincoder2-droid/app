package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ak2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2912ak2 {
    public static final C8128uE0 d = new C8128uE0();
    public static volatile C2912ak2 e;
    public final C0109Ba2 a;
    public final Object b = new Object();
    public volatile boolean c;

    public C2912ak2(C0109Ba2 c0109Ba2) {
        this.a = c0109Ba2;
    }

    public static float[] a(float[] fArr, boolean[] zArr) {
        int i = 0;
        for (boolean z : zArr) {
            if (z) {
                i++;
            }
        }
        if (i == 0) {
            return new float[0];
        }
        float[] fArr2 = new float[i * 512];
        int length = zArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (zArr[i3]) {
                System.arraycopy(fArr, i3 * 512, fArr2, i2, 512);
                i2 += 512;
            }
        }
        return fArr2;
    }

    public final float[] b(float[] fArr) {
        C5911ly1 c5911ly1D = d(fArr);
        return c5911ly1D == null ? new float[0] : a(fArr, (boolean[]) c5911ly1D.O);
    }

    public final C5911ly1 c(float[] fArr) {
        int i;
        boolean z;
        int i2;
        int i3;
        C5911ly1 c5911ly1D = d(fArr);
        C4786hk2 c4786hk2 = C4786hk2.h;
        if (c5911ly1D == null) {
            return new C5911ly1(new float[0], c4786hk2);
        }
        boolean[] zArr = (boolean[]) c5911ly1D.O;
        float[] fArrA = a(fArr, zArr);
        int length = zArr.length;
        int i4 = 0;
        while (true) {
            i = -1;
            if (i4 >= length) {
                i4 = -1;
                break;
            }
            if (zArr[i4]) {
                break;
            }
            i4++;
        }
        if (i4 >= 0) {
            int length2 = zArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i5 = length2 - 1;
                    if (zArr[length2]) {
                        i = length2;
                        break;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    length2 = i5;
                }
            }
            if (i4 <= i) {
                boolean z2 = true;
                int i6 = 0;
                int i7 = 0;
                i2 = 0;
                int i8 = i4;
                while (true) {
                    if (zArr[i8]) {
                        i7++;
                        i6 = 0;
                    } else {
                        i6++;
                        if (i6 > 2) {
                            z2 = false;
                        }
                        if (i6 > i2) {
                            i2 = i6;
                        }
                    }
                    if (i8 == i) {
                        break;
                    }
                    i8++;
                }
                i3 = i7;
                z = z2;
            } else {
                z = true;
                i2 = 0;
                i3 = 0;
            }
            c4786hk2 = new C4786hk2(i3, i4 <= 2, z, i >= zArr.length + (-3), i4 / zArr.length, (i + 1) / zArr.length, i2 / zArr.length);
        }
        return new C5911ly1(fArrA, c4786hk2);
    }

    public final C5911ly1 d(float[] fArr) {
        int i = 512;
        if (fArr.length < 512) {
            return null;
        }
        int length = fArr.length / 512;
        boolean[] zArr = new boolean[length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 * 512;
            float f = fArr[i4];
            int i5 = i4 + 512;
            double d2 = 0.0d;
            int i6 = 0;
            while (i4 < i5) {
                float f2 = fArr[i4];
                boolean[] zArr2 = zArr;
                d2 += (double) (f2 * f2);
                if ((f2 >= 0.0f) != (f >= 0.0f)) {
                    i6++;
                }
                i4++;
                f = f2;
                zArr = zArr2;
                i = 512;
            }
            boolean[] zArr3 = zArr;
            if (((float) Math.sqrt(d2 / ((double) i))) >= 0.0035f) {
                float f3 = i6 / i;
                if (0.012f <= f3 && f3 <= 0.45f) {
                    zArr3[i2] = true;
                    i3++;
                }
            }
            i2++;
            zArr = zArr3;
            i = 512;
        }
        boolean[] zArr4 = zArr;
        C0109Ba2 c0109Ba2 = this.a;
        if ((i3 * 512) / 16000.0f < 1.0f || c0109Ba2 == null || this.c) {
            return new C5911ly1(zArr4, Boolean.FALSE);
        }
        boolean[] zArr5 = new boolean[length];
        synchronized (this.b) {
            try {
                Arrays.fill(c0109Ba2.b, 0.0f);
                Arrays.fill(c0109Ba2.c, 0.0f);
                for (int i7 = 0; i7 < length; i7++) {
                    try {
                        if (c0109Ba2.a(fArr, i7 * 512) >= 0.5f && zArr4[i7]) {
                            zArr5[i7] = true;
                        }
                    } catch (Throwable unused) {
                        this.c = true;
                        return new C5911ly1(zArr4, Boolean.FALSE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new C5911ly1(zArr5, Boolean.TRUE);
    }
}
