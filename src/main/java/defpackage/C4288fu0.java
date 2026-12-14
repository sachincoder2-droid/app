package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;

/* JADX INFO: renamed from: fu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4288fu0 extends AbstractC0296Cv1 {
    public static final String[] T = {"NEURAL", "SYS 01", "VOX", "CORE", "LINK", "MEM"};
    public static final float[] U = {0.7f, 2.27f, 3.84f, 5.41f};
    public static final float[] V = {0.5f, 1.0f};
    public static final float[] W;
    public static final float[] X;
    public static final float[] Y;
    public static final float[] Z;
    public static final C8890x5 a0;
    public C3485cu0 A;
    public C8890x5 B;
    public float[] C;
    public float[] D;
    public float[] E;
    public float[][] F;
    public final int[] G;
    public float[][] H;
    public final int[] I;
    public float[][] J;
    public final int[] K;
    public float[][] L;
    public float[][] M;
    public float[][] N;
    public double O;
    public float P;
    public float Q;
    public final float[] R;
    public float S;
    public final boolean e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Path n;
    public final RectF o;
    public final C4020eu0 p;
    public final RadialGradient[] q;
    public RadialGradient r;
    public RadialGradient s;
    public final float[] t;
    public final float[] u;
    public final float[] v;
    public final float[][] w;
    public final int[] x;
    public final float[] y;
    public final float[] z;

    /* JADX WARN: Type inference failed for: r10v0, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v0, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [float[], java.io.Serializable] */
    static {
        float[] fArr = new float[6];
        for (int i = 0; i < 6; i++) {
            fArr[i] = ((i + 0.5f) / 6) * 6.2831855f;
        }
        W = fArr;
        X = new float[]{0.3667f, 0.7f, 1.0333f};
        float[] fArr2 = new float[4];
        for (int i2 = 0; i2 < 4; i2++) {
            fArr2[i2] = ((i2 + 0.5f) / 4) * 6.2831855f;
        }
        Y = fArr2;
        Z = new float[]{0.7f, 1.3f};
        a0 = new C8890x5(new float[0], new float[0], new int[0], new int[0], new float[0], 8);
    }

    public C4288fu0(boolean z) {
        super(EnumC0400Dv1.HUD_RED);
        this.e = z;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.BUTT;
        paint2.setStrokeCap(cap);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        this.h = paint3;
        this.i = new Paint(1);
        this.j = new Paint(1);
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.k = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTypeface(Typeface.MONOSPACE);
        paint5.setTextAlign(Paint.Align.LEFT);
        this.l = paint5;
        Paint paint6 = new Paint(1);
        paint6.setTypeface(Typeface.DEFAULT_BOLD);
        paint6.setTextAlign(Paint.Align.CENTER);
        paint6.setLetterSpacing(0.12f);
        this.m = paint6;
        Path path = new Path();
        path.addCircle(0.0f, 0.0f, 1.0f, Path.Direction.CW);
        this.n = path;
        this.o = new RectF();
        C4020eu0 c4020eu0 = new C4020eu0();
        c4020eu0.b = -54724;
        c4020eu0.c = -29566;
        c4020eu0.d = -30176;
        c4020eu0.e = -14286;
        this.p = c4020eu0;
        this.q = new RadialGradient[11];
        float[] fArr = new float[96];
        for (int i = 0; i < 96; i++) {
            fArr[i] = (float) Math.cos((i * 6.2831855f) / 96);
        }
        this.t = fArr;
        float[] fArr2 = new float[96];
        for (int i2 = 0; i2 < 96; i2++) {
            fArr2[i2] = (float) Math.sin((i2 * 6.2831855f) / 96);
        }
        this.u = fArr2;
        float[] fArr3 = new float[96];
        for (int i3 = 0; i3 < 96; i3++) {
            fArr3[i3] = 0.06f;
        }
        this.v = fArr3;
        float[][] fArr4 = new float[8][];
        for (int i4 = 0; i4 < 8; i4++) {
            fArr4[i4] = new float[384];
        }
        this.w = fArr4;
        this.x = new int[8];
        float[] fArr5 = new float[336];
        float[] fArr6 = new float[24];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < 180; i7++) {
            float f = (i7 * 6.2831855f) / 180;
            if (i7 % 15 == 0) {
                int i8 = i6 + 1;
                double d = f;
                fArr6[i6] = ((float) Math.cos(d)) * 2.077397f;
                i6 += 2;
                fArr6[i8] = ((float) Math.sin(d)) * 2.077397f;
            } else {
                int i9 = i5 + 1;
                double d2 = f;
                fArr5[i5] = ((float) Math.cos(d2)) * 2.05f;
                i5 += 2;
                fArr5[i9] = ((float) Math.sin(d2)) * 2.05f;
            }
        }
        this.y = fArr5;
        this.z = fArr6;
        this.B = a0;
        this.C = new float[0];
        this.D = new float[0];
        this.E = new float[0];
        float[][] fArr7 = new float[4][];
        for (int i10 = 0; i10 < 4; i10++) {
            fArr7[i10] = new float[0];
        }
        this.F = fArr7;
        this.G = new int[4];
        float[][] fArr8 = new float[3][];
        for (int i11 = 0; i11 < 3; i11++) {
            fArr8[i11] = new float[0];
        }
        this.H = fArr8;
        this.I = new int[3];
        float[][] fArr9 = new float[5][];
        for (int i12 = 0; i12 < 5; i12++) {
            fArr9[i12] = new float[0];
        }
        this.J = fArr9;
        this.K = new int[5];
        this.L = new float[0][];
        this.M = new float[0][];
        this.N = new float[0][];
        this.P = -1.0f;
        this.R = new float[3];
    }

    public static int e(float f) {
        return AbstractC9316yf3.i((int) (f * 255.0f), 0, 255);
    }

    public static float[][] h(float[] fArr, float[] fArr2, int[] iArr, int[] iArr2) {
        int length = iArr2.length;
        float[][] fArr3 = new float[length][];
        for (int i = 0; i < length; i++) {
            fArr3[i] = new float[iArr2[i] * 2];
        }
        int[] iArr3 = new int[iArr2.length];
        int length2 = fArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = iArr[i2];
            float[] fArr4 = fArr3[i3];
            int i4 = iArr3[i3];
            int i5 = i4 + 1;
            iArr3[i3] = i5;
            fArr4[i4] = fArr[i2];
            iArr3[i3] = i4 + 2;
            fArr4[i5] = fArr2[i2];
        }
        return fArr3;
    }

    /* JADX WARN: Code duplicated, block: B:209:0x080d  */
    /* JADX WARN: Type inference failed for: r14v21, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v91, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v62, types: [int[], java.io.Serializable] */
    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        int[] iArr;
        Paint paint;
        float f;
        float f2;
        int i;
        int i2;
        float fMax;
        float f3;
        float f4;
        float[][] fArr;
        Paint paint2;
        boolean z;
        int i3;
        float f5;
        float f6;
        float f7;
        Canvas canvas2;
        C4020eu0 c4020eu0;
        int i4;
        C4020eu0 c4020eu1;
        float fFloor;
        float f8;
        int[] iArr2;
        float fD;
        float fD2;
        float fD3;
        C4288fu0 c4288fu0 = this;
        int[] iArr3 = c4288fu0.x;
        Paint paint3 = c4288fu0.f;
        float f9 = c4288fu0.P;
        float f10 = f9 < 0.0f ? 0.0f : c9382yv1.d - f9;
        float f11 = 1.0f;
        if (f10 < 0.0f) {
            f10 += 1.0f;
        }
        c4288fu0.P = c9382yv1.d;
        float fH = AbstractC9316yf3.h((f10 * c4288fu0.a.P) / 1000.0f, 0.0f, 0.1f);
        c4288fu0.O += (double) fH;
        float f12 = 60.0f * fH;
        C3485cu0 c3485cu0 = (!c9382yv1.p || c4288fu0.e) ? C3485cu0.i : C3485cu0.h;
        if (c3485cu0.equals(c4288fu0.A)) {
            iArr = iArr3;
            paint = paint3;
            f = f12;
            f2 = fH;
        } else {
            c4288fu0.A = c3485cu0;
            XW2 xw2A = AbstractC9048xf3.a(45549);
            int i5 = c3485cu0.a;
            int i6 = c3485cu0.b + i5;
            float[] fArr2 = new float[i6 * 3];
            ?? r14 = new float[i6];
            int i7 = 0;
            while (i7 < i5) {
                float f13 = i7;
                int[] iArr4 = iArr3;
                float f14 = f11 - ((f13 / (i5 - f11)) * 2.0f);
                int i8 = i5;
                Paint paint4 = paint3;
                float fSqrt = (float) Math.sqrt(AbstractC9316yf3.b(f11 - (f14 * f14), 0.0f));
                float f15 = fH;
                double d = f13 * 2.399963f;
                float f16 = f12;
                float fCos = ((float) Math.cos(d)) * fSqrt;
                float fSin = ((float) Math.sin(d)) * fSqrt;
                float fD4 = ((xw2A.d() * 0.1f) + 0.93f) * ((((float) Math.sin((fCos * 2.1f) + (4.0f * fSin))) * 0.05f) + (((float) Math.sin((fCos * 3.0f) + 1.3f)) * 0.07f * ((float) Math.cos((f14 * 2.0f) - 0.4f))) + 1.0f);
                int i9 = i7 * 3;
                fArr2[i9] = fCos * fD4;
                fArr2[i9 + 1] = f14 * fD4 * 0.97f;
                fArr2[i9 + 2] = fSin * fD4;
                r14[i7] = xw2A.d() * 6.2831855f;
                i7++;
                f12 = f16;
                i5 = i8;
                iArr3 = iArr4;
                paint3 = paint4;
                fH = f15;
                f11 = 1.0f;
            }
            iArr = iArr3;
            paint = paint3;
            f2 = fH;
            int i10 = i5;
            float f17 = f12;
            for (int i11 = i10; i11 < i6; i11++) {
                do {
                    fD = (xw2A.d() * 2.0f) - 1.0f;
                    fD2 = (xw2A.d() * 2.0f) - 1.0f;
                    fD3 = (xw2A.d() * 2.0f) - 1.0f;
                } while ((fD3 * fD3) + (fD2 * fD2) + (fD * fD) > 1.0f);
                float fD5 = (xw2A.d() * 0.45f) + 0.35f;
                int i12 = i11 * 3;
                fArr2[i12] = fD * fD5;
                fArr2[i12 + 1] = fD2 * fD5;
                fArr2[i12 + 2] = fD3 * fD5;
                r14[i11] = xw2A.d() * 6.2831855f;
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                f8 = c3485cu0.c;
                if (i13 >= i6) {
                    break;
                }
                int i15 = i13 + 1;
                for (int i16 = i15; i16 < i6; i16++) {
                    if (Se3.b(i13, i16, fArr2) < f8) {
                        i14++;
                    }
                }
                i13 = i15;
            }
            int[] iArr5 = new int[i14];
            ?? r7 = new int[i14];
            ?? r2 = new float[i14];
            int i17 = 0;
            int i18 = 0;
            while (i17 < i6) {
                int i19 = i17 + 1;
                for (int i20 = i19; i20 < i6; i20++) {
                    if (Se3.b(i17, i20, fArr2) < f8) {
                        iArr5[i18] = i17;
                        r7[i18] = i20;
                        r2[i18] = xw2A.d() * 6.2831855f;
                        i18++;
                    }
                }
                i17 = i19;
            }
            C8890x5 c8890x5 = new C8890x5(fArr2, r14, iArr5, r7, r2, 8);
            c4288fu0.B = c8890x5;
            c4288fu0.C = new float[i6];
            c4288fu0.D = new float[i6];
            c4288fu0.E = new float[i6];
            int i21 = 4;
            float[][] fArr3 = new float[4][];
            int i22 = 0;
            while (true) {
                iArr2 = (int[]) c8890x5.d;
                if (i22 >= i21) {
                    break;
                }
                fArr3[i22] = new float[iArr2.length * i21];
                i22++;
                i21 = 4;
            }
            c4288fu0.F = fArr3;
            float[][] fArr4 = new float[3][];
            int i23 = 0;
            for (int i24 = 3; i23 < i24; i24 = 3) {
                fArr4[i23] = new float[iArr2.length * 2];
                i23++;
            }
            c4288fu0.H = fArr4;
            float[][] fArr5 = new float[5][];
            int i25 = 0;
            for (int i26 = 5; i25 < i26; i26 = 5) {
                fArr5[i25] = new float[((float[]) c8890x5.c).length * 2];
                i25++;
            }
            c4288fu0.J = fArr5;
            XW2 xw2A2 = AbstractC9048xf3.a(45550);
            int i27 = c3485cu0.f;
            float[] fArr6 = new float[i27];
            float[] fArr7 = new float[i27];
            int[] iArr6 = new int[i27];
            int[] iArr7 = new int[8];
            int i28 = 0;
            while (i28 < i27) {
                float fSqrt2 = (float) Math.sqrt((xw2A2.d() * 4.3124995f) + 1.21f);
                double d2 = xw2A2.d() * 6.2831855f;
                float f18 = f17;
                fArr6[i28] = ((float) Math.cos(d2)) * fSqrt2;
                fArr7[i28] = ((float) Math.sin(d2)) * fSqrt2;
                int iD = (int) (xw2A2.d() * 4);
                if (iD > 3) {
                    iD = 3;
                }
                int i29 = (iD * 2) + (xw2A2.d() < 0.5f ? 0 : 1);
                iArr6[i28] = i29;
                iArr7[i29] = iArr7[i29] + 1;
                i28++;
                f17 = f18;
            }
            f = f17;
            c4288fu0.L = h(fArr6, fArr7, iArr6, iArr7);
            int i30 = c3485cu0.e;
            float[] fArr8 = new float[i30];
            float[] fArr9 = new float[i30];
            int[] iArr8 = new int[i30];
            int[] iArr9 = new int[6];
            for (int i31 = 0; i31 < i30; i31++) {
                float f19 = i31;
                float f20 = ((((i31 * 37) % 100) / 100.0f) * 0.1f) + 1.0f;
                double d3 = 2.399f * f19;
                fArr8[i31] = ((float) Math.cos(d3)) * f20;
                fArr9[i31] = ((float) Math.sin(d3)) * f20;
                float f21 = f19 / 6.2831855f;
                float f22 = f21 - ((int) f21);
                if (f22 < 0.0f) {
                    f22 += 1.0f;
                }
                int i32 = (int) (f22 * 6);
                if (i32 > 5) {
                    i32 = 5;
                }
                iArr8[i31] = i32;
                iArr9[i32] = iArr9[i32] + 1;
            }
            c4288fu0.M = h(fArr8, fArr9, iArr8, iArr9);
            XW2 xw2A3 = AbstractC9048xf3.a(45551);
            int i33 = c3485cu0.d;
            float[] fArr10 = new float[i33];
            float[] fArr11 = new float[i33];
            int[] iArr10 = new int[i33];
            int[] iArr11 = new int[24];
            int i34 = 0;
            while (i34 < i33) {
                float fD6 = xw2A3.d() * 6.2831855f;
                float fSqrt3 = (float) Math.sqrt(xw2A3.d());
                float fD7 = (xw2A3.d() * 1.2f) + 0.4f;
                float fD8 = xw2A3.d() * 6.2831855f;
                float fD9 = (xw2A3.d() * 1.0f) + 0.2f;
                double d4 = fD6;
                XW2 xw2 = xw2A3;
                int i35 = i33;
                fArr10[i34] = ((float) Math.cos(d4)) * fSqrt3;
                fArr11[i34] = ((float) Math.sin(d4)) * fSqrt3;
                int i36 = (((AbstractC9316yf3.i((int) ((fD9 - 0.2f) * 3), 0, 2) * 4) + AbstractC9316yf3.i((int) ((fD8 / 6.2831855f) * 4), 0, 3)) * 2) + (fD7 < 1.0f ? 0 : 1);
                iArr10[i34] = i36;
                iArr11[i36] = iArr11[i36] + 1;
                i34++;
                xw2A3 = xw2;
                i33 = i35;
            }
            c4288fu0.N = h(fArr10, fArr11, iArr10, iArr11);
        }
        C3752du0 c3752du0 = c9382yv1.s;
        EnumC1543Ov1 enumC1543Ov1 = c9382yv1.m;
        C4020eu0 c4020eu2 = c4288fu0.p;
        boolean zEquals = c3752du0.equals((C3752du0) c4020eu2.f);
        RadialGradient[] radialGradientArr = c4288fu0.q;
        if (!zEquals || enumC1543Ov1 != ((EnumC1543Ov1) c4020eu2.g)) {
            c4020eu2.f = c3752du0;
            c4020eu2.g = enumC1543Ov1;
            if (enumC1543Ov1.a()) {
                EnumC3218bu0 enumC3218bu0 = c3752du0.a;
                c4020eu2.b = enumC3218bu0.P;
                c4020eu2.c = enumC3218bu0.Q;
                EnumC3218bu0 enumC3218bu1 = c3752du0.b;
                c4020eu2.d = enumC3218bu1.P;
                c4020eu2.e = enumC3218bu1.Q;
            } else {
                int i37 = enumC1543Ov1.P;
                c4020eu2.b = i37;
                c4020eu2.c = O93.c(0.45f, i37, -1);
                c4020eu2.d = enumC1543Ov1.Q;
                c4020eu2.e = enumC1543Ov1.R;
            }
            AbstractC0450Ei.y(radialGradientArr, null);
            c4288fu0.r = null;
            c4288fu0.s = null;
        }
        int iC = AbstractC0094Ax.C(c9382yv1.i);
        if (iC == 0) {
            i = 3;
            i2 = 1;
        } else if (iC == 1 || iC == 2) {
            i = 3;
            i2 = 2;
        } else if (iC == 3) {
            i = 3;
            i2 = 3;
        } else if (iC != 4) {
            if (iC != 5) {
                throw new C6288nN();
            }
            i = 3;
            i2 = 1;
        } else {
            i = 3;
            i2 = 4;
        }
        boolean z2 = i2 == i;
        float f23 = c4288fu0.Q;
        float f24 = c9382yv1.e;
        float f25 = c4288fu0.f(2.2d);
        float fH2 = AbstractC9316yf3.h(f24, 0.0f, 1.0f);
        int iC2 = AbstractC0094Ax.C(i2);
        if (iC2 == 0) {
            fMax = Math.max(fH2, 0.03f);
        } else if (iC2 == 1) {
            fMax = Math.max(fH2, (((float) Math.sin(f25)) * 0.06f) + 0.12f);
        } else if (iC2 == 2) {
            fMax = Math.max(fH2, 0.08f);
        } else {
            if (iC2 != 3) {
                throw new C6288nN();
            }
            fMax = Math.max(fH2, 0.03f);
        }
        float f26 = f;
        float fC = AbstractC6494o8.c(fMax, f23, 1.0f - ((float) Math.pow(1.0f - AbstractC9316yf3.h(fMax > f23 ? 0.35f : 0.08f, 0.0f, 1.0f), AbstractC9316yf3.h(f26, 0.0f, 30.0f))), f23);
        c4288fu0.Q = fC;
        float f27 = c9382yv1.g ? 0.72f : c9382yv1.i == 6 ? 0.6f : 1.0f;
        for (int i38 = 0; i38 < 3; i38++) {
            float[] fArr12 = c4288fu0.R;
            float fFloor2 = ((z2 ? 0.6f : 0.12f) * f2 * X[i38]) + fArr12[i38];
            if (fFloor2 >= 6.2831855f) {
                fFloor2 -= ((float) Math.floor(fFloor2 / 6.2831855f)) * 6.2831855f;
            }
            fArr12[i38] = fFloor2;
        }
        float fFloor3 = ((z2 ? 0.9f : 0.35f) * f2) + c4288fu0.S;
        if (fFloor3 >= 6.2831855f) {
            fFloor3 -= ((float) Math.floor(fFloor3 / 6.2831855f)) * 6.2831855f;
        }
        c4288fu0.S = fFloor3;
        float f28 = c9382yv1.c;
        float f29 = 0.41666666f * f28;
        float f30 = f29 * 0.006849315f;
        float fSin2 = (fC * 0.06f) + (((float) Math.sin(c4288fu0.f(1.3d))) * 0.015f) + 1.0f;
        float f31 = f29 * fSin2;
        float f32 = c9382yv1.a;
        float f33 = c9382yv1.b;
        int iB = c4020eu2.b(0.8f);
        int i39 = i2;
        float f34 = f26;
        float f35 = c4288fu0.f(1.5d);
        canvas.save();
        canvas.translate(f32, f33);
        canvas.scale(f29, f29);
        C3485cu0 c3485cu1 = c3485cu0;
        int i40 = 0;
        while (i40 < 4) {
            float f36 = f32;
            Paint paint5 = paint;
            paint5.setColor(T93.e(iB, e(((((((float) Math.sin(U[i40] + f35)) * 0.5f) + 0.5f) * 0.35f) + 0.25f) * 0.5f * f27)));
            float f37 = f35;
            int i41 = 0;
            while (i41 < 2) {
                int i42 = iB;
                float[] fArr13 = c4288fu0.L[(i40 * 2) + i41];
                if (fArr13.length != 0) {
                    paint5.setStrokeWidth(Math.max((V[i41] * 2.0f) * f30, 0.75f) / f29);
                    canvas.drawPoints(fArr13, paint5);
                }
                i41++;
                iB = i42;
                f30 = f30;
            }
            i40++;
            f35 = f37;
            paint = paint5;
            f32 = f36;
        }
        float f38 = f32;
        float f39 = f30;
        Paint paint6 = paint;
        canvas.restore();
        float f40 = f28 * 0.985f;
        float fMin = Math.min(((fC * 0.8f) + 2.1f) * f31, f40);
        float f41 = 0.9f * f31;
        if (fMin <= f41) {
            paint6 = paint6;
            f3 = f38;
        } else {
            float f42 = 10;
            int i43 = AbstractC9316yf3.i(AbstractC7404rY0.l((((f41 / fMin) - 0.25f) / 0.25f) * f42), 0, 10);
            RadialGradient radialGradient = radialGradientArr[i43];
            if (radialGradient == null) {
                int i44 = c4020eu2.b;
                radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i44, i44, i44 & 16777215}, new float[]{0.0f, ((i43 * 0.25f) / f42) + 0.25f, 1.0f}, Shader.TileMode.CLAMP);
                radialGradientArr[i43] = radialGradient;
            }
            Paint paint7 = c4288fu0.j;
            paint7.setShader(radialGradient);
            paint7.setAlpha(e(((fC * 0.35f) + 0.28f) * f27));
            canvas.save();
            f3 = f38;
            canvas.translate(f3, f33);
            canvas.scale(fMin, fMin);
            canvas.drawCircle(0.0f, 0.0f, 1.0f, paint7);
            canvas.restore();
            paint7.setShader(null);
        }
        float fI = AbstractC9316yf3.i(c9382yv1.s.c, 50, 150) / 100.0f;
        long jFloor = (long) Math.floor(c4288fu0.O * 8.0d);
        float f43 = c4288fu0.f(2.0d);
        float f44 = c4288fu0.f(5.0d);
        float f45 = 1.16f * f31;
        float f46 = f40 - f45;
        C4020eu0 c4020eu3 = c4020eu2;
        int[] iArr12 = iArr;
        AbstractC0450Ei.s(0, iArr12);
        int i45 = 0;
        while (true) {
            f4 = f33;
            fArr = c4288fu0.w;
            if (i45 >= 96) {
                break;
            }
            float f47 = f3;
            i39 = i39;
            if (i39 == 3) {
                fFloor = (Math.max(0.0f, (float) Math.sin((i45 * 0.26f) - f44)) * 0.25f) + 0.1f;
            } else {
                float fSin3 = (((float) Math.sin((i45 * 0.37f) + f43)) * 0.5f) + 0.5f;
                double dSin = Math.sin(((jFloor % 1000000) * 78.233d) + (((double) i45) * 12.9898d)) * 43758.5453d;
                fFloor = (((((float) (dSin - Math.floor(dSin))) * 1.25f * fSin3) + 0.35f) * fC) + 0.06f;
            }
            float[] fArr14 = c4288fu0.v;
            float f48 = fArr14[i45];
            float f49 = f43;
            long j = jFloor;
            float f50 = fC;
            float f51 = f34;
            float fC2 = AbstractC6494o8.c(fFloor, f48, 1.0f - ((float) Math.pow(1.0f - AbstractC9316yf3.h(0.25f, 0.0f, 1.0f), AbstractC9316yf3.h(f51, 0.0f, 30.0f))), f48);
            fArr14[i45] = fC2;
            float fTanh = f29 * fC2 * 2.6f * fI;
            if (f46 <= 0.0f || fTanh <= 0.0f) {
                fTanh = 0.0f;
            } else {
                float f52 = f46 * 0.6f;
                if (fTanh > f52) {
                    float f53 = f46 - f52;
                    fTanh = (f53 * ((float) Math.tanh((fTanh - f52) / f53))) + f52;
                }
            }
            float f54 = fTanh + f45;
            int i46 = AbstractC9316yf3.i((int) ((fC2 / 1.2f) * 8), 0, 7);
            int i47 = iArr12[i46];
            float[] fArr15 = fArr[i46];
            c4288fu0 = this;
            float[] fArr16 = c4288fu0.t;
            fArr15[i47] = fArr16[i45] * f45;
            float[] fArr17 = c4288fu0.u;
            fArr15[i47 + 1] = fArr17[i45] * f45;
            fArr15[i47 + 2] = fArr16[i45] * f54;
            fArr15[i47 + 3] = fArr17[i45] * f54;
            iArr12[i46] = i47 + 4;
            i45++;
            f34 = f51;
            fC = f50;
            f33 = f4;
            f44 = f44;
            f43 = f49;
            f3 = f47;
            fI = fI;
            jFloor = j;
        }
        float f55 = fC;
        canvas.save();
        canvas.translate(f3, f4);
        canvas.rotate(c4288fu0.f(0.05d) * 57.29578f);
        int i48 = 0;
        while (true) {
            paint2 = c4288fu0.h;
            C3485cu0 c3485cu2 = c3485cu1;
            z = c3485cu2.g;
            if (i48 >= 8) {
                break;
            }
            int i49 = iArr12[i48];
            if (i49 != 0) {
                float f56 = ((i48 + 0.5f) / 8) * 1.2f;
                float fMax2 = Math.max(((f56 * 1.1f) + 1.0f) * f39, 0.75f);
                if (z) {
                    float fMin2 = Math.min(1.0f, f56 * 3.0f) * 0.22f * f27;
                    if (fMin2 > 0.01f) {
                        c4020eu1 = c4020eu3;
                        paint2.setColor(T93.e(c4020eu1.b, e(fMin2)));
                        paint2.setStrokeWidth((f39 * 6.0f) + fMax2);
                        canvas.drawLines(fArr[i48], 0, i49, paint2);
                    } else {
                        c4020eu1 = c4020eu3;
                    }
                } else {
                    c4020eu1 = c4020eu3;
                }
                paint2.setColor(T93.e(c4020eu1.b(Math.min(1.0f, f56)), e(((Math.min(1.0f, f56 * 2.0f) * 0.65f) + 0.35f) * f27)));
                paint2.setStrokeWidth(fMax2);
                canvas.drawLines(fArr[i48], 0, i49, paint2);
            } else {
                c4020eu1 = c4020eu3;
            }
            i48++;
            c3485cu1 = c3485cu2;
            c4020eu3 = c4020eu1;
        }
        C4020eu0 c4020eu4 = c4020eu3;
        canvas.restore();
        if (c9382yv1.s.d) {
            canvas.save();
            canvas.translate(f3, f4);
            canvas.rotate(-(c4288fu0.f(0.08d) * 57.29578f));
            canvas.save();
            f5 = f31;
            canvas.scale(f5, f5);
            int iB2 = c4020eu4.b(0.5f);
            Paint paint8 = paint6;
            paint8.setColor(T93.e(iB2, e(f27 * 0.35f)));
            paint8.setStrokeWidth(Math.max(1.8f * f39, 0.75f) / f5);
            canvas.drawPoints(c4288fu0.y, paint8);
            paint8.setColor(T93.e(iB2, e(f27 * 0.75f)));
            paint8.setStrokeWidth(Math.max(3.2f * f39, 0.75f) / f5);
            canvas.drawPoints(c4288fu0.z, paint8);
            paint2.setColor(T93.e(c4020eu4.b, e(0.18f * f27)));
            paint2.setStrokeWidth(Math.max(f39, 0.75f) / f5);
            RectF rectF = c4288fu0.o;
            rectF.set(-1.55f, -1.55f, 1.55f, 1.55f);
            f6 = f39;
            f7 = 0.25f;
            i3 = 0;
            canvas.drawArc(rectF, 11.459156f, 137.50987f, false, paint2);
            canvas.drawArc(rectF, 194.80563f, 143.23944f, false, paint2);
            canvas.restore();
            float f57 = f6 * 9.0f;
            if (f57 >= 5.0f) {
                Paint paint9 = c4288fu0.l;
                paint9.setTextSize(f57);
                paint9.setColor(T93.e(c4020eu4.b(0.8f), e(f27 * 0.55f)));
                float f58 = (10.0f * f6) + (2.05f * f5);
                float f59 = f6 * 3.0f;
                int i50 = 0;
                for (int i51 = 6; i50 < i51; i51 = 6) {
                    canvas.save();
                    canvas.rotate((((i50 * 6.2831855f) / i51) + 0.3f) * 57.29578f);
                    canvas.drawText(T[i50], f58, f59, paint9);
                    canvas.restore();
                    i50++;
                }
            }
            canvas.restore();
        } else {
            i3 = 0;
            f5 = f31;
            f6 = f39;
            f7 = 0.25f;
        }
        RadialGradient radialGradient2 = c4288fu0.r;
        if (radialGradient2 == null) {
            int i52 = c4020eu4.b;
            int i53 = 16777215 & i52;
            radialGradient2 = new RadialGradient(0.0f, 0.0f, 1.15f, new int[]{i53, i52, i53}, new float[]{0.82608694f, 0.91304344f, 1.0f}, Shader.TileMode.CLAMP);
            c4288fu0.r = radialGradient2;
        }
        Paint paint10 = c4288fu0.k;
        paint10.setShader(radialGradient2);
        paint10.setStrokeWidth(0.1f);
        float f60 = f55 * 0.4f;
        paint10.setAlpha(e(Math.min(1.0f, 0.55f + f60) * f27));
        canvas.save();
        canvas.translate(f3, f4);
        canvas.scale(f5, f5);
        canvas.drawCircle(0.0f, 0.0f, 1.05f, paint10);
        paint10.setShader(null);
        canvas.rotate(c4288fu0.f(0.15d) * 57.29578f);
        float f61 = c4288fu0.f(4.0d);
        Paint paint11 = c4288fu0.g;
        paint11.setStrokeWidth(Math.max(f6 * 1.3f, 0.75f) / f5);
        int i54 = i3;
        for (int i55 = 6; i54 < i55; i55 = 6) {
            float[] fArr18 = c4288fu0.M[i54];
            if (fArr18.length == 0) {
                c4020eu0 = c4020eu4;
                i4 = 1;
            } else {
                float fSin4 = (((float) Math.sin(W[i54] + f61)) * 0.5f) + 0.5f;
                c4020eu0 = c4020eu4;
                paint11.setColor(T93.e(c4020eu0.b((0.73f * fSin4) + 1.1f), e(Math.min(1.0f, ((f55 + 0.4f) * fSin4 * 0.5f) + f7) * f27)));
                canvas.drawPoints(fArr18, paint11);
                i4 = 1;
            }
            i54 += i4;
            c4020eu4 = c4020eu0;
        }
        C4020eu0 c4020eu5 = c4020eu4;
        canvas.restore();
        float f62 = f5;
        float f63 = f4;
        Canvas canvas3 = canvas;
        Paint paint12 = paint2;
        float f64 = f3;
        float f65 = f6;
        float f66 = 0.12f;
        float fG = g(canvas, f3, f4, f5, f6, f55, i39, fSin2, z, f27);
        int iC3 = O93.c(0.6f, c4020eu5.d, -1);
        int i56 = i3;
        int i57 = 2;
        while (i56 < i57) {
            float f67 = i56;
            float fR = AbstractC6494o8.r(f67, f66, 1.35f, fG);
            float f68 = ((f67 * 0.1f) + 0.28f) * fG;
            canvas.save();
            canvas3.translate(f64, f63);
            canvas3.rotate(i56 == 1 ? -20.053522f : 12.605072f);
            Paint paint13 = paint12;
            paint13.setColor(T93.e(i56 == 1 ? c4020eu5.b(0.1f) : O93.c(0.8f, c4020eu5.b, c4020eu5.d), e(Math.min(1.0f, f60 + 0.35f) * f27)));
            paint13.setStrokeWidth(Math.max((f55 + 1.2f) * f65, 0.75f));
            RectF rectF2 = this.o;
            rectF2.set(-fR, -f68, fR, f68);
            canvas3.drawOval(rectF2, paint13);
            double dF = i56 == 1 ? -f(1.3d) : f(0.9d);
            float f69 = f63;
            float fCos2 = ((float) Math.cos(dF)) * fR;
            float fSin5 = ((float) Math.sin(dF)) * f68;
            Paint paint14 = this.i;
            if (z) {
                paint14.setColor(T93.e(c4020eu5.b, e(f27 * 0.12f)));
                canvas2 = canvas;
                canvas2.drawCircle(fCos2, fSin5, f65 * 9.6f, paint14);
                paint14.setColor(T93.e(c4020eu5.b, e(f27 * 0.3f)));
                canvas2.drawCircle(fCos2, fSin5, f65 * 5.6f, paint14);
            } else {
                canvas2 = canvas;
            }
            paint14.setColor(T93.e(iC3, e(f27)));
            canvas2.drawCircle(fCos2, fSin5, Math.max(f65 * 2.6f, 1.0f), paint14);
            canvas.restore();
            i56++;
            canvas3 = canvas2;
            paint12 = paint13;
            f63 = f69;
            i57 = 2;
            f66 = 0.12f;
        }
        Canvas canvas4 = canvas3;
        float f70 = f63;
        String str = c9382yv1.g ? c9382yv1.o.g : c9382yv1.i == 6 ? c9382yv1.o.e : null;
        if (str != null) {
            Paint paint15 = this.m;
            paint15.setTextSize(Math.max(0.17f * f62, 9.0f));
            paint15.setColor(-42386);
            canvas4.drawText(str, f64, (paint15.getTextSize() * 0.35f) + (1.36f * f62) + f70, paint15);
        }
    }

    public final float f(double d) {
        return (float) ((this.O * d) % 6.283185307179586d);
    }

    public final float g(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i, float f6, boolean z, float f7) {
        int i2;
        int i3 = 4;
        int i4 = 3;
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        canvas.clipPath(this.n);
        RadialGradient radialGradient = this.s;
        C4020eu0 c4020eu0 = this.p;
        if (radialGradient == null) {
            radialGradient = new RadialGradient(-0.3f, -0.35f, 1.3f, new int[]{O93.c(0.1f, -16777216, c4020eu0.b), O93.c(0.008f, -16777216, c4020eu0.b)}, new float[]{0.077f, 1.0f}, Shader.TileMode.CLAMP);
            this.s = radialGradient;
        }
        Paint paint = this.j;
        paint.setShader(radialGradient);
        paint.setAlpha(255);
        canvas.drawCircle(0.0f, 0.0f, 1.0f, paint);
        paint.setShader(null);
        int i5 = 0;
        while (true) {
            float f8 = 0.35f;
            float f9 = 0.45f;
            if (i5 >= i4) {
                break;
            }
            canvas.save();
            canvas.rotate(this.R[i5] * 57.29578f);
            C4020eu0 c4020eu1 = c4020eu0;
            float f10 = (float) (((this.O * 3.0d) * ((double) X[i5])) % 6.283185307179586d);
            int i6 = 0;
            while (i6 < i3) {
                float fSin = (((float) Math.sin(Y[i6] + f10)) * 0.5f) + 0.5f;
                float fMin = Math.min(1.0f, (((0.9f * f5) + f9) * fSin) + 0.15f);
                Paint paint2 = this.g;
                C4020eu0 c4020eu2 = c4020eu1;
                paint2.setColor(T93.e(c4020eu2.b((fSin * 1.08f) + 0.5f), e(fMin * f8 * f7)));
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    float[] fArr = this.N[(((i5 * 4) + i6) * 2) + i7];
                    if (fArr.length != 0) {
                        paint2.setStrokeWidth(Math.max(Z[i7] * f4, 0.75f) / f3);
                        canvas.drawPoints(fArr, paint2);
                    }
                    i7++;
                }
                i6++;
                c4020eu1 = c4020eu2;
                i3 = 4;
                f8 = 0.35f;
                f9 = 0.45f;
            }
            canvas.restore();
            i5++;
            c4020eu0 = c4020eu1;
            i3 = 4;
            i4 = 3;
        }
        C4020eu0 c4020eu3 = c4020eu0;
        float fR = AbstractC6494o8.r((float) Math.sin(f(2.0d)), 0.02f, 1.0f, (0.28f * f5) + 0.62f);
        float fCos = (float) Math.cos(this.S);
        float fSin2 = (float) Math.sin(this.S);
        float f11 = 0.03f + (f5 * 0.12f);
        float f12 = f(6.0d);
        C8890x5 c8890x5 = this.B;
        float[] fArr2 = (float[]) c8890x5.b;
        float[] fArr3 = (float[]) c8890x5.c;
        int length = fArr3.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = length;
            float f13 = f12;
            float fSin3 = (((float) Math.sin(f12 + fArr3[i9])) * f11) + 1.0f;
            int i11 = i9 * 3;
            fArr3 = fArr3;
            float f14 = f11;
            float f15 = fArr2[i11] * fSin3;
            float f16 = fArr2[i11 + 1] * fSin3;
            float f17 = fArr2[i11 + 2] * fSin3;
            float f18 = (f17 * fSin2) + (f15 * fCos);
            float f19 = (f17 * fCos) + ((-f15) * fSin2);
            float f20 = (f16 * 0.9004471f) - (f19 * 0.43496552f);
            float f21 = (f19 * 0.9004471f) + (f16 * 0.43496552f);
            float f22 = 2.6f / (f21 + 2.6f);
            this.C[i9] = f18 * fR * f22;
            this.D[i9] = f20 * fR * f22;
            this.E[i9] = f21;
            i9++;
            f12 = f13;
            length = i10;
            fCos = fCos;
            f11 = f14;
        }
        int[] iArr = this.G;
        AbstractC0450Ei.s(0, iArr);
        int[] iArr2 = this.I;
        AbstractC0450Ei.s(0, iArr2);
        float f23 = 0.92f - (f5 * 0.5f);
        float f24 = f(1.7d);
        float f25 = (float) ((this.O * 1.5d) % 1.0d);
        int[] iArr3 = (int[]) c8890x5.d;
        int length2 = iArr3.length;
        int i12 = 0;
        while (i12 < length2) {
            int i13 = iArr3[i12];
            int i14 = length2;
            int i15 = ((int[]) c8890x5.e)[i12];
            int[] iArr4 = iArr3;
            float[] fArr4 = this.E;
            float[] fArr5 = fArr3;
            float fH = AbstractC9316yf3.h(0.5f - ((fArr4[i13] + fArr4[i15]) * 0.25f), 0.0f, 1.0f);
            int i16 = (int) (4 * fH);
            if (i16 > 3) {
                i16 = 3;
            }
            int i17 = iArr[i16];
            float[] fArr6 = this.F[i16];
            C4020eu0 c4020eu4 = c4020eu3;
            float[] fArr7 = this.C;
            fArr6[i17] = fArr7[i13];
            float[] fArr8 = this.D;
            fArr6[i17 + 1] = fArr8[i13];
            fArr6[i17 + 2] = fArr7[i15];
            fArr6[i17 + 3] = fArr8[i15];
            iArr[i16] = i17 + 4;
            float f26 = ((float[]) c8890x5.f)[i12];
            C8890x5 c8890x6 = c8890x5;
            float f27 = f24;
            if (((float) Math.sin((3.0f * f26) + f24)) > f23) {
                float f28 = f26 + f25;
                float f29 = f28 - ((int) f28);
                if (f29 < 0.0f) {
                    f29 += 1.0f;
                }
                int i18 = (int) (fH * 3);
                if (i18 > 2) {
                    i18 = 2;
                }
                int i19 = iArr2[i18];
                float[] fArr9 = this.H[i18];
                float[] fArr10 = this.C;
                float f30 = fArr10[i13];
                fArr9[i19] = AbstractC6494o8.c(fArr10[i15], f30, f29, f30);
                float[] fArr11 = this.D;
                float f31 = fArr11[i13];
                fArr9[i19 + 1] = AbstractC6494o8.c(fArr11[i15], f31, f29, f31);
                iArr2[i18] = i19 + 2;
            }
            i12++;
            c8890x5 = c8890x6;
            f24 = f27;
            length2 = i14;
            iArr3 = iArr4;
            fArr3 = fArr5;
            c4020eu3 = c4020eu4;
            f23 = f23;
        }
        float[] fArr12 = fArr3;
        C4020eu0 c4020eu5 = c4020eu3;
        Paint paint3 = this.h;
        paint3.setStrokeWidth(Math.max(0.8f * f4, 0.75f) / f3);
        float f32 = 0.7f * f5;
        int i20 = c4020eu5.d;
        int i21 = c4020eu5.e;
        int iC = f32 <= 1.0f ? O93.c(f32, i20, i21) : O93.c(f32 - 1.0f, i21, -1);
        for (int i22 = 0; i22 < 4; i22++) {
            int i23 = iArr[i22];
            if (i23 != 0) {
                paint3.setColor(T93.e(iC, e(((f5 * 0.6f) + 0.6f) * ((((i22 + 0.5f) / 4) * 0.45f) + 0.12f) * f7)));
                canvas.drawLines(this.F[i22], 0, i23, paint3);
            }
        }
        Paint paint4 = this.f;
        paint4.setStrokeWidth(Math.max(2.8f * f4, 0.75f) / f3);
        int iC2 = O93.c(0.45000005f, c4020eu5.e, -1);
        for (int i24 = 0; i24 < 3; i24++) {
            int i25 = iArr2[i24];
            if (i25 != 0) {
                paint4.setColor(T93.e(iC2, e(((((i24 + 0.5f) / 3) * 0.5f) + 0.5f) * f7)));
                canvas.drawPoints(this.H[i24], 0, i25, paint4);
            }
        }
        int[] iArr5 = this.K;
        AbstractC0450Ei.s(0, iArr5);
        int length3 = fArr12.length;
        int i26 = 0;
        while (true) {
            if (i26 >= length3) {
                break;
            }
            int iH = (int) (AbstractC9316yf3.h(0.5f - (this.E[i26] * 0.5f), 0.0f, 1.0f) * 5);
            if (iH > 4) {
                iH = 4;
            }
            int i27 = iArr5[iH];
            float[] fArr13 = this.J[iH];
            fArr13[i27] = this.C[i26];
            fArr13[i27 + 1] = this.D[i26];
            iArr5[iH] = i27 + 2;
            i26++;
        }
        int i28 = 0;
        for (i2 = 5; i28 < i2; i2 = 5) {
            int i29 = iArr5[i28];
            if (i29 != 0) {
                float f33 = (i28 + 0.5f) / i2;
                float fR2 = AbstractC6494o8.r(f5, 1.4f, (1.6f * f33) + 1.0f, f4);
                if (z) {
                    paint4.setColor(T93.e(c4020eu5.d, e(0.22f * f33 * f7)));
                    paint4.setStrokeWidth(((((5.0f * f4) * f33) + fR2) * 2.0f) / f3);
                    canvas.drawPoints(this.J[i28], 0, i29, paint4);
                }
                int i30 = c4020eu5.d;
                int i31 = c4020eu5.e;
                paint4.setColor(T93.e(f33 <= 1.0f ? O93.c(f33, i30, i31) : O93.c(f33 - 1.0f, i31, -1), e(((f33 * 0.6f) + 0.35f) * f7)));
                paint4.setStrokeWidth(Math.max(fR2 * 2.0f, 0.75f) / f3);
                canvas.drawPoints(this.J[i28], 0, i29, paint4);
            }
            i28++;
        }
        int i32 = 0;
        if (i != 4) {
            Paint paint5 = this.i;
            paint5.setColor(T93.e(c4020eu5.b, e(((i == 1 ? 0.0f : 0.05f) + 0.04f) * f7)));
            float fMax = Math.max(f4 * 2.0f, 0.75f) / f3;
            while (i32 < 6) {
                int i33 = i32 + 1;
                float f34 = ((float) ((((((double) i32) * 97.0d) + ((this.O * 40.0d) * ((double) i33))) / (((double) f6) * 146.0d)) % 2.0d)) - 1.0f;
                canvas.drawRect(-1.0f, f34, 1.0f, f34 + fMax, paint5);
                i32 = i33;
            }
        }
        canvas.restore();
        return fR * f3;
    }
}
