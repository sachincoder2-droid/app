package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;

/* JADX INFO: renamed from: hf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4763hf3 {
    public static C6986pz0 a;

    public static final void a(N7 n7, C9489zJ1 c9489zJ1) {
        boolean zC = AbstractC7158qc3.c(c9489zJ1);
        D50 d50 = (D50) n7.O;
        D50 d51 = (D50) n7.Q;
        if (zC) {
            AbstractC0450Ei.y((C6056mW[]) d51.e, null);
            d51.d = 0;
            AbstractC0450Ei.y((C6056mW[]) d50.e, null);
            d50.d = 0;
            n7.P = 0L;
        }
        boolean zE = AbstractC7158qc3.e(c9489zJ1);
        long j = c9489zJ1.b;
        if (!zE) {
            List list = c9489zJ1.k;
            if (list == null) {
                list = Q50.O;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1834Rq0 c1834Rq0 = (C1834Rq0) list.get(i);
                long j2 = c1834Rq0.a;
                long j3 = c1834Rq0.c;
                d51.a(C1935Sp1.e(j3), j2);
                d50.a(C1935Sp1.f(j3), j2);
            }
            long j4 = c9489zJ1.l;
            d51.a(C1935Sp1.e(j4), j);
            d50.a(C1935Sp1.f(j4), j);
        }
        if (AbstractC7158qc3.e(c9489zJ1) && j - n7.P > 40) {
            AbstractC0450Ei.y((C6056mW[]) d51.e, null);
            d51.d = 0;
            AbstractC0450Ei.y((C6056mW[]) d50.e, null);
            d50.d = 0;
            n7.P = 0L;
        }
        n7.P = j;
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static SharedPreferences c(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final void d(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            Cf3.c("At least one point must be provided");
            throw null;
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            System.arraycopy(fArr4[i9], 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float fB = b(fArr7, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr8[i11] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr9 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < i9 ? 0.0f : b(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fB2 = b(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fB2 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fB2 / fArr10[i14];
        }
    }
}
