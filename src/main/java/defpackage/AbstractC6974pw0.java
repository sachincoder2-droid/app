package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageReader;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: pw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6974pw0 implements InterfaceC1550Ox0 {
    public InterfaceC5098iw0 O;
    public volatile int P;
    public volatile int Q;
    public volatile boolean S;
    public volatile boolean T;
    public Executor U;
    public C7937tX1 V;
    public ImageWriter W;
    public ByteBuffer b0;
    public ByteBuffer c0;
    public ByteBuffer d0;
    public ByteBuffer e0;
    public volatile int R = 1;
    public Rect X = new Rect();
    public Rect Y = new Rect();
    public Matrix Z = new Matrix();
    public Matrix a0 = new Matrix();
    public final Object f0 = new Object();
    public boolean g0 = true;

    public abstract InterfaceC1446Nx0 a(InterfaceC1654Px0 interfaceC1654Px0);

    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    public final InterfaceFutureC7364rO0 b(final InterfaceC1446Nx0 interfaceC1446Nx0) {
        final Executor executor;
        InterfaceC5098iw0 interfaceC5098iw0;
        boolean z;
        C7937tX1 c7937tX1;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        C8045tw0 c8045tw0H;
        int i = this.S ? this.P : 0;
        synchronized (this.f0) {
            try {
                executor = this.U;
                interfaceC5098iw0 = this.O;
                z = this.S && i != this.Q;
                if (z) {
                    h(interfaceC1446Nx0, i);
                }
                if (this.S) {
                    e(interfaceC1446Nx0);
                }
                c7937tX1 = this.V;
                imageWriter = this.W;
                byteBuffer = this.b0;
                byteBuffer2 = this.c0;
                byteBuffer3 = this.d0;
                byteBuffer4 = this.e0;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC5098iw0 == null || executor == null || !this.g0) {
            return new C0831Hz0(new C6288nN("No analyzer or executor currently set."), 1);
        }
        if (c7937tX1 == null) {
            c8045tw0H = null;
        } else if (this.R == 2) {
            c8045tw0H = ImageProcessingUtil.d(interfaceC1446Nx0, c7937tX1, byteBuffer, i, this.T);
        } else if (this.R != 1) {
            c8045tw0H = null;
        } else {
            if (this.T) {
                ImageProcessingUtil.a(interfaceC1446Nx0);
            }
            if (imageWriter == null || byteBuffer2 == null || byteBuffer3 == null || byteBuffer4 == null) {
                c8045tw0H = null;
            } else {
                c8045tw0H = ImageProcessingUtil.h(interfaceC1446Nx0, c7937tX1, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i);
            }
        }
        boolean z2 = c8045tw0H == null;
        final InterfaceC1446Nx0 interfaceC1446Nx1 = z2 ? interfaceC1446Nx0 : c8045tw0H;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f0) {
            if (z && !z2) {
                try {
                    g(interfaceC1446Nx0.b(), interfaceC1446Nx0.a(), interfaceC1446Nx1.b(), interfaceC1446Nx1.a());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.Q = i;
            rect.set(this.Y);
            matrix.set(this.a0);
        }
        final O2 o2 = (O2) interfaceC5098iw0;
        return Kf3.i(new InterfaceC3496cx() { // from class: nw0
            @Override // defpackage.InterfaceC3496cx
            public final Object s(final C3229bx c3229bx) {
                final AbstractC6974pw0 abstractC6974pw0 = this.O;
                abstractC6974pw0.getClass();
                final Rect rect2 = rect;
                final InterfaceC5098iw0 interfaceC5098iw1 = o2;
                final InterfaceC1446Nx0 interfaceC1446Nx2 = interfaceC1446Nx0;
                final Matrix matrix2 = matrix;
                final InterfaceC1446Nx0 interfaceC1446Nx3 = interfaceC1446Nx1;
                executor.execute(new Runnable() { // from class: ow0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC6974pw0 abstractC6974pw1 = abstractC6974pw0;
                        InterfaceC1446Nx0 interfaceC1446Nx4 = interfaceC1446Nx2;
                        Matrix matrix3 = matrix2;
                        InterfaceC1446Nx0 interfaceC1446Nx5 = interfaceC1446Nx3;
                        Rect rect3 = rect2;
                        InterfaceC5098iw0 interfaceC5098iw2 = interfaceC5098iw1;
                        C3229bx c3229bx2 = c3229bx;
                        if (!abstractC6974pw1.g0) {
                            c3229bx2.c(new C6288nN("ImageAnalysis is detached"));
                            return;
                        }
                        D52 d52 = new D52(interfaceC1446Nx5, null, new C1709Ql(interfaceC1446Nx4.p().c(), interfaceC1446Nx4.p().d(), abstractC6974pw1.S ? 0 : abstractC6974pw1.P, matrix3));
                        if (!rect3.isEmpty()) {
                            d52.d(rect3);
                        }
                        interfaceC5098iw2.c(d52);
                        c3229bx2.b(null);
                    }
                });
                return "analyzeImage";
            }
        });
    }

    public abstract void c();

    @Override // defpackage.InterfaceC1550Ox0
    public final void d(InterfaceC1654Px0 interfaceC1654Px0) {
        try {
            InterfaceC1446Nx0 interfaceC1446Nx0A = a(interfaceC1654Px0);
            if (interfaceC1446Nx0A != null) {
                f(interfaceC1446Nx0A);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void e(InterfaceC1446Nx0 interfaceC1446Nx0) {
        if (this.R != 1) {
            if (this.R == 2 && this.b0 == null) {
                this.b0 = ByteBuffer.allocateDirect(interfaceC1446Nx0.a() * interfaceC1446Nx0.b() * 4);
                return;
            }
            return;
        }
        if (this.c0 == null) {
            this.c0 = ByteBuffer.allocateDirect(interfaceC1446Nx0.a() * interfaceC1446Nx0.b());
        }
        this.c0.position(0);
        if (this.d0 == null) {
            this.d0 = ByteBuffer.allocateDirect((interfaceC1446Nx0.a() * interfaceC1446Nx0.b()) / 4);
        }
        this.d0.position(0);
        if (this.e0 == null) {
            this.e0 = ByteBuffer.allocateDirect((interfaceC1446Nx0.a() * interfaceC1446Nx0.b()) / 4);
        }
        this.e0.position(0);
    }

    public abstract void f(InterfaceC1446Nx0 interfaceC1446Nx0);

    public final void g(int i, int i2, int i3, int i4) {
        int i5 = this.P;
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            RectF rectF2 = CE2.a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i5);
            RectF rectF3 = new RectF(0.0f, 0.0f, i3, i4);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.X);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.Y = rect;
        this.a0.setConcat(this.Z, matrix);
    }

    public final void h(InterfaceC1446Nx0 interfaceC1446Nx0, int i) {
        C7937tX1 c7937tX1 = this.V;
        if (c7937tX1 == null) {
            return;
        }
        c7937tX1.d();
        int iB = interfaceC1446Nx0.b();
        int iA = interfaceC1446Nx0.a();
        int iK = this.V.k();
        int iQ = this.V.q();
        boolean z = i == 90 || i == 270;
        int i2 = z ? iA : iB;
        if (!z) {
            iB = iA;
        }
        this.V = new C7937tX1(new C7416rb(ImageReader.newInstance(i2, iB, iK, iQ)));
        if (this.R == 1) {
            ImageWriter imageWriter = this.W;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.W = ImageWriter.newInstance(this.V.c(), this.V.q());
        }
    }
}
