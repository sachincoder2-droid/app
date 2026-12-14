package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: renamed from: pJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6809pJ0 {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public long a(int i, int i2) {
        int i3;
        C8416vJ0 c8416vJ0 = (C8416vJ0) this.e;
        if (i2 == 1) {
            i3 = c8416vJ0.a[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr = c8416vJ0.b;
            i3 = (iArr[i4] + c8416vJ0.a[i4]) - iArr[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (this.c) {
            if (i3 >= 0) {
                return AbstractC5848li3.i(i3, i3, 0, Reader.READ_DONE);
            }
            Bf3.r("width(" + i3 + ") must be >= 0");
            throw null;
        }
        if (i3 >= 0) {
            return AbstractC5848li3.i(0, Reader.READ_DONE, i3, i3);
        }
        Bf3.r("height(" + i3 + ") must be >= 0");
        throw null;
    }

    public C7880tJ0 b(int i) {
        C9220yJ0 c9220yJ0C = ((C9488zJ0) this.h).c(i);
        List list = c9220yJ0C.a;
        int size = list.size();
        int i2 = c9220yJ0C.b;
        int i3 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        C7612sJ0[] c7612sJ0Arr = new C7612sJ0[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = (int) ((C2338Wm0) list.get(i5)).a;
            C7612sJ0 c7612sJ0A = ((C6541oJ0) this.g).a(i2 + i5, i4, i6, i3, a(i4, i6));
            i4 += i6;
            c7612sJ0Arr[i5] = c7612sJ0A;
        }
        return new C7880tJ0(i, c7612sJ0Arr, (C8416vJ0) this.f, c9220yJ0C.a, this.d, i3);
    }

    public void c(Size size, int i) {
        if (h()) {
            Matrix matrix = new Matrix();
            e(size, i).invert(matrix);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
            matrix.postConcat(matrix2);
        }
    }

    public Size d() {
        return CE2.c(this.a) ? new Size(((Rect) this.f).height(), ((Rect) this.f).width()) : new Size(((Rect) this.f).width(), ((Rect) this.f).height());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    public Matrix e(Size size, int i) {
        Matrix.ScaleToFit scaleToFit;
        RectF rectF;
        Re3.f(null, h());
        if (CE2.d(size, true, d())) {
            rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        } else {
            RectF rectF2 = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
            Size sizeD = d();
            RectF rectF3 = new RectF(0.0f, 0.0f, sizeD.getWidth(), sizeD.getHeight());
            Matrix matrix = new Matrix();
            UK1 uk1 = (UK1) this.h;
            int iOrdinal = uk1.ordinal();
            if (iOrdinal == 0) {
                scaleToFit = Matrix.ScaleToFit.START;
            } else if (iOrdinal == 1) {
                scaleToFit = Matrix.ScaleToFit.CENTER;
            } else if (iOrdinal == 2) {
                scaleToFit = Matrix.ScaleToFit.END;
            } else if (iOrdinal == 3) {
                scaleToFit = Matrix.ScaleToFit.START;
            } else if (iOrdinal == 4) {
                scaleToFit = Matrix.ScaleToFit.CENTER;
            } else if (iOrdinal != 5) {
                uk1.toString();
                scaleToFit = Matrix.ScaleToFit.FILL;
            } else {
                scaleToFit = Matrix.ScaleToFit.END;
            }
            if (uk1 == UK1.FIT_CENTER || uk1 == UK1.FIT_START || uk1 == UK1.FIT_END) {
                matrix.setRectToRect(rectF3, rectF2, scaleToFit);
            } else {
                matrix.setRectToRect(rectF2, rectF3, scaleToFit);
                matrix.invert(matrix);
            }
            matrix.mapRect(rectF3);
            if (i == 1) {
                float width = size.getWidth() / 2.0f;
                float f = width + width;
                rectF = new RectF(f - rectF3.right, rectF3.top, f - rectF3.left, rectF3.bottom);
            } else {
                rectF = rectF3;
            }
        }
        Matrix matrixA = CE2.a(new RectF((Rect) this.f), rectF, this.a, false);
        if (this.c && this.d) {
            if (CE2.c(this.a)) {
                matrixA.preScale(1.0f, -1.0f, ((Rect) this.f).centerX(), ((Rect) this.f).centerY());
            } else {
                matrixA.preScale(-1.0f, 1.0f, ((Rect) this.f).centerX(), ((Rect) this.f).centerY());
            }
        }
        return matrixA;
    }

    public Matrix f() {
        Re3.f(null, h());
        RectF rectF = new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight());
        return CE2.a(rectF, rectF, !this.d ? this.a : -Xf3.d(this.b), false);
    }

    public RectF g(Size size, int i) {
        Re3.f(null, h());
        Matrix matrixE = e(size, i);
        RectF rectF = new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight());
        matrixE.mapRect(rectF);
        return rectF;
    }

    public boolean h() {
        return (((Rect) this.f) == null || ((Size) this.e) == null || !(!this.d || this.b != -1)) ? false : true;
    }
}
