package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Om0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1506Om0 implements InterfaceC1195Lm0 {
    public static final AtomicBoolean A = new AtomicBoolean(true);
    public final C5164jA b;
    public final C4898iA c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public int h;
    public final int i;
    public float j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;
    public NS1 z;

    public C1506Om0(View view, C5164jA c5164jA, C4898iA c4898iA) {
        this.b = c5164jA;
        this.c = c4898iA;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.d = renderNodeCreate;
        this.e = 0L;
        if (A.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                WS1 ws1 = WS1.a;
                ws1.c(renderNodeCreate, ws1.a(renderNodeCreate));
                ws1.d(renderNodeCreate, ws1.b(renderNodeCreate));
            }
            US1.a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        O(0);
        this.h = 0;
        this.i = 3;
        this.j = 1.0f;
        this.l = 1.0f;
        this.m = 1.0f;
        int i = C8427vM.i;
        this.q = Nh3.e();
        this.r = Nh3.e();
        this.v = 8.0f;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void A(boolean z) {
        this.w = z;
        N();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int B() {
        return this.h;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float C() {
        return this.s;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void D(int i) {
        this.h = i;
        if (AbstractC3439ci3.c(i, 1) || !We3.h(this.i, 3)) {
            O(1);
        } else {
            O(this.h);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void E(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.r = j;
            WS1.a.d(this.d, Qh3.n(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final Matrix F() {
        Matrix matrix = this.f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float G() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float H() {
        return this.p;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float I() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float J() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int K() {
        return this.i;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void L(long j) {
        if (R73.h(j)) {
            this.k = true;
            this.d.setPivotX(C3568dC0.c(this.e) / 2.0f);
            this.d.setPivotY(C3568dC0.b(this.e) / 2.0f);
        } else {
            this.k = false;
            this.d.setPivotX(C1935Sp1.e(j));
            this.d.setPivotY(C1935Sp1.f(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long M() {
        return this.q;
    }

    public final void N() {
        boolean z = this.w;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.x) {
            this.x = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.y) {
            this.y = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void O(int i) {
        RenderNode renderNode = this.d;
        if (AbstractC3439ci3.c(i, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC3439ci3.c(i, 2)) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final boolean a() {
        return this.w;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float b() {
        return this.l;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float c() {
        return this.j;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void d(float f) {
        this.t = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void e(float f) {
        this.j = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void f(float f) {
        this.u = f;
        this.d.setRotation(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void g(float f) {
        this.o = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void h(NS1 ns1) {
        this.z = ns1;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void i(float f) {
        this.l = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void j() {
        US1.a.a(this.d);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void k(float f) {
        this.n = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void l(float f) {
        this.m = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void m(float f) {
        this.v = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final boolean n() {
        return this.d.isValid();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void o(Outline outline) {
        this.d.setOutline(outline);
        this.g = outline != null;
        N();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void p(float f) {
        this.s = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void q(float f) {
        this.p = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float r() {
        return this.o;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final NS1 s() {
        return this.z;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long t() {
        return this.r;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void u(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.q = j;
            WS1.a.c(this.d, Qh3.n(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float v() {
        return this.v;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void w(long j, int i, int i2) {
        this.d.setLeftTopRightBottom(i, i2, C3568dC0.c(j) + i, C3568dC0.b(j) + i2);
        if (C3568dC0.a(this.e, j)) {
            return;
        }
        if (this.k) {
            this.d.setPivotX(C3568dC0.c(j) / 2.0f);
            this.d.setPivotY(C3568dC0.b(j) / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float x() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void y(GY gy, EnumC8144uI0 enumC8144uI0, C1091Km0 c1091Km0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Canvas canvasStart = this.d.start(C3568dC0.c(this.e), C3568dC0.b(this.e));
        try {
            C5164jA c5164jA = this.b;
            Canvas canvasW = c5164jA.a().w();
            c5164jA.a().x(canvasStart);
            Q9 q9A = c5164jA.a();
            C4898iA c4898iA = this.c;
            long jD = Mf3.d(this.e);
            GY gyV = c4898iA.H().v();
            EnumC8144uI0 enumC8144uI0Z = c4898iA.H().z();
            InterfaceC3024bA interfaceC3024bAT = c4898iA.H().t();
            long jC = c4898iA.H().C();
            C1091Km0 c1091Km0X = c4898iA.H().x();
            C7398rW2 c7398rW2H = c4898iA.H();
            c7398rW2H.T(gy);
            c7398rW2H.V(enumC8144uI0);
            c7398rW2H.S(q9A);
            c7398rW2H.W(jD);
            c7398rW2H.U(c1091Km0);
            q9A.o();
            try {
                interfaceC0139Bi0.k(c4898iA);
                q9A.k();
                C7398rW2 c7398rW2H2 = c4898iA.H();
                c7398rW2H2.T(gyV);
                c7398rW2H2.V(enumC8144uI0Z);
                c7398rW2H2.S(interfaceC3024bAT);
                c7398rW2H2.W(jC);
                c7398rW2H2.U(c1091Km0X);
                c5164jA.a().x(canvasW);
                this.d.end(canvasStart);
            } catch (Throwable th) {
                q9A.k();
                C7398rW2 c7398rW2H3 = c4898iA.H();
                c7398rW2H3.T(gyV);
                c7398rW2H3.V(enumC8144uI0Z);
                c7398rW2H3.S(interfaceC3024bAT);
                c7398rW2H3.W(jC);
                c7398rW2H3.U(c1091Km0X);
                throw th;
            }
        } catch (Throwable th2) {
            this.d.end(canvasStart);
            throw th2;
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void z(InterfaceC3024bA interfaceC3024bA) {
        R9.a(interfaceC3024bA).drawRenderNode(this.d);
    }
}
