package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class Q9 implements InterfaceC3024bA {
    public Canvas a = R9.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.InterfaceC3024bA
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void b(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void c(float f, long j, C0734Hb c0734Hb) {
        this.a.drawCircle(C1935Sp1.e(j), C1935Sp1.f(j), f, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void d(InterfaceC0620Fy1 interfaceC0620Fy1, int i) {
        Canvas canvas = this.a;
        if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C1461Ob) interfaceC0620Fy1).a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void e(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void f(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void g(C6613ob c6613ob, long j, C0734Hb c0734Hb) {
        this.a.drawBitmap(AbstractC3934ea3.a(c6613ob), C1935Sp1.e(j), C1935Sp1.f(j), (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void h(C6613ob c6613ob, long j, long j2, long j3, long j4, C0734Hb c0734Hb) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapA = AbstractC3934ea3.a(c6613ob);
        Rect rect = this.b;
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapA, rect, rect2, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void i(InterfaceC0620Fy1 interfaceC0620Fy1, C0734Hb c0734Hb) {
        Canvas canvas = this.a;
        if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C1461Ob) interfaceC0620Fy1).a, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void j(float f, float f2, float f3, float f4, C0734Hb c0734Hb) {
        this.a.drawOval(f, f2, f3, f4, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void k() {
        this.a.restore();
    }

    @Override // defpackage.InterfaceC3024bA
    public final void l(float f, float f2, float f3, float f4, float f5, float f6, C0734Hb c0734Hb) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void o() {
        this.a.save();
    }

    @Override // defpackage.InterfaceC3024bA
    public final void p(long j, long j2, C0734Hb c0734Hb) {
        this.a.drawLine(C1935Sp1.e(j), C1935Sp1.f(j), C1935Sp1.e(j2), C1935Sp1.f(j2), (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void q() {
        AbstractC6374ng3.a(this.a, false);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void r(C6298nP1 c6298nP1, C0734Hb c0734Hb) {
        Canvas canvas = this.a;
        Paint paint = (Paint) c0734Hb.b;
        canvas.saveLayer(c6298nP1.a, c6298nP1.b, c6298nP1.c, c6298nP1.d, paint, 31);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void s(float f, float f2, float f3, float f4, C0734Hb c0734Hb) {
        this.a.drawRect(f, f2, f3, f4, (Paint) c0734Hb.b);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void t(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                if (fArr[(i * 4) + i2] != (i == i2 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    AbstractC4738ha3.f(matrix, fArr);
                    this.a.concat(matrix);
                    return;
                }
                i2++;
            }
            i++;
        }
    }

    @Override // defpackage.InterfaceC3024bA
    public final void u() {
        AbstractC6374ng3.a(this.a, true);
    }

    @Override // defpackage.InterfaceC3024bA
    public final void v(float f, float f2, float f3, float f4, float f5, float f6, C0734Hb c0734Hb) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) c0734Hb.b);
    }

    public final Canvas w() {
        return this.a;
    }

    public final void x(Canvas canvas) {
        this.a = canvas;
    }
}
