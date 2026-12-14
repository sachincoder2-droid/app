package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class QS1 implements EZ {
    public final RenderNode a = AbstractC2691Zw1.c();

    @Override // defpackage.EZ
    public final void A(C5164jA c5164jA, InterfaceC0620Fy1 interfaceC0620Fy1, C8072u20 c8072u20) {
        RecordingCanvas recordingCanvasBeginRecording = this.a.beginRecording();
        Q9 q9 = c5164jA.a;
        Canvas canvas = q9.a;
        q9.a = recordingCanvasBeginRecording;
        if (interfaceC0620Fy1 != null) {
            q9.o();
            q9.d(interfaceC0620Fy1, 1);
        }
        c8072u20.k(q9);
        if (interfaceC0620Fy1 != null) {
            q9.k();
        }
        c5164jA.a.a = canvas;
        this.a.endRecording();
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
        return this.a.getRight();
    }

    @Override // defpackage.EZ
    public final boolean E() {
        return this.a.getClipToOutline();
    }

    @Override // defpackage.EZ
    public final void F(int i) {
        this.a.offsetTopAndBottom(i);
    }

    @Override // defpackage.EZ
    public final void G(boolean z) {
        this.a.setClipToOutline(z);
    }

    @Override // defpackage.EZ
    public final void H(int i) {
        RenderNode renderNode = this.a;
        if (AbstractC3707di3.c(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC3707di3.c(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.EZ
    public final void I(int i) {
        this.a.setSpotShadowColor(i);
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
        return this.a.getHeight();
    }

    @Override // defpackage.EZ
    public final int b() {
        return this.a.getWidth();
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
        this.a.setRotationZ(f);
    }

    @Override // defpackage.EZ
    public final void g(float f) {
        this.a.setTranslationY(f);
    }

    @Override // defpackage.EZ
    public final void h(NS1 ns1) {
        if (Build.VERSION.SDK_INT >= 31) {
            RS1.a.a(this.a, ns1);
        }
    }

    @Override // defpackage.EZ
    public final void i(float f) {
        this.a.setScaleX(f);
    }

    @Override // defpackage.EZ
    public final void j() {
        this.a.discardDisplayList();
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
        this.a.setCameraDistance(f);
    }

    @Override // defpackage.EZ
    public final boolean n() {
        return this.a.hasDisplayList();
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
        this.a.offsetLeftAndRight(i);
    }

    @Override // defpackage.EZ
    public final int r() {
        return this.a.getBottom();
    }

    @Override // defpackage.EZ
    public final boolean s() {
        return this.a.getClipToBounds();
    }

    @Override // defpackage.EZ
    public final void t(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // defpackage.EZ
    public final int u() {
        return this.a.getTop();
    }

    @Override // defpackage.EZ
    public final int v() {
        return this.a.getLeft();
    }

    @Override // defpackage.EZ
    public final void w(float f) {
        this.a.setPivotX(f);
    }

    @Override // defpackage.EZ
    public final void x(boolean z) {
        this.a.setClipToBounds(z);
    }

    @Override // defpackage.EZ
    public final boolean y(int i, int i2, int i3, int i4) {
        return this.a.setPosition(i, i2, i3, i4);
    }

    @Override // defpackage.EZ
    public final void z(int i) {
        this.a.setAmbientShadowColor(i);
    }
}
