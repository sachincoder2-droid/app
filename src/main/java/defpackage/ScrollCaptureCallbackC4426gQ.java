package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: renamed from: gQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollCaptureCallbackC4426gQ implements ScrollCaptureCallback {
    public final C6477o42 a;
    public final C2765aC0 b;
    public final M02 c;
    public final C3639dU d;
    public final C4280fs0 e;

    public ScrollCaptureCallbackC4426gQ(C6477o42 c6477o42, C2765aC0 c2765aC0, C3639dU c3639dU, M02 m02) {
        this.a = c6477o42;
        this.b = c2765aC0;
        this.c = m02;
        this.d = new C3639dU(c3639dU.O.H(C3777e00.P));
        this.e = new C4280fs0(c2765aC0.b(), new C4158fQ(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ, ScrollCaptureSession scrollCaptureSession, C2765aC0 c2765aC0, InterfaceC4174fU interfaceC4174fU) {
        C3890eQ c3890eQ;
        int i;
        int i2;
        ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ2;
        ScrollCaptureSession scrollCaptureSessionF;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        AbstractC0472En1 abstractC0472En1C;
        Canvas canvasLockHardwareCanvas;
        scrollCaptureCallbackC4426gQ.getClass();
        if (interfaceC4174fU instanceof C3890eQ) {
            c3890eQ = (C3890eQ) interfaceC4174fU;
            int i8 = c3890eQ.Y;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c3890eQ.Y = i8 - Integer.MIN_VALUE;
            } else {
                c3890eQ = new C3890eQ(scrollCaptureCallbackC4426gQ, interfaceC4174fU);
            }
        } else {
            c3890eQ = new C3890eQ(scrollCaptureCallbackC4426gQ, interfaceC4174fU);
        }
        Object obj = c3890eQ.W;
        XU xu = XU.O;
        int i9 = c3890eQ.Y;
        if (i9 != 0) {
            if (i9 == 1) {
                int i10 = c3890eQ.V;
                int i11 = c3890eQ.U;
                c2765aC0 = c3890eQ.T;
                ScrollCaptureSession scrollCaptureSessionF2 = V9.f(c3890eQ.S);
                ScrollCaptureCallbackC4426gQ scrollCaptureCallbackC4426gQ3 = c3890eQ.R;
                Gg3.i(obj);
                i2 = i10;
                i = i11;
                scrollCaptureSession = scrollCaptureSessionF2;
                scrollCaptureCallbackC4426gQ = scrollCaptureCallbackC4426gQ3;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c3890eQ.V;
                i3 = c3890eQ.U;
                c2765aC0 = c3890eQ.T;
                scrollCaptureSessionF = V9.f(c3890eQ.S);
                scrollCaptureCallbackC4426gQ2 = c3890eQ.R;
                Gg3.i(obj);
            }
            C4280fs0 c4280fs0 = scrollCaptureCallbackC4426gQ2.e;
            i5 = AbstractC9316yf3.i(i3 - AbstractC7404rY0.l(c4280fs0.b), 0, c4280fs0.a);
            C4280fs0 c4280fs1 = scrollCaptureCallbackC4426gQ2.e;
            i6 = AbstractC9316yf3.i(i4 - AbstractC7404rY0.l(c4280fs1.b), 0, c4280fs1.a);
            i7 = c2765aC0.a;
            if (i5 == i6) {
                return C2765aC0.e;
            }
            abstractC0472En1C = scrollCaptureCallbackC4426gQ2.a.c();
            if (abstractC0472En1C != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
            }
            canvasLockHardwareCanvas = scrollCaptureSessionF.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = R9.a;
                Q9 q9 = new Q9();
                q9.a = canvasLockHardwareCanvas;
                q9.f(-i7, -i5);
                abstractC0472En1C.R0(q9, null);
                int iL = AbstractC7404rY0.l(scrollCaptureCallbackC4426gQ2.e.b);
                return new C2765aC0(i7, i5 + iL, c2765aC0.c, i6 + iL);
            } finally {
                scrollCaptureSessionF.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        Gg3.i(obj);
        i = c2765aC0.b;
        C4280fs0 c4280fs2 = scrollCaptureCallbackC4426gQ.e;
        c3890eQ.R = scrollCaptureCallbackC4426gQ;
        c3890eQ.S = scrollCaptureSession;
        c3890eQ.T = c2765aC0;
        c3890eQ.U = i;
        i2 = c2765aC0.d;
        c3890eQ.V = i2;
        c3890eQ.Y = 1;
        if (i > i2) {
            c4280fs2.getClass();
            throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
        }
        int i12 = i2 - i;
        int i13 = c4280fs2.a;
        if (i12 > i13) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i12, i13, "Expected range (", ") to be ≤ viewportSize=").toString());
        }
        float f = i;
        float f2 = c4280fs2.b;
        Object obj2 = UG2.a;
        if (f < f2 || i2 > i13 + f2) {
            Object objB = c4280fs2.b((f < f2 ? i : i2 - i13) - f2, c3890eQ);
            if (objB != xu) {
                objB = obj2;
            }
            if (objB == xu) {
                obj2 = objB;
            }
        }
        if (obj2 == xu) {
            return xu;
        }
        DG dg = DG.o0;
        c3890eQ.R = scrollCaptureCallbackC4426gQ;
        c3890eQ.S = scrollCaptureSession;
        c3890eQ.T = c2765aC0;
        c3890eQ.U = i;
        c3890eQ.V = i2;
        c3890eQ.Y = 2;
        if (X53.a(c3890eQ.P).k0(dg, c3890eQ) == xu) {
            return xu;
        }
        scrollCaptureCallbackC4426gQ2 = scrollCaptureCallbackC4426gQ;
        scrollCaptureSessionF = scrollCaptureSession;
        i3 = i;
        i4 = i2;
        C4280fs0 c4280fs3 = scrollCaptureCallbackC4426gQ2.e;
        i5 = AbstractC9316yf3.i(i3 - AbstractC7404rY0.l(c4280fs3.b), 0, c4280fs3.a);
        C4280fs0 c4280fs4 = scrollCaptureCallbackC4426gQ2.e;
        i6 = AbstractC9316yf3.i(i4 - AbstractC7404rY0.l(c4280fs4.b), 0, c4280fs4.a);
        i7 = c2765aC0.a;
        if (i5 == i6) {
            return C2765aC0.e;
        }
        abstractC0472En1C = scrollCaptureCallbackC4426gQ2.a.c();
        if (abstractC0472En1C != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
        }
        canvasLockHardwareCanvas = scrollCaptureSessionF.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = R9.a;
        Q9 q10 = new Q9();
        q10.a = canvasLockHardwareCanvas;
        q10.f(-i7, -i5);
        abstractC0472En1C.R0(q10, null);
        int iL2 = AbstractC7404rY0.l(scrollCaptureCallbackC4426gQ2.e.b);
        return new C2765aC0(i7, i5 + iL2, c2765aC0.c, i6 + iL2);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC5030if3.f(this.d, C1303Mn1.P, 0, new C3355cQ(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(this.d, null, 0, new C3623dQ(this, scrollCaptureSession, rect, consumer, null), 3);
        c2020Tk2F.U(new I(cancellationSignal, 17));
        cancellationSignal.setOnCancelListener(new C4694hQ(c2020Tk2F, 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(Lf3.f(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.e.b = 0.0f;
        M02 m02 = this.c;
        m02.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
