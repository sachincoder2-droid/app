package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: Ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1461Ob implements InterfaceC0620Fy1 {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public C1461Ob(Path path) {
        this.a = path;
    }

    public final void e() {
        this.a.close();
    }

    public final void f(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final C6298nP1 g() {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        this.a.computeBounds(rectF, true);
        return new C6298nP1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void h(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void i(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean j(InterfaceC0620Fy1 interfaceC0620Fy1, InterfaceC0620Fy1 interfaceC0620Fy2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C1461Ob) interfaceC0620Fy1).a;
        if (interfaceC0620Fy2 instanceof C1461Ob) {
            return this.a.op(path, ((C1461Ob) interfaceC0620Fy2).a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void k() {
        this.a.reset();
    }

    public final void l(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void m(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        this.d.setTranslate(C1935Sp1.e(j), C1935Sp1.f(j));
        this.a.transform(this.d);
    }
}
