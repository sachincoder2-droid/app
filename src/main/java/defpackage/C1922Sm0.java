package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: Sm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1922Sm0 implements InterfaceC1195Lm0 {
    public static final C1818Rm0 B = new C1818Rm0();
    public NS1 A;
    public final X20 b;
    public final C5164jA c;
    public final TL2 d;
    public final Resources e;
    public final Rect f;
    public int g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final int m;
    public int n;
    public float o;
    public boolean p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public C1922Sm0(X20 x20) {
        C5164jA c5164jA = new C5164jA();
        C4898iA c4898iA = new C4898iA();
        this.b = x20;
        this.c = c5164jA;
        TL2 tl2 = new TL2(x20, c5164jA, c4898iA);
        this.d = tl2;
        this.e = x20.getResources();
        this.f = new Rect();
        x20.addView(tl2);
        tl2.setClipBounds(null);
        this.i = 0L;
        View.generateViewId();
        this.m = 3;
        this.n = 0;
        this.o = 1.0f;
        this.q = 1.0f;
        this.r = 1.0f;
        long j = C8427vM.b;
        this.v = j;
        this.w = j;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void A(boolean z) {
        boolean z2 = false;
        this.l = z && !this.k;
        this.j = true;
        if (z && this.k) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int B() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float C() {
        return this.x;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void D(int i) {
        this.n = i;
        if (AbstractC3439ci3.c(i, 1) || (!We3.h(this.m, 3))) {
            N(1);
        } else {
            N(this.n);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void E(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.w = j;
            XL2.a.c(this.d, Qh3.n(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final Matrix F() {
        return this.d.getMatrix();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float G() {
        return this.y;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float H() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float I() {
        return this.r;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float J() {
        return this.z;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int K() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void L(long j) {
        boolean zH = R73.h(j);
        TL2 tl2 = this.d;
        if (!zH) {
            this.p = false;
            tl2.setPivotX(C1935Sp1.e(j));
            tl2.setPivotY(C1935Sp1.f(j));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                XL2.a.a(tl2);
                return;
            }
            this.p = true;
            tl2.setPivotX(((int) (this.i >> 32)) / 2.0f);
            tl2.setPivotY(((int) (this.i & 4294967295L)) / 2.0f);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long M() {
        return this.v;
    }

    public final void N(int i) {
        boolean z = true;
        boolean zC = AbstractC3439ci3.c(i, 1);
        TL2 tl2 = this.d;
        if (zC) {
            tl2.setLayerType(2, null);
        } else if (AbstractC3439ci3.c(i, 2)) {
            tl2.setLayerType(0, null);
            z = false;
        } else {
            tl2.setLayerType(0, null);
        }
        tl2.setCanUseCompositingLayer$ui_graphics_release(z);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final boolean a() {
        return this.l || this.d.getClipToOutline();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float b() {
        return this.q;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float c() {
        return this.o;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void d(float f) {
        this.y = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void e(float f) {
        this.o = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void f(float f) {
        this.z = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void g(float f) {
        this.t = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void h(NS1 ns1) {
        this.A = ns1;
        if (Build.VERSION.SDK_INT >= 31) {
            ZL2.a.a(this.d, ns1);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void i(float f) {
        this.q = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void j() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void k(float f) {
        this.s = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void l(float f) {
        this.r = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void m(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void o(Outline outline) {
        TL2 tl2 = this.d;
        tl2.S = outline;
        tl2.invalidateOutline();
        if (a() && outline != null) {
            tl2.setClipToOutline(true);
            if (this.l) {
                this.l = false;
                this.j = true;
            }
        }
        this.k = outline != null;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void p(float f) {
        this.x = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void q(float f) {
        this.u = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float r() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final NS1 s() {
        return this.A;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long t() {
        return this.w;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void u(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            XL2.a.b(this.d, Qh3.n(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float v() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void w(long j, int i, int i2) {
        boolean zA = C3568dC0.a(this.i, j);
        TL2 tl2 = this.d;
        if (zA) {
            int i3 = this.g;
            if (i3 != i) {
                tl2.offsetLeftAndRight(i - i3);
            }
            int i4 = this.h;
            if (i4 != i2) {
                tl2.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (a()) {
                this.j = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            tl2.layout(i, i2, i + i5, i2 + i6);
            this.i = j;
            if (this.p) {
                tl2.setPivotX(i5 / 2.0f);
                tl2.setPivotY(i6 / 2.0f);
            }
        }
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float x() {
        return this.s;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.InterfaceC1195Lm0
    public final void y(GY gy, EnumC8144uI0 enumC8144uI0, C1091Km0 c1091Km0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        TL2 tl2 = this.d;
        ViewParent parent = tl2.getParent();
        X20 x20 = this.b;
        if (parent == null) {
            x20.addView(tl2);
        }
        tl2.U = gy;
        tl2.V = enumC8144uI0;
        tl2.W = interfaceC0139Bi0;
        tl2.a0 = c1091Km0;
        if (tl2.isAttachedToWindow()) {
            tl2.setVisibility(4);
            tl2.setVisibility(0);
            try {
                C5164jA c5164jA = this.c;
                C1818Rm0 c1818Rm0 = B;
                Q9 q9 = c5164jA.a;
                Canvas canvas = q9.a;
                q9.a = c1818Rm0;
                x20.a(q9, tl2, tl2.getDrawingTime());
                c5164jA.a.a = canvas;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void z(InterfaceC3024bA interfaceC3024bA) {
        Rect rect;
        boolean z = this.j;
        TL2 tl2 = this.d;
        if (z) {
            if (!a() || this.k) {
                rect = null;
            } else {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = tl2.getWidth();
                rect.bottom = tl2.getHeight();
            }
            tl2.setClipBounds(rect);
        }
        Canvas canvas = R9.a;
        if (((Q9) interfaceC3024bA).a.isHardwareAccelerated()) {
            this.b.a(interfaceC3024bA, tl2, tl2.getDrawingTime());
        }
    }
}
