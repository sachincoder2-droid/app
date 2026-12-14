package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class PS1 implements EZ {
    public static boolean g = true;
    public final RenderNode a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public PS1(C6608oa c6608oa) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", c6608oa);
        this.a = renderNodeCreate;
        if (g) {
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
                VS1 vs1 = VS1.a;
                vs1.c(renderNodeCreate, vs1.a(renderNodeCreate));
                vs1.d(renderNodeCreate, vs1.b(renderNodeCreate));
            }
            TS1.a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            g = false;
        }
    }

    @Override // defpackage.EZ
    public final void A(C5164jA c5164jA, InterfaceC0620Fy1 interfaceC0620Fy1, C8072u20 c8072u20) {
        DisplayListCanvas displayListCanvasStart = this.a.start(b(), a());
        Canvas canvasW = c5164jA.a().w();
        c5164jA.a().x((Canvas) displayListCanvasStart);
        Q9 q9A = c5164jA.a();
        if (interfaceC0620Fy1 != null) {
            q9A.o();
            q9A.d(interfaceC0620Fy1, 1);
        }
        c8072u20.k(q9A);
        if (interfaceC0620Fy1 != null) {
            q9A.k();
        }
        c5164jA.a().x(canvasW);
        this.a.end(displayListCanvasStart);
    }

    @Override // defpackage.EZ
    public final void B(float f) {
        this.a.setPivotY(f);
    }

    @Override // defpackage.EZ
    public final void C(float f) {
        this.a.setElevation(f);
    }

    @Override // defpackage.EZ
    public final int D() {
        return this.d;
    }

    @Override // defpackage.EZ
    public final boolean E() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.EZ
    public final void F(int i) {
        this.c += i;
        this.e += i;
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.EZ
    public final void G(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.EZ
    public final void H(int i) {
        if (AbstractC3707di3.c(i, 1)) {
            this.a.setLayerType(2);
            this.a.setHasOverlappingRendering(true);
        } else if (AbstractC3707di3.c(i, 2)) {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(false);
        } else {
            this.a.setLayerType(0);
            this.a.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.EZ
    public final void I(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            VS1.a.d(this.a, i);
        }
    }

    @Override // defpackage.EZ
    public final boolean J() {
        return this.a.setHasOverlappingRendering(true);
    }

    @Override // defpackage.EZ
    public final void K(Matrix matrix) {
        this.a.getMatrix(matrix);
    }

    @Override // defpackage.EZ
    public final float L() {
        return this.a.getElevation();
    }

    @Override // defpackage.EZ
    public final int a() {
        return this.e - this.c;
    }

    @Override // defpackage.EZ
    public final int b() {
        return this.d - this.b;
    }

    @Override // defpackage.EZ
    public final float c() {
        return this.a.getAlpha();
    }

    @Override // defpackage.EZ
    public final void d(float f) {
        this.a.setRotationY(f);
    }

    @Override // defpackage.EZ
    public final void e(float f) {
        this.a.setAlpha(f);
    }

    @Override // defpackage.EZ
    public final void f(float f) {
        this.a.setRotation(f);
    }

    @Override // defpackage.EZ
    public final void g(float f) {
        this.a.setTranslationY(f);
    }

    @Override // defpackage.EZ
    public final void h(NS1 ns1) {
    }

    @Override // defpackage.EZ
    public final void i(float f) {
        this.a.setScaleX(f);
    }

    @Override // defpackage.EZ
    public final void j() {
        TS1.a.a(this.a);
    }

    @Override // defpackage.EZ
    public final void k(float f) {
        this.a.setTranslationX(f);
    }

    @Override // defpackage.EZ
    public final void l(float f) {
        this.a.setScaleY(f);
    }

    @Override // defpackage.EZ
    public final void m(float f) {
        this.a.setCameraDistance(-f);
    }

    @Override // defpackage.EZ
    public final boolean n() {
        return this.a.isValid();
    }

    @Override // defpackage.EZ
    public final void o(Outline outline) {
        this.a.setOutline(outline);
    }

    @Override // defpackage.EZ
    public final void p(float f) {
        this.a.setRotationX(f);
    }

    @Override // defpackage.EZ
    public final void q(int i) {
        this.b += i;
        this.d += i;
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.EZ
    public final int r() {
        return this.e;
    }

    @Override // defpackage.EZ
    public final boolean s() {
        return this.f;
    }

    @Override // defpackage.EZ
    public final void t(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.a);
    }

    @Override // defpackage.EZ
    public final int u() {
        return this.c;
    }

    @Override // defpackage.EZ
    public final int v() {
        return this.b;
    }

    @Override // defpackage.EZ
    public final void w(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.EZ
    public final void x(boolean z) {
        this.f = z;
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.EZ
    public final boolean y(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        return this.a.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.EZ
    public final void z(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            VS1.a.c(this.a, i);
        }
    }
}
