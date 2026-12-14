package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;

/* JADX INFO: renamed from: uv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8310uv1 extends AbstractC0296Cv1 {
    public final RuntimeShader e;
    public final Paint f;
    public final float[] g;
    public final float[] h;
    public float i;
    public float j;
    public C0192Bv1 k;
    public RenderNode l;
    public int m;
    public boolean n;
    public final int o;
    public AbstractC0296Cv1 p;

    public C8310uv1(EnumC0400Dv1 enumC0400Dv1) {
        super(enumC0400Dv1);
        AbstractC8861wz0.l();
        RuntimeShader runtimeShaderC = AbstractC8861wz0.c(AbstractC8578vv1.b);
        this.e = runtimeShaderC;
        Paint paint = new Paint();
        paint.setShader(runtimeShaderC);
        this.f = paint;
        this.g = new float[15];
        float[] fArr = new float[15];
        for (int i = 0; i < 15; i++) {
            fArr[i] = Float.NaN;
        }
        this.h = fArr;
        int i2 = enumC0400Dv1.S;
        int i3 = i2 >= 0 ? i2 : 0;
        this.o = i3;
        this.e.setIntUniform("uLook", i3);
        this.e.setFloatUniform("uTilt", 0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0205  */
    /* JADX WARN: Code duplicated, block: B:104:0x0207  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0147  */
    /* JADX WARN: Code duplicated, block: B:63:0x014a  */
    /* JADX WARN: Code duplicated, block: B:65:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x0196  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ee  */
    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        int iG;
        int iF;
        int iF2;
        float f;
        float f2;
        int iC;
        int i;
        float f3;
        float[] fArr;
        float f4;
        float f5;
        float f6;
        boolean zIsHardwareAccelerated;
        float f7;
        char c;
        Object nu1;
        boolean zIsHardwareAccelerated2 = canvas.isHardwareAccelerated();
        EnumC0400Dv1 enumC0400Dv1 = this.a;
        if (!zIsHardwareAccelerated2) {
            AbstractC0296Cv1 abstractC0296Cv1K = this.p;
            if (abstractC0296Cv1K == null) {
                abstractC0296Cv1K = V93.k(enumC0400Dv1.a(), false);
                this.p = abstractC0296Cv1K;
            }
            abstractC0296Cv1K.b(canvas, c9382yv1, c9650zv1);
            return;
        }
        float f8 = c9382yv1.d;
        float f9 = f8 - this.j;
        if (f9 < 0.0f) {
            f9 += 1.0f;
        }
        this.j = f8;
        float f10 = ((f9 * enumC0400Dv1.P) / 1000.0f) + this.i;
        this.i = f10;
        if (f10 > 1800.0f) {
            this.i = f10 - 1800.0f;
        }
        this.e.setFloatUniform("uTime", this.i);
        C0192Bv1 c0192Bv1 = c9382yv1.p ? C0192Bv1.d : C0192Bv1.e;
        char c2 = 2;
        if (!c0192Bv1.equals(this.k)) {
            this.k = c0192Bv1;
            this.e.setIntUniform("uSteps", AbstractC9316yf3.i(c0192Bv1.a, 1, 64));
            this.e.setIntUniform("uInner", AbstractC9316yf3.i(c0192Bv1.b, 1, 26));
            this.e.setIntUniform("uOct", AbstractC9316yf3.i(2, 1, 4));
            this.e.setIntUniform("uChroma", 0);
        }
        int i2 = c9382yv1.i;
        boolean z = i2 == 1;
        float f11 = c9382yv1.f;
        int[][] iArr = K53.a;
        int i3 = this.o;
        if (z) {
            iG = iArr[AbstractC9316yf3.i(i3, 0, 2)][0];
            if (!c9382yv1.m.a()) {
                iG = c9382yv1.m.P;
            }
        } else {
            iG = c9382yv1.g(iArr[AbstractC9316yf3.i(i3, 0, 2)][0]);
        }
        int i4 = iG;
        if (z) {
            iF = iArr[AbstractC9316yf3.i(i3, 0, 2)][1];
            if (!c9382yv1.m.a()) {
                iF = c9382yv1.m.Q;
            }
        } else {
            iF = c9382yv1.f(iArr[AbstractC9316yf3.i(i3, 0, 2)][1]);
        }
        int i5 = iF;
        int iA = c9382yv1.a(iArr[AbstractC9316yf3.i(i3, 0, 2)][2]);
        if (z) {
            iF2 = iArr[AbstractC9316yf3.i(i3, 0, 2)][3];
            if (!c9382yv1.m.a()) {
                iF2 = c9382yv1.m.Q;
            }
        } else {
            iF2 = c9382yv1.f(iArr[AbstractC9316yf3.i(i3, 0, 2)][3]);
        }
        if (!c9382yv1.g) {
            if (z) {
                f2 = 0.85f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float fH = AbstractC9316yf3.h(f11, 0.0f, f);
            float[] fArr2 = this.g;
            fArr2[0] = fH;
            iC = AbstractC0094Ax.C(i2);
            if (iC == 0) {
                i = 0;
            } else if (iC == 1) {
                i = 2;
            } else if (iC != 2) {
                i = 1;
            } else if (iC != 3) {
                i = 2;
            } else if (iC != 4) {
                if (iC != 5) {
                    throw new C6288nN();
                }
                i = 0;
            } else {
                i = 3;
            }
            fArr2[1] = i;
            K53.d(i4, 2, fArr2);
            K53.d(i5, 5, fArr2);
            K53.d(iA, 8, fArr2);
            K53.d(iF2, 11, fArr2);
            fArr2[14] = AbstractC9316yf3.h(f2, 0.0f, 1.0f);
            f3 = fArr2[0];
            fArr = this.h;
            if (f3 != fArr[0]) {
                this.e.setFloatUniform("uLevel", f3);
            }
            f4 = fArr2[1];
            if (f4 != fArr[1]) {
                this.e.setIntUniform("uPhase", (int) f4);
            }
            f(2, "uColA");
            f(5, "uColB");
            f(8, "uColC");
            f(11, "uRim");
            f5 = fArr2[14];
            if (f5 != fArr[14]) {
                this.e.setFloatUniform("uGlow", f5);
            }
            System.arraycopy(fArr2, 0, fArr, 0, 15);
            this.e.setFloatUniform("uTilt", c9382yv1.q, c9382yv1.r);
            f6 = c9382yv1.c;
            zIsHardwareAccelerated = canvas.isHardwareAccelerated();
            boolean z2 = this.n;
            f7 = c0192Bv1.c;
            if (!zIsHardwareAccelerated) {
                c = 3;
                c2 = 3;
            } else if (f7 < 1.0f || z2) {
                c = 3;
            } else {
                c = 3;
                c2 = 1;
            }
            if (c2 != c) {
                if (c2 == 1) {
                    try {
                        e(canvas, c9382yv1, f7);
                        nu1 = UG2.a;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (!(!(nu1 instanceof NU1))) {
                        this.n = true;
                        this.e.setFloatUniform("uCenter", c9382yv1.a, c9382yv1.b);
                        this.e.setFloatUniform("uRadius", f6);
                        float f12 = c9382yv1.a;
                        float f13 = c9382yv1.b;
                        canvas.drawRect(f12 - f6, f13 - f6, f12 + f6, f13 + f6, this.f);
                    }
                } else {
                    this.e.setFloatUniform("uCenter", c9382yv1.a, c9382yv1.b);
                    this.e.setFloatUniform("uRadius", f6);
                    float f14 = c9382yv1.a;
                    float f15 = c9382yv1.b;
                    canvas.drawRect(f14 - f6, f15 - f6, f14 + f6, f15 + f6, this.f);
                }
            }
            L93.b(canvas, c9382yv1, c9650zv1, c9382yv1.c * 0.84f);
        }
        f2 = 0.72f;
        f = 1.0f;
        float fH2 = AbstractC9316yf3.h(f11, 0.0f, f);
        float[] fArr3 = this.g;
        fArr3[0] = fH2;
        iC = AbstractC0094Ax.C(i2);
        if (iC == 0) {
            i = 0;
        } else if (iC == 1) {
            i = 2;
        } else if (iC != 2) {
            i = 1;
        } else if (iC != 3) {
            i = 2;
        } else if (iC != 4) {
            if (iC != 5) {
                throw new C6288nN();
            }
            i = 0;
        } else {
            i = 3;
        }
        fArr3[1] = i;
        K53.d(i4, 2, fArr3);
        K53.d(i5, 5, fArr3);
        K53.d(iA, 8, fArr3);
        K53.d(iF2, 11, fArr3);
        fArr3[14] = AbstractC9316yf3.h(f2, 0.0f, 1.0f);
        f3 = fArr3[0];
        fArr = this.h;
        if (f3 != fArr[0]) {
            this.e.setFloatUniform("uLevel", f3);
        }
        f4 = fArr3[1];
        if (f4 != fArr[1]) {
            this.e.setIntUniform("uPhase", (int) f4);
        }
        f(2, "uColA");
        f(5, "uColB");
        f(8, "uColC");
        f(11, "uRim");
        f5 = fArr3[14];
        if (f5 != fArr[14]) {
            this.e.setFloatUniform("uGlow", f5);
        }
        System.arraycopy(fArr3, 0, fArr, 0, 15);
        this.e.setFloatUniform("uTilt", c9382yv1.q, c9382yv1.r);
        f6 = c9382yv1.c;
        zIsHardwareAccelerated = canvas.isHardwareAccelerated();
        boolean z3 = this.n;
        f7 = c0192Bv1.c;
        if (!zIsHardwareAccelerated) {
            c = 3;
            c2 = 3;
        } else if (f7 < 1.0f) {
            c = 3;
        } else {
            c = 3;
        }
        if (c2 != c) {
            if (c2 == 1) {
                e(canvas, c9382yv1, f7);
                nu1 = UG2.a;
                if (!(!(nu1 instanceof NU1))) {
                    this.n = true;
                    this.e.setFloatUniform("uCenter", c9382yv1.a, c9382yv1.b);
                    this.e.setFloatUniform("uRadius", f6);
                    float f16 = c9382yv1.a;
                    float f17 = c9382yv1.b;
                    canvas.drawRect(f16 - f6, f17 - f6, f16 + f6, f17 + f6, this.f);
                }
            } else {
                this.e.setFloatUniform("uCenter", c9382yv1.a, c9382yv1.b);
                this.e.setFloatUniform("uRadius", f6);
                float f18 = c9382yv1.a;
                float f19 = c9382yv1.b;
                canvas.drawRect(f18 - f6, f19 - f6, f18 + f6, f19 + f6, this.f);
            }
        }
        L93.b(canvas, c9382yv1, c9650zv1, c9382yv1.c * 0.84f);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void d(float f) {
        this.m = 0;
    }

    public final void e(Canvas canvas, C9382yv1 c9382yv1, float f) {
        float f2 = c9382yv1.c;
        float f3 = 2.0f * f2;
        int iCeil = (int) Math.ceil(f3 * f);
        if (iCeil < 1) {
            iCeil = 1;
        }
        RenderNode renderNodeF = this.l;
        if (renderNodeF == null) {
            renderNodeF = AbstractC1610Pm0.f();
            renderNodeF.setUseCompositingLayer(true, null);
            this.l = renderNodeF;
        }
        if (iCeil != this.m) {
            renderNodeF.setPosition(0, 0, iCeil, iCeil);
            this.m = iCeil;
        }
        RecordingCanvas recordingCanvasBeginRecording = renderNodeF.beginRecording(iCeil, iCeil);
        try {
            recordingCanvasBeginRecording.scale(f, f);
            this.e.setFloatUniform("uCenter", f2, f2);
            this.e.setFloatUniform("uRadius", f2);
            recordingCanvasBeginRecording.drawRect(0.0f, 0.0f, f3, f3, this.f);
            renderNodeF.endRecording();
            canvas.save();
            canvas.translate(c9382yv1.a - f2, c9382yv1.b - f2);
            float f4 = 1.0f / f;
            canvas.scale(f4, f4);
            canvas.drawRenderNode(renderNodeF);
            canvas.restore();
        } catch (Throwable th) {
            renderNodeF.endRecording();
            throw th;
        }
    }

    public final void f(int i, String str) {
        float[] fArr = this.g;
        float f = fArr[i];
        float[] fArr2 = this.h;
        if (f == fArr2[i]) {
            int i2 = i + 1;
            if (fArr[i2] == fArr2[i2]) {
                int i3 = i + 2;
                if (fArr[i3] == fArr2[i3]) {
                    return;
                }
            }
        }
        this.e.setFloatUniform(str, f, fArr[i + 1], fArr[i + 2]);
    }
}
