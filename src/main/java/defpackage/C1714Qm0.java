package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: renamed from: Qm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1714Qm0 implements InterfaceC1195Lm0 {
    public final C5164jA b;
    public final C4898iA c;
    public final RenderNode d;
    public long e;
    public Matrix f;
    public boolean g;
    public float h;
    public final int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public long p;
    public float q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public boolean v;
    public boolean w;
    public NS1 x;
    public int y;

    public C1714Qm0() {
        C5164jA c5164jA = new C5164jA();
        C4898iA c4898iA = new C4898iA();
        this.b = c5164jA;
        this.c = c4898iA;
        RenderNode renderNodeO = AbstractC3257c30.o();
        this.d = renderNodeO;
        this.e = 0L;
        renderNodeO.setClipToBounds(false);
        O(renderNodeO, 0);
        this.h = 1.0f;
        this.i = 3;
        this.j = 1.0f;
        this.k = 1.0f;
        long j = C8427vM.b;
        this.o = j;
        this.p = j;
        this.t = 8.0f;
        this.y = 0;
    }

    public static void O(RenderNode renderNode, int i) {
        if (AbstractC3439ci3.c(i, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC3439ci3.c(i, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void A(boolean z) {
        this.u = z;
        N();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int B() {
        return this.y;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float C() {
        return this.q;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void D(int i) {
        this.y = i;
        if (AbstractC3439ci3.c(i, 1) || (!We3.h(this.i, 3)) || this.x != null) {
            O(this.d, 1);
        } else {
            O(this.d, this.y);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void E(long j) {
        this.p = j;
        this.d.setSpotShadowColor(Qh3.n(j));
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
        return this.r;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float H() {
        return this.n;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float I() {
        return this.k;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float J() {
        return this.s;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final int K() {
        return this.i;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void L(long j) {
        if (R73.h(j)) {
            this.d.resetPivot();
        } else {
            this.d.setPivotX(C1935Sp1.e(j));
            this.d.setPivotY(C1935Sp1.f(j));
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long M() {
        return this.o;
    }

    public final void N() {
        boolean z = this.u;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.v) {
            this.v = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.w) {
            this.w = z2;
            this.d.setClipToOutline(z2);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final boolean a() {
        return this.u;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float b() {
        return this.j;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float c() {
        return this.h;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void d(float f) {
        this.r = f;
        this.d.setRotationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void e(float f) {
        this.h = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void f(float f) {
        this.s = f;
        this.d.setRotationZ(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void g(float f) {
        this.m = f;
        this.d.setTranslationY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void h(NS1 ns1) {
        this.x = ns1;
        if (Build.VERSION.SDK_INT >= 31) {
            XS1.a.a(this.d, ns1);
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void i(float f) {
        this.j = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void j() {
        this.d.discardDisplayList();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void k(float f) {
        this.l = f;
        this.d.setTranslationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void l(float f) {
        this.k = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void m(float f) {
        this.t = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final boolean n() {
        return this.d.hasDisplayList();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void o(Outline outline) {
        this.d.setOutline(outline);
        this.g = outline != null;
        N();
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void p(float f) {
        this.q = f;
        this.d.setRotationX(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void q(float f) {
        this.n = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float r() {
        return this.m;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final NS1 s() {
        return this.x;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final long t() {
        return this.p;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void u(long j) {
        this.o = j;
        this.d.setAmbientShadowColor(Qh3.n(j));
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float v() {
        return this.t;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void w(long j, int i, int i2) {
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = Mf3.d(j);
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final float x() {
        return this.l;
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void y(GY gy, EnumC8144uI0 enumC8144uI0, C1091Km0 c1091Km0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C4898iA c4898iA = this.c;
        RecordingCanvas recordingCanvasBeginRecording = this.d.beginRecording();
        try {
            C5164jA c5164jA = this.b;
            Q9 q9 = c5164jA.a;
            Canvas canvas = q9.a;
            q9.a = recordingCanvasBeginRecording;
            C7398rW2 c7398rW2 = c4898iA.P;
            c7398rW2.T(gy);
            c7398rW2.V(enumC8144uI0);
            c7398rW2.Q = c1091Km0;
            c7398rW2.W(this.e);
            c7398rW2.S(q9);
            interfaceC0139Bi0.k(c4898iA);
            c5164jA.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.InterfaceC1195Lm0
    public final void z(InterfaceC3024bA interfaceC3024bA) {
        Canvas canvas = R9.a;
        ((Q9) interfaceC3024bA).a.drawRenderNode(this.d);
    }
}
