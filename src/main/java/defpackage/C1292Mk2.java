package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Mk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1292Mk2 {
    public final int A;
    public final int B;
    public final Map a = PU0.g(new C5911ly1(EnumC0773Hk2.P, AbstractC4341g53.d(AbstractC7498rt1.a, AbstractC7498rt1.b, AbstractC7498rt1.c, 0.0f, 0.45f, 0.75f, 0.0f)), new C5911ly1(EnumC0773Hk2.Q, AbstractC4341g53.d(AbstractC7498rt1.d, AbstractC7498rt1.e, AbstractC7498rt1.f, 0.22f, 1.0f, 1.0f, 0.75f)), new C5911ly1(EnumC0773Hk2.R, AbstractC4341g53.d(AbstractC7498rt1.g, AbstractC7498rt1.h, AbstractC7498rt1.i, 0.22f, 1.0f, 1.0f, 0.75f)), new C5911ly1(EnumC0773Hk2.S, AbstractC4341g53.d(AbstractC7498rt1.j, AbstractC7498rt1.k, AbstractC7498rt1.l, 0.22f, 1.0f, 1.0f, 0.75f)), new C5911ly1(EnumC0773Hk2.T, AbstractC4341g53.d(AbstractC7498rt1.m, AbstractC7498rt1.n, AbstractC7498rt1.o, 0.16f, 0.8f, 1.0f, 1.0f)));
    public final HashMap b = new HashMap();
    public final C0734Hb c;
    public final float[] d;
    public float e;
    public float f;
    public C7588sD0 g;
    public float[] h;
    public float[] i;
    public final float[] j;
    public final float[] k;
    public final Matrix l;
    public final RectF m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final LinearGradient s;
    public final RadialGradient t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final int x;
    public final int y;
    public final int z;

    public C1292Mk2(boolean z) {
        int i = 3;
        int[] iArr = z ? D63.b : D63.a;
        C0734Hb c0734Hb = new C0734Hb();
        int iL = AbstractC0450Ei.L(iArr);
        c0734Hb.a = iL;
        c0734Hb.b = new float[iL];
        c0734Hb.c = new float[iL];
        c0734Hb.d = new int[9];
        c0734Hb.e = new int[9];
        XW2 xw2A = AbstractC9048xf3.a(20261207);
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = iArr[i2];
            int i5 = 0;
            while (i5 < i) {
                int i6 = (i4 / 3) + (i5 < i4 % 3 ? 1 : 0);
                int i7 = (i2 * 3) + i5;
                ((int[]) c0734Hb.d)[i7] = i3;
                ((int[]) c0734Hb.e)[i7] = i6;
                for (int i8 = 0; i8 < i6; i8++) {
                    ((float[]) c0734Hb.b)[i3] = xw2A.d();
                    float fD = xw2A.d();
                    ((float[]) c0734Hb.c)[i3] = AbstractC6494o8.r(fD, 0.45f, 0.55f, fD);
                    i3++;
                }
                i5++;
                i = 3;
            }
            i2++;
            i = 3;
        }
        this.c = c0734Hb;
        this.d = new float[c0734Hb.a * 2];
        this.e = -1.0f;
        this.f = -1.0f;
        this.h = new float[0];
        this.i = new float[0];
        this.j = new float[2];
        this.k = new float[5];
        this.l = new Matrix();
        this.m = new RectF();
        Paint paint = new Paint(4);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.n = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.o = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style2);
        this.p = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style2);
        this.q = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style2);
        paint5.setStrokeCap(cap);
        this.r = paint5;
        long j = AbstractC7498rt1.t;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.s = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{Qh3.n(j) & 16777215, Qh3.n(j)}, new float[]{0.0f, 1.0f}, tileMode);
        long j2 = AbstractC7498rt1.u;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{D63.h(0.55f, Qh3.n(j2)), D63.h(0.2f, Qh3.n(j2)), D63.h(0.05f, Qh3.n(j2)), Qh3.n(AbstractC7766st1.b) & 16777215}, new float[]{0.0f, 0.3f, 0.65f, 1.0f}, tileMode);
        this.t = radialGradient;
        Paint paint6 = new Paint();
        paint6.setStyle(style);
        paint6.setShader(radialGradient);
        this.u = paint6;
        Paint paint7 = new Paint(1);
        paint7.setStyle(style);
        paint7.setColor(Qh3.n(AbstractC7498rt1.v));
        this.v = paint7;
        Paint paint8 = new Paint();
        XW2 xw2A2 = AbstractC9048xf3.a(20261208);
        int[] iArr2 = new int[9216];
        for (int i9 = 0; i9 < 9216; i9++) {
            int i10 = AbstractC9316yf3.i(xw2A2.g(0, 65) + xw2A2.g(0, 65) + 64, 0, 255);
            iArr2[i9] = i10 | (i10 << 16) | (-16777216) | (i10 << 8);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, 96, 96, Bitmap.Config.ARGB_8888);
        Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
        paint8.setShader(new BitmapShader(bitmapCreateBitmap, tileMode2, tileMode2));
        paint8.setAlpha(11);
        this.w = paint8;
        this.x = Qh3.n(AbstractC7498rt1.p);
        this.y = Qh3.n(AbstractC7498rt1.q);
        this.z = Qh3.n(AbstractC7498rt1.r);
        this.A = Qh3.n(AbstractC7498rt1.s);
        this.B = Qh3.n(AbstractC7766st1.b);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0015 A[PHI: r4
  0x0015: PHI (r4v6 float) = (r4v1 float), (r4v2 float) binds: [B:3:0x0013, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(Canvas canvas, RadialGradient radialGradient, float f, float f2, float f3, float f4, float f5) {
        Matrix matrix = this.l;
        matrix.setScale(f3, f4);
        matrix.postTranslate(f, f2);
        radialGradient.setLocalMatrix(matrix);
        Paint paint = this.n;
        paint.setShader(radialGradient);
        float f6 = 0.0f;
        if (f5 < 0.0f) {
            f5 = f6;
        } else {
            f6 = 1.0f;
            if (f5 > 1.0f) {
                f5 = f6;
            }
        }
        paint.setAlpha((int) (f5 * 255.0f));
        RectF rectF = this.m;
        rectF.set(f - f3, f2 - f4, f + f3, f2 + f4);
        canvas.drawOval(rectF, paint);
    }
}
