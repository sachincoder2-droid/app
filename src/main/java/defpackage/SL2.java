package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.security.crypto.MasterKey;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class SL2 extends View implements InterfaceC1339Mw1 {
    public static final YZ g0 = new YZ(4);
    public static Method h0;
    public static Field i0;
    public static boolean j0;
    public static boolean k0;
    public final C6608oa O;
    public final W20 P;
    public InterfaceC0555Fi0 Q;
    public InterfaceC0035Ai0 R;
    public final C3227bw1 S;
    public boolean T;
    public Rect U;
    public boolean V;
    public boolean W;
    public final C5164jA a0;
    public final C6805pI0 b0;
    public long c0;
    public boolean d0;
    public final long e0;
    public int f0;

    public SL2(C6608oa c6608oa, W20 w20, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(c6608oa.getContext());
        this.O = c6608oa;
        this.P = w20;
        this.Q = interfaceC0555Fi0;
        this.R = interfaceC0035Ai0;
        this.S = new C3227bw1();
        this.a0 = new C5164jA();
        this.b0 = new C6805pI0(QL2.Q);
        int i = BE2.c;
        this.c0 = BE2.b;
        this.d0 = true;
        setWillNotDraw(false);
        w20.addView(this);
        this.e0 = View.generateViewId();
    }

    private final InterfaceC0620Fy1 getManualClipPath() {
        if (getClipToOutline()) {
            C3227bw1 c3227bw1 = this.S;
            if (!(!c3227bw1.g)) {
                c3227bw1.d();
                return c3227bw1.e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z) {
        if (z != this.V) {
            this.V = z;
            this.O.r(this, z);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void a(QU1 qu1) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        int i = qu1.O | this.f0;
        if ((i & 4096) != 0) {
            long j = qu1.b0;
            this.c0 = j;
            setPivotX(BE2.b(j) * getWidth());
            setPivotY(BE2.c(this.c0) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(qu1.P);
        }
        if ((i & 2) != 0) {
            setScaleY(qu1.Q);
        }
        if ((i & 4) != 0) {
            setAlpha(qu1.R);
        }
        if ((i & 8) != 0) {
            setTranslationX(qu1.S);
        }
        if ((i & 16) != 0) {
            setTranslationY(qu1.T);
        }
        if ((i & 32) != 0) {
            setElevation(qu1.U);
        }
        if ((i & 1024) != 0) {
            setRotation(qu1.Z);
        }
        if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            setRotationX(qu1.X);
        }
        if ((i & 512) != 0) {
            setRotationY(qu1.Y);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(qu1.a0);
        }
        boolean z = true;
        boolean z2 = getManualClipPath() != null;
        boolean z3 = qu1.d0;
        GD0 gd0 = AbstractC5416k63.a;
        boolean z4 = z3 && qu1.c0 != gd0;
        if ((i & 24576) != 0) {
            this.T = z3 && qu1.c0 == gd0;
            m();
            setClipToOutline(z4);
        }
        boolean zC = this.S.c(qu1.j0, qu1.R, z4, qu1.U, qu1.f0);
        C3227bw1 c3227bw1 = this.S;
        if (c3227bw1.f) {
            setOutlineProvider(c3227bw1.b() != null ? g0 : null);
        }
        boolean z5 = getManualClipPath() != null;
        if (z2 != z5 || (z5 && zC)) {
            invalidate();
        }
        if (!this.W && getElevation() > 0.0f && (interfaceC0035Ai0 = this.R) != null) {
            interfaceC0035Ai0.a();
        }
        if ((i & 7963) != 0) {
            this.b0.c();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = i & 64;
            WL2 wl2 = WL2.a;
            if (i3 != 0) {
                wl2.a(this, Qh3.n(qu1.V));
            }
            if ((i & 128) != 0) {
                wl2.b(this, Qh3.n(qu1.W));
            }
        }
        if (i2 >= 31 && (131072 & i) != 0) {
            YL2.a.a(this, qu1.i0);
        }
        if ((i & 32768) != 0) {
            int i4 = qu1.e0;
            if (AbstractC3707di3.c(i4, 1)) {
                setLayerType(2, null);
            } else if (AbstractC3707di3.c(i4, 2)) {
                setLayerType(0, null);
                z = false;
            } else {
                setLayerType(0, null);
            }
            this.d0 = z;
        }
        this.f0 = qu1.O;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final long b(long j, boolean z) {
        C6805pI0 c6805pI0 = this.b0;
        if (!z) {
            return C7672sY0.b(j, c6805pI0.b(this));
        }
        float[] fArrA = c6805pI0.a(this);
        if (fArrA != null) {
            return C7672sY0.b(j, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void c(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (i == getWidth() && i2 == getHeight()) {
            return;
        }
        setPivotX(BE2.b(this.c0) * i);
        setPivotY(BE2.c(this.c0) * i2);
        setOutlineProvider(this.S.b() != null ? g0 : null);
        layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
        m();
        this.b0.c();
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void d(float[] fArr) {
        C7672sY0.g(fArr, this.b0.b(this));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        C5164jA c5164jA = this.a0;
        Q9 q9 = c5164jA.a;
        Canvas canvas2 = q9.a;
        q9.a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            q9.o();
            this.S.a(q9);
            z = true;
        }
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        if (interfaceC0555Fi0 != null) {
            interfaceC0555Fi0.j(q9, null);
        }
        if (z) {
            q9.k();
        }
        c5164jA.a.a = canvas2;
        setInvalidated(false);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void e(C3981ek1 c3981ek1, boolean z) {
        C6805pI0 c6805pI0 = this.b0;
        if (!z) {
            C7672sY0.c(c6805pI0.b(this), c3981ek1);
            return;
        }
        float[] fArrA = c6805pI0.a(this);
        if (fArrA != null) {
            C7672sY0.c(fArrA, c3981ek1);
            return;
        }
        c3981ek1.b = 0.0f;
        c3981ek1.c = 0.0f;
        c3981ek1.d = 0.0f;
        c3981ek1.e = 0.0f;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void f(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.P.addView(this);
        this.T = false;
        this.W = false;
        int i = BE2.c;
        this.c0 = BE2.b;
        this.Q = interfaceC0555Fi0;
        this.R = interfaceC0035Ai0;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void g(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        boolean z = getElevation() > 0.0f;
        this.W = z;
        if (z) {
            interfaceC3024bA.u();
        }
        this.P.a(interfaceC3024bA, this, getDrawingTime());
        if (this.W) {
            interfaceC3024bA.q();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final W20 getContainer() {
        return this.P;
    }

    public long getLayerId() {
        return this.e0;
    }

    public final C6608oa getOwnerView() {
        return this.O;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return RL2.a(this.O);
        }
        return -1L;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void h(float[] fArr) {
        float[] fArrA = this.b0.a(this);
        if (fArrA != null) {
            C7672sY0.g(fArr, fArrA);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.d0;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void i() {
        setInvalidated(false);
        C6608oa c6608oa = this.O;
        c6608oa.q0 = true;
        this.Q = null;
        this.R = null;
        c6608oa.A(this);
        this.P.removeViewInLayout(this);
    }

    @Override // android.view.View, defpackage.InterfaceC1339Mw1
    public final void invalidate() {
        if (this.V) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.O.invalidate();
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void j(long j) {
        int i = (int) (j >> 32);
        int left = getLeft();
        C6805pI0 c6805pI0 = this.b0;
        if (i != left) {
            offsetLeftAndRight(i - getLeft());
            c6805pI0.c();
        }
        int i2 = (int) (j & 4294967295L);
        if (i2 != getTop()) {
            offsetTopAndBottom(i2 - getTop());
            c6805pI0.c();
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void k() {
        if (!this.V || k0) {
            return;
        }
        AbstractC6369nf3.j(this);
        setInvalidated(false);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final boolean l(long j) {
        AbstractC2959aw1 abstractC2959aw1;
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        if (this.T) {
            return 0.0f <= fE && fE < ((float) getWidth()) && 0.0f <= f && f < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C3227bw1 c3227bw1 = this.S;
        if (c3227bw1.m && (abstractC2959aw1 = c3227bw1.c) != null) {
            return AbstractC5848li3.k(abstractC2959aw1, C1935Sp1.e(j), C1935Sp1.f(j), null, null);
        }
        return true;
    }

    public final void m() {
        Rect rect;
        if (this.T) {
            Rect rect2 = this.U;
            if (rect2 == null) {
                this.U = new Rect(0, 0, getWidth(), getHeight());
            } else {
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.U;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }
}
