package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class PV2 {
    public static final long k = Hg3.a("<s>");
    public static final /* synthetic */ int l = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long[] e;
    public final byte[] f;
    public final long[] g;
    public final byte[] h;
    public final long[] i;
    public final byte[] j;

    public PV2(float f, float f2, float f3, float f4, long[] jArr, byte[] bArr, long[] jArr2, byte[] bArr2, long[] jArr3, byte[] bArr3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = jArr;
        this.f = bArr;
        this.g = jArr2;
        this.h = bArr2;
        this.i = jArr3;
        this.j = bArr3;
    }

    public static int a(long[] jArr, byte[] bArr, long j) {
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            return -1;
        }
        return bArr[iBinarySearch] & 255;
    }

    public final double b(long j, long j2, long j3) {
        double d;
        int iA = a(this.i, this.j, ((((j * (-7046029254386353131L)) ^ j2) * (-752820567940820613L)) ^ j3) * (-4417276706812531889L));
        if (iA >= 0) {
            return ((double) (-iA)) / 32.0d;
        }
        int iA2 = a(this.g, this.h, ((j2 * (-7046029254386353131L)) ^ j3) * (-4417276706812531889L));
        float f = this.c;
        if (iA2 >= 0) {
            d = f;
        } else {
            iA2 = a(this.e, this.f, j3);
            if (iA2 < 0) {
                return this.d;
            }
            d = 2 * f;
        }
        return d - (((double) iA2) / 32.0d);
    }

    public final Double c(long j) {
        int iA = a(this.e, this.f, j);
        if (iA >= 0) {
            return Double.valueOf(((double) (-iA)) / 32.0d);
        }
        return null;
    }
}
