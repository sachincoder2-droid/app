package defpackage;

import android.graphics.Matrix;

/* JADX INFO: renamed from: pI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6805pI0 {
    public final InterfaceC0555Fi0 a;
    public Matrix b;
    public Matrix c;
    public float[] d;
    public float[] e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public C6805pI0(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.a = interfaceC0555Fi0;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.e;
        if (fArrA == null) {
            fArrA = C7672sY0.a();
            this.e = fArrA;
        }
        if (this.g) {
            this.h = AbstractC6374ng3.c(b(obj), fArrA);
            this.g = false;
        }
        if (this.h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.d;
        if (fArrA == null) {
            fArrA = C7672sY0.a();
            this.d = fArrA;
        }
        if (!this.f) {
            return fArrA;
        }
        Matrix matrix = this.b;
        if (matrix == null) {
            matrix = new Matrix();
            this.b = matrix;
        }
        this.a.j(obj, matrix);
        Matrix matrix2 = this.c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC4738ha3.g(matrix, fArrA);
            this.b = matrix2;
            this.c = matrix;
        }
        this.f = false;
        return fArrA;
    }

    public final void c() {
        this.f = true;
        this.g = true;
    }
}
