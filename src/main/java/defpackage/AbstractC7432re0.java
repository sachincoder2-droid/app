package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: re0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7432re0 {
    public static final float[] a;

    static {
        long[] jArr = BY1.a;
        int iG = BY1.g(0);
        int iMax = iG > 0 ? Math.max(7, BY1.f(iG)) : 0;
        if (iMax != 0) {
            int i = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i];
            Arrays.fill(jArr2, 0, i, -9187201950435737472L);
            jArr = jArr2;
        }
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        float[] fArr = new float[iMax];
        a = new float[0];
    }
}
