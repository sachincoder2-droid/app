package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Dp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0377Dp2 implements Closeable {
    public final Surface P;
    public final int Q;
    public final Size R;
    public final float[] S;
    public InterfaceC7379rS T;
    public Executor U;
    public final C4031ex X;
    public C3229bx Y;
    public final Object O = new Object();
    public boolean V = false;
    public boolean W = false;

    public C0377Dp2(Surface surface, int i, Size size, Size size2, Rect rect, int i2, boolean z, InterfaceC1657Py interfaceC1657Py) {
        float[] fArr = new float[16];
        this.S = fArr;
        float[] fArr2 = new float[16];
        this.P = surface;
        this.Q = i;
        this.R = size;
        Rect rect2 = new Rect(rect);
        Matrix.setIdentityM(fArr, 0);
        AbstractC5255jW2.j(fArr);
        AbstractC5255jW2.i(fArr, i2);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeF = CE2.f(size2, i2);
        float f = 0;
        android.graphics.Matrix matrixA = CE2.a(new RectF(f, f, size2.getWidth(), size2.getHeight()), new RectF(f, f, sizeF.getWidth(), sizeF.getHeight()), i2, z);
        RectF rectF = new RectF(rect2);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeF.getWidth();
        float height = ((sizeF.getHeight() - rectF.height()) - rectF.top) / sizeF.getHeight();
        float fWidth = rectF.width() / sizeF.getWidth();
        float fHeight = rectF.height() / sizeF.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
        AbstractC5255jW2.j(fArr2);
        if (interfaceC1657Py != null) {
            Re3.f("Camera has no transform.", interfaceC1657Py.g());
            AbstractC5255jW2.i(fArr2, interfaceC1657Py.h().b());
            if (interfaceC1657Py.h().c() == 0) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
        this.X = Kf3.i(new C8019tp2(this, 1));
    }

    public final void c() {
        Executor executor;
        InterfaceC7379rS interfaceC7379rS;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.O) {
            try {
                if (this.U == null || (interfaceC7379rS = this.T) == null) {
                    this.V = true;
                } else if (!this.W) {
                    atomicReference.set(interfaceC7379rS);
                    executor = this.U;
                    this.V = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new PO1(2, this, atomicReference));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.O) {
            try {
                if (!this.W) {
                    this.W = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Y.b(null);
    }
}
