package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class D50 {
    public final boolean a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public Object f;
    public Object g;
    public final Object h;

    public D50() {
        int i;
        this.a = false;
        this.b = 1;
        int iC = AbstractC0094Ax.C(1);
        if (iC == 0) {
            i = 3;
        } else {
            if (iC != 1) {
                throw new C6288nN();
            }
            i = 2;
        }
        this.c = i;
        this.e = new C6056mW[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public void a(float f, long j) {
        int i = (this.d + 1) % 20;
        this.d = i;
        C6056mW[] c6056mWArr = (C6056mW[]) this.e;
        C6056mW c6056mW = c6056mWArr[i];
        if (c6056mW != null) {
            c6056mW.a = j;
            c6056mW.b = f;
        } else {
            C6056mW c6056mW2 = new C6056mW();
            c6056mW2.a = j;
            c6056mW2.b = f;
            c6056mWArr[i] = c6056mW2;
        }
    }

    public float b(float f) {
        int i;
        float[] fArr;
        float[] fArr2;
        boolean z;
        float f2;
        float fSignum;
        float f3 = 0.0f;
        if (f <= 0.0f) {
            Cf3.d("maximumVelocity should be a positive value. You specified=" + f);
            throw null;
        }
        int i2 = this.d;
        C6056mW[] c6056mWArr = (C6056mW[]) this.e;
        C6056mW c6056mW = c6056mWArr[i2];
        if (c6056mW == null) {
            f2 = 0.0f;
        } else {
            int i3 = 0;
            C6056mW c6056mW2 = c6056mW;
            do {
                C6056mW c6056mW3 = c6056mWArr[i2];
                boolean z2 = this.a;
                i = this.b;
                fArr = (float[]) this.f;
                fArr2 = (float[]) this.g;
                if (c6056mW3 == null) {
                    z = z2;
                    break;
                }
                long j = c6056mW.a;
                int i4 = i2;
                long j2 = c6056mW3.a;
                float f4 = j - j2;
                z = z2;
                float fAbs = Math.abs(j2 - c6056mW2.a);
                c6056mW2 = (i == 1 || z) ? c6056mW3 : c6056mW;
                if (f4 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i3] = c6056mW3.b;
                fArr2[i3] = -f4;
                i2 = (i4 == 0 ? 20 : i4) - 1;
                i3++;
            } while (i3 < 20);
            if (i3 >= this.c) {
                int iC = AbstractC0094Ax.C(i);
                if (iC == 0) {
                    try {
                        float[] fArr3 = (float[]) this.h;
                        AbstractC4763hf3.d(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iC != 1) {
                        throw new C6288nN();
                    }
                    int i5 = i3 - 1;
                    float f5 = fArr2[i5];
                    int i6 = i5;
                    float fAbs2 = 0.0f;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f6 = fArr2[i7];
                        if (f5 != f6) {
                            float f7 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f5 - f6);
                            fAbs2 += Math.abs(f7) * (f7 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i6 == i5) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i6--;
                        f5 = f6;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f3 = fSignum * 1000;
            } else {
                f3 = 0.0f;
            }
            f2 = 0.0f;
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        return f3 > f2 ? AbstractC9316yf3.e(f3, f) : AbstractC9316yf3.b(f3, -f);
    }

    public void c() {
        this.b = 1;
        this.f = (C2892ag1) this.e;
        this.d = 0;
    }

    public boolean d() {
        int[] iArr;
        C2519Yf1 c2519Yf1C = ((C2892ag1) this.f).b.c();
        int iA = c2519Yf1C.a(6);
        if ((iA == 0 || ((ByteBuffer) c2519Yf1C.R).get(iA + c2519Yf1C.O) == 0) && this.c != 65039) {
            return this.a && ((iArr = (int[]) this.h) == null || Arrays.binarySearch(iArr, ((C2892ag1) this.f).b.a(0)) < 0);
        }
        return true;
    }

    public D50(C2892ag1 c2892ag1, boolean z, int[] iArr) {
        this.b = 1;
        this.e = c2892ag1;
        this.f = c2892ag1;
        this.a = z;
        this.h = iArr;
    }
}
