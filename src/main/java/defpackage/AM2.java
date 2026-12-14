package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class AM2 {
    public final InterfaceC0139Bi0 a;
    public final ExecutorService b = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(15));
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public float[] f = new float[0];
    public final ArrayList g = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
    public volatile boolean h;
    public volatile long i;
    public volatile long j;
    public volatile boolean k;
    public volatile boolean l;

    public AM2(C2650Zm0 c2650Zm0) {
        this.a = c2650Zm0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    public final void a(byte[] bArr) {
        float[] fArrCopyOfRange;
        float[] fArr;
        float f;
        float f2;
        int i = 2;
        int length = bArr.length / 2;
        float[] fArr2 = new float[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            fArr2[i3] = ((short) ((bArr[i2] & 255) | (bArr[i2 + 1] << 8))) / 32768.0f;
            i2 += 2;
        }
        float[] fArr3 = this.f;
        if (fArr3.length != 0) {
            int length2 = fArr3.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr3, length2 + length);
            System.arraycopy(fArr2, 0, fArrCopyOf, length2, length);
            fArr2 = fArrCopyOf;
        }
        int i4 = 512;
        float[] fArr4 = new float[512];
        int i5 = 0;
        while (true) {
            int i6 = i5 + 512;
            if (i6 > fArr2.length) {
                break;
            }
            System.arraycopy(fArr2, i5, fArr4, 0, i4);
            float f3 = 0.0f;
            for (int i7 = 0; i7 < i4; i7++) {
                f3 += fArr4[i7];
            }
            float f4 = i4;
            float f5 = f3 / f4;
            float f6 = 0.0f;
            for (int i8 = 0; i8 < i4; i8++) {
                float f7 = fArr4[i8] - f5;
                f6 += f7 * f7;
            }
            if (((float) Math.sqrt(f6 / f4)) < 0.01f) {
                fArr = fArr2;
                f2 = 0.0f;
            } else {
                float f8 = 16000;
                int i9 = (int) (f8 / 500.0f);
                if (i9 < i) {
                    i9 = i;
                }
                int i10 = (int) (f8 / 70.0f);
                if (i10 > 256) {
                    i10 = 256;
                }
                if (i10 <= i9) {
                    fArr = fArr2;
                } else {
                    float[] fArr5 = new float[i10 + 1];
                    if (i9 <= i10) {
                        f = 0.0f;
                        int i11 = i9;
                        while (true) {
                            int i12 = 512 - i11;
                            float f9 = 0.0f;
                            float f10 = 0.0f;
                            float f11 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                float f12 = fArr4[i13] - f5;
                                float f13 = fArr4[i13 + i11] - f5;
                                f11 = (f12 * f13) + f11;
                                f9 = (f12 * f12) + f9;
                                f10 = (f13 * f13) + f10;
                            }
                            float f14 = f9 * f10;
                            fArr = fArr2;
                            float fSqrt = (float) Math.sqrt(f14);
                            float f15 = fSqrt > 0.0f ? f11 / fSqrt : 0.0f;
                            fArr5[i11] = f15;
                            if (f15 > f) {
                                f = f15;
                            }
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                            fArr2 = fArr;
                        }
                    } else {
                        fArr = fArr2;
                        f = 0.0f;
                    }
                    if (f >= 0.45f) {
                        float f16 = f * 0.95f;
                        if (i9 > i10) {
                            i9 = 0;
                            break;
                        }
                        while (fArr5[i9] < f16) {
                            if (i9 == i10) {
                                i9 = 0;
                                break;
                            }
                            i9++;
                        }
                        if (i9 != 0) {
                            f2 = f8 / i9;
                        }
                    }
                }
                f2 = 0.0f;
            }
            if (f2 > 0.0f) {
                synchronized (this) {
                    if (this.g.size() < 600) {
                        this.g.add(Float.valueOf(f2));
                    }
                }
            }
            i5 = i6;
            fArr2 = fArr;
            i4 = 512;
            i = 2;
        }
        float[] fArr6 = fArr2;
        if (i5 < fArr6.length) {
            int length3 = fArr6.length;
            AbstractC5813lb3.d(length3, fArr6.length);
            fArrCopyOfRange = Arrays.copyOfRange(fArr6, i5, length3);
        } else {
            fArrCopyOfRange = new float[0];
        }
        this.f = fArrCopyOfRange;
    }

    public final void b(long j) {
        synchronized (this) {
            this.g.clear();
            this.f = new float[0];
        }
        this.c.clear();
        this.i = System.currentTimeMillis() + j;
        this.h = true;
    }
}
