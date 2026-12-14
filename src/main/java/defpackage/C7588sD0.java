package defpackage;

/* JADX INFO: renamed from: sD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7588sD0 {
    public static final float[] P = {0.17f, 0.31f, 0.46f, 0.61f, 0.78f, 0.96f};
    public static final int[] Q = {28, 48, 70, 90, 116, 150};
    public int[] A;
    public final float[] B;
    public final float[] C;
    public final float D;
    public final float[] E;
    public final float[] F;
    public final float[] G;
    public final float[] H;
    public final float I;
    public final float J;
    public final float K;
    public final float L;
    public final float M;
    public final float N;
    public final float O;
    public final float a;
    public final float b;
    public final float c;
    public final boolean d;
    public final float e;
    public final float f;
    public final float g;
    public final float[] h;
    public final float[] i;
    public final float j;
    public final int k;
    public final float[] l;
    public final float[] m;
    public final int[] n;
    public final int[] o;
    public final int[] p;
    public int q;
    public int[] r;
    public int[] s;
    public final int[] t;
    public final int[] u;
    public final int[] v;
    public int[] w;
    public final int x;
    public final int[] y;
    public final int[] z;

    public C7588sD0(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        boolean z = f2 >= f;
        this.d = z;
        this.e = f / 2.0f;
        this.f = (z ? 0.4f : 0.38f) * f2;
        this.g = Math.min(f * 0.47f, (f2 * 0.36f) / 0.82f);
        float[] fArr = new float[6];
        for (int i = 0; i < 6; i++) {
            fArr[i] = this.g * P[i];
        }
        this.h = fArr;
        float[] fArr2 = new float[6];
        for (int i2 = 0; i2 < 6; i2++) {
            fArr2[i2] = this.h[i2] * 0.82f;
        }
        this.i = fArr2;
        this.j = Math.min(this.a, this.b) * 0.042f;
        int iL = AbstractC0450Ei.L(Q);
        this.k = iL;
        this.l = new float[iL];
        this.m = new float[iL];
        this.n = new int[iL];
        this.o = new int[36];
        this.p = new int[36];
        this.t = new int[6];
        this.u = new int[6];
        this.v = new int[iL];
        this.x = 44;
        this.y = new int[44];
        this.z = new int[44];
        this.B = new float[44];
        this.C = new float[44];
        this.D = this.g * 0.7f;
        float[] fArr3 = new float[7];
        for (int i3 = 0; i3 < 7; i3++) {
            fArr3[i3] = (float) (Math.cos(a(i3)) * ((double) this.D));
        }
        this.E = fArr3;
        float[] fArr4 = new float[7];
        for (int i4 = 0; i4 < 7; i4++) {
            fArr4[i4] = (float) (Math.sin(a(i4)) * ((double) this.D));
        }
        this.F = fArr4;
        float[] fArr5 = new float[7];
        for (int i5 = 0; i5 < 7; i5++) {
            fArr5[i5] = (float) (Math.cos(a(i5) + 0.6d) * ((double) (this.g * 1.12f)));
        }
        this.G = fArr5;
        float[] fArr6 = new float[7];
        for (int i6 = 0; i6 < 7; i6++) {
            fArr6[i6] = (float) (Math.sin(a(i6) + 0.6d) * ((double) (this.g * 0.82f * 1.12f)));
        }
        this.H = fArr6;
        float f4 = this.c;
        float f5 = 21.0f * f4;
        this.I = f5;
        this.J = (f4 * 17.0f) + f5;
        this.K = (float) (Math.sin(0.4487989505128276d) * ((double) (this.D * 2.0f)) * ((double) 0.94f));
        float f6 = this.b;
        boolean z2 = this.d;
        this.L = (z2 ? 0.735f : 0.8f) * f6;
        this.M = (z2 ? 0.625f : 0.6f) * f6;
        this.N = f6 * 0.09f;
        this.O = this.c * 28.0f;
    }

    public static double a(int i) {
        return (((((double) i) * 2.0d) * 3.141592653589793d) / ((double) 7)) - 1.5707963267948966d;
    }
}
