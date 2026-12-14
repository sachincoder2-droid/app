package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class WK1 extends FrameLayout {
    public SK1 O;
    public XK1 P;
    public final C6809pJ0 Q;
    public boolean R;
    public final C1807Rj1 S;
    public final AtomicReference T;
    public final YK1 U;
    public InterfaceC1449Ny V;
    public final RK1 W;
    public final QK1 a0;
    public final C1563Pa1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [QK1] */
    public WK1(Context context) {
        super(context, null, 0, 0);
        this.O = SK1.PERFORMANCE;
        C6809pJ0 c6809pJ0 = new C6809pJ0();
        c6809pJ0.h = UK1.FILL_CENTER;
        this.Q = c6809pJ0;
        this.R = true;
        this.S = new C1807Rj1(VK1.O);
        this.T = new AtomicReference();
        this.U = new YK1(c6809pJ0);
        this.W = new RK1(this);
        this.a0 = new View.OnLayoutChangeListener() { // from class: QK1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WK1 wk1 = this.a;
                wk1.getClass();
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                wk1.a();
                AbstractC3672db3.d();
                wk1.getViewPort();
            }
        };
        this.b0 = new C1563Pa1(this, 4);
        AbstractC3672db3.d();
        Resources.Theme theme = context.getTheme();
        int[] iArr = HN1.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        EL2.c(this, context, iArr, null, typedArrayObtainStyledAttributes, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, ((UK1) c6809pJ0.h).O);
            for (UK1 uk1 : UK1.values()) {
                if (uk1.O == integer) {
                    setScaleType(uk1);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, 0);
                    for (SK1 sk1 : SK1.values()) {
                        if (sk1.O == integer2) {
                            setImplementationMode(sk1);
                            typedArrayObtainStyledAttributes.recycle();
                            new ScaleGestureDetector(context, new TK1(this));
                            if (getBackground() == null) {
                                setBackgroundColor(JT.a(getContext(), R.color.black));
                                return;
                            }
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(C1105Kp2 c1105Kp2, SK1 sk1) {
        boolean zEquals = c1105Kp2.e.h().f().equals("androidx.camera.camera2.legacy");
        KA ka = CZ.a;
        boolean z = (ka.d(C1728Qp2.class) == null && ka.d(C1624Pp2.class) == null) ? false : true;
        if (zEquals || z) {
            return true;
        }
        int iOrdinal = sk1.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + sk1);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i;
    }

    public final void a() {
        Display display;
        InterfaceC1449Ny interfaceC1449Ny;
        AbstractC3672db3.d();
        if (this.P != null) {
            if (this.R && (display = getDisplay()) != null && (interfaceC1449Ny = this.V) != null) {
                int iH = interfaceC1449Ny.h(display.getRotation());
                int rotation = display.getRotation();
                C6809pJ0 c6809pJ0 = this.Q;
                if (c6809pJ0.d) {
                    c6809pJ0.a = iH;
                    c6809pJ0.b = rotation;
                }
            }
            this.P.f();
        }
        YK1 yk1 = this.U;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        yk1.getClass();
        AbstractC3672db3.d();
        synchronized (yk1) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0) {
                    yk1.a.c(size, layoutDirection);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        Bitmap bitmapB;
        AbstractC3672db3.d();
        XK1 xk1 = this.P;
        if (xk1 == null || (bitmapB = xk1.b()) == null) {
            return null;
        }
        FrameLayout frameLayout = xk1.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        C6809pJ0 c6809pJ0 = xk1.c;
        if (!c6809pJ0.h()) {
            return bitmapB;
        }
        Matrix matrixF = c6809pJ0.f();
        RectF rectFG = c6809pJ0.g(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapB.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixF);
        matrix.postScale(rectFG.width() / ((Size) c6809pJ0.e).getWidth(), rectFG.height() / ((Size) c6809pJ0.e).getHeight());
        matrix.postTranslate(rectFG.left, rectFG.top);
        canvas.drawBitmap(bitmapB, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public AbstractC0306Cy getController() {
        AbstractC3672db3.d();
        return null;
    }

    public SK1 getImplementationMode() {
        AbstractC3672db3.d();
        return this.O;
    }

    public AbstractC3160bg1 getMeteringPointFactory() {
        AbstractC3672db3.d();
        return this.U;
    }

    public C0196Bw1 getOutputTransform() {
        Matrix matrixE;
        C6809pJ0 c6809pJ0 = this.Q;
        AbstractC3672db3.d();
        try {
            matrixE = c6809pJ0.e(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixE = null;
        }
        Rect rect = (Rect) c6809pJ0.f;
        if (matrixE == null || rect == null) {
            return null;
        }
        RectF rectF = CE2.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(CE2.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixE.preConcat(matrix);
        if (this.P instanceof C5171jB2) {
            matrixE.postConcat(getMatrix());
        } else {
            getMatrix().isIdentity();
        }
        new Size(rect.width(), rect.height());
        return new C0196Bw1();
    }

    public KO0 getPreviewStreamState() {
        return this.S;
    }

    public UK1 getScaleType() {
        AbstractC3672db3.d();
        return (UK1) this.Q.h;
    }

    public Matrix getSensorToViewTransform() {
        AbstractC3672db3.d();
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        C6809pJ0 c6809pJ0 = this.Q;
        if (!c6809pJ0.h()) {
            return null;
        }
        Matrix matrix = new Matrix((Matrix) c6809pJ0.g);
        matrix.postConcat(c6809pJ0.e(size, layoutDirection));
        return matrix;
    }

    public GK1 getSurfaceProvider() {
        AbstractC3672db3.d();
        return this.b0;
    }

    public C4949iM2 getViewPort() {
        AbstractC3672db3.d();
        if (getDisplay() == null) {
            return null;
        }
        int rotation = getDisplay().getRotation();
        AbstractC3672db3.d();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Rational rational = new Rational(getWidth(), getHeight());
        int viewPortScaleType = getViewPortScaleType();
        int layoutDirection = getLayoutDirection();
        C4949iM2 c4949iM2 = new C4949iM2();
        c4949iM2.a = viewPortScaleType;
        c4949iM2.b = rational;
        c4949iM2.c = rotation;
        c4949iM2.d = layoutDirection;
        return c4949iM2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.W, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.a0);
        XK1 xk1 = this.P;
        if (xk1 != null) {
            xk1.c();
        }
        AbstractC3672db3.d();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.a0);
        XK1 xk1 = this.P;
        if (xk1 != null) {
            xk1.d();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.W);
    }

    public void setController(AbstractC0306Cy abstractC0306Cy) {
        AbstractC3672db3.d();
        AbstractC3672db3.d();
        getViewPort();
    }

    public void setImplementationMode(SK1 sk1) {
        AbstractC3672db3.d();
        this.O = sk1;
    }

    public void setScaleType(UK1 uk1) {
        AbstractC3672db3.d();
        this.Q.h = uk1;
        a();
        AbstractC3672db3.d();
        getViewPort();
    }
}
