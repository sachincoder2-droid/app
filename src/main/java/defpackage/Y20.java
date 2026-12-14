package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class Y20 extends If3 implements Z20 {
    public final /* synthetic */ int c = 1;
    public final C3935eb d;
    public final C8886x40 e;
    public Object f;

    public Y20(C3935eb c3935eb, C8886x40 c8886x40) {
        this.d = c3935eb;
        this.e = c8886x40;
    }

    public static boolean r(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean s(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(C1935Sp1.e(j), C1935Sp1.f(j));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.Z20
    public final void e(JI0 ji0) {
        boolean zS;
        boolean zR;
        int i;
        float fB;
        int i2;
        float fB2;
        C8886x40 c8886x40 = this.e;
        C3935eb c3935eb = this.d;
        switch (this.c) {
            case 0:
                c3935eb.j(ji0.O.d());
                C4898iA c4898iA = ji0.O;
                if (C2088Ub2.e(c4898iA.d())) {
                    ji0.b();
                    return;
                }
                ji0.b();
                c3935eb.Q.getValue();
                InterfaceC3024bA interfaceC3024bAT = c4898iA.P.t();
                Canvas canvas = R9.a;
                Canvas canvas2 = ((Q9) interfaceC3024bAT).a;
                boolean zF = C8886x40.f(c8886x40.f);
                C0612Fw1 c0612Fw1 = (C0612Fw1) this.f;
                if (zF) {
                    zS = s(270.0f, R73.a(-C2088Ub2.b(ji0.O.d()), ji0.C(c0612Fw1.b.a(ji0.getLayoutDirection()))), c8886x40.c(), canvas2);
                } else {
                    zS = false;
                }
                if (C8886x40.f(c8886x40.d)) {
                    zS = s(0.0f, R73.a(0.0f, ji0.C(c0612Fw1.b.d())), c8886x40.e(), canvas2) || zS;
                }
                if (C8886x40.f(c8886x40.g)) {
                    zS = s(90.0f, R73.a(0.0f, ji0.C(c0612Fw1.b.b(ji0.getLayoutDirection())) + (-((float) AbstractC7404rY0.l(C2088Ub2.d(ji0.O.d()))))), c8886x40.d(), canvas2) || zS;
                }
                if (C8886x40.f(c8886x40.e)) {
                    EdgeEffect edgeEffectB = c8886x40.b();
                    float fC = ji0.C(c0612Fw1.b.c());
                    C4898iA c4898iA2 = ji0.O;
                    zS = s(180.0f, R73.a(-C2088Ub2.d(c4898iA2.d()), (-C2088Ub2.b(c4898iA2.d())) + fC), edgeEffectB, canvas2) || zS;
                }
                if (zS) {
                    c3935eb.c();
                    return;
                }
                return;
            default:
                c3935eb.j(ji0.O.d());
                C4898iA c4898iA3 = ji0.O;
                if (C2088Ub2.e(c4898iA3.d())) {
                    ji0.b();
                    return;
                }
                c3935eb.Q.getValue();
                float fC2 = ji0.C(AbstractC6000mI.a);
                InterfaceC3024bA interfaceC3024bAT2 = c4898iA3.P.t();
                Canvas canvas3 = R9.a;
                Canvas canvas4 = ((Q9) interfaceC3024bAT2).a;
                boolean z = C8886x40.f(c8886x40.d) || C8886x40.g(c8886x40.h) || C8886x40.f(c8886x40.e) || C8886x40.g(c8886x40.i);
                boolean z2 = C8886x40.f(c8886x40.f) || C8886x40.g(c8886x40.j) || C8886x40.f(c8886x40.g) || C8886x40.g(c8886x40.k);
                if (z && z2) {
                    t().setPosition(0, 0, canvas4.getWidth(), canvas4.getHeight());
                } else if (z) {
                    t().setPosition(0, 0, (AbstractC7404rY0.l(fC2) * 2) + canvas4.getWidth(), canvas4.getHeight());
                } else {
                    if (!z2) {
                        ji0.b();
                        return;
                    }
                    t().setPosition(0, 0, canvas4.getWidth(), (AbstractC7404rY0.l(fC2) * 2) + canvas4.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = t().beginRecording();
                if (C8886x40.g(c8886x40.j)) {
                    EdgeEffect edgeEffectA = c8886x40.j;
                    if (edgeEffectA == null) {
                        edgeEffectA = c8886x40.a();
                        c8886x40.j = edgeEffectA;
                    }
                    r(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                boolean zF2 = C8886x40.f(c8886x40.f);
                C4754he c4754he = C4754he.a;
                if (zF2) {
                    EdgeEffect edgeEffectC = c8886x40.c();
                    zR = r(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (C8886x40.g(c8886x40.f)) {
                        float f = C1935Sp1.f(c3935eb.b());
                        EdgeEffect edgeEffectA2 = c8886x40.j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = c8886x40.a();
                            c8886x40.j = edgeEffectA2;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 31) {
                            fB2 = c4754he.b(edgeEffectC);
                            i2 = 1;
                        } else {
                            i2 = 1;
                            fB2 = 0.0f;
                        }
                        float f2 = i2 - f;
                        if (i3 >= 31) {
                            c4754he.c(edgeEffectA2, fB2, f2);
                        } else {
                            edgeEffectA2.onPull(fB2, f2);
                        }
                    } else {
                        fC2 = fC2;
                    }
                } else {
                    fC2 = fC2;
                    zR = false;
                }
                if (C8886x40.g(c8886x40.h)) {
                    EdgeEffect edgeEffectA3 = c8886x40.h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = c8886x40.a();
                        c8886x40.h = edgeEffectA3;
                    }
                    r(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (C8886x40.f(c8886x40.d)) {
                    EdgeEffect edgeEffectE = c8886x40.e();
                    boolean z3 = r(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zR;
                    if (C8886x40.g(c8886x40.d)) {
                        float fE = C1935Sp1.e(c3935eb.b());
                        EdgeEffect edgeEffectA4 = c8886x40.h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = c8886x40.a();
                            c8886x40.h = edgeEffectA4;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fB3 = i4 >= 31 ? c4754he.b(edgeEffectE) : 0.0f;
                        if (i4 >= 31) {
                            c4754he.c(edgeEffectA4, fB3, fE);
                        } else {
                            edgeEffectA4.onPull(fB3, fE);
                        }
                    }
                    zR = z3;
                }
                if (C8886x40.g(c8886x40.k)) {
                    EdgeEffect edgeEffectA5 = c8886x40.k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = c8886x40.a();
                        c8886x40.k = edgeEffectA5;
                    }
                    r(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (C8886x40.f(c8886x40.g)) {
                    EdgeEffect edgeEffectD = c8886x40.d();
                    boolean z4 = r(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zR;
                    if (C8886x40.g(c8886x40.g)) {
                        float f3 = C1935Sp1.f(c3935eb.b());
                        EdgeEffect edgeEffectA6 = c8886x40.k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = c8886x40.a();
                            c8886x40.k = edgeEffectA6;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float fB4 = i5 >= 31 ? c4754he.b(edgeEffectD) : 0.0f;
                        if (i5 >= 31) {
                            c4754he.c(edgeEffectA6, fB4, f3);
                        } else {
                            edgeEffectA6.onPull(fB4, f3);
                        }
                    }
                    zR = z4;
                }
                if (C8886x40.g(c8886x40.i)) {
                    EdgeEffect edgeEffectA7 = c8886x40.i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = c8886x40.a();
                        c8886x40.i = edgeEffectA7;
                    }
                    r(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                }
                if (C8886x40.f(c8886x40.e)) {
                    EdgeEffect edgeEffectB2 = c8886x40.b();
                    boolean z5 = r(180.0f, edgeEffectB2, recordingCanvasBeginRecording) || zR;
                    if (C8886x40.g(c8886x40.e)) {
                        float fE2 = C1935Sp1.e(c3935eb.b());
                        EdgeEffect edgeEffectA8 = c8886x40.i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = c8886x40.a();
                            c8886x40.i = edgeEffectA8;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 31) {
                            fB = c4754he.b(edgeEffectB2);
                            i = 1;
                        } else {
                            i = 1;
                            fB = 0.0f;
                        }
                        float f4 = i - fE2;
                        if (i6 >= 31) {
                            c4754he.c(edgeEffectA8, fB, f4);
                        } else {
                            edgeEffectA8.onPull(fB, f4);
                        }
                    }
                    zR = z5;
                }
                if (zR) {
                    c3935eb.c();
                }
                float f5 = z2 ? 0.0f : fC2;
                float f6 = z ? 0.0f : fC2;
                EnumC8144uI0 layoutDirection = ji0.getLayoutDirection();
                Q9 q9 = new Q9();
                q9.a = recordingCanvasBeginRecording;
                long jD = c4898iA3.d();
                GY gyV = ji0.O.P.v();
                C4898iA c4898iA4 = ji0.O;
                EnumC8144uI0 enumC8144uI0Z = c4898iA4.P.z();
                InterfaceC3024bA interfaceC3024bAT3 = c4898iA4.P.t();
                long jC = c4898iA4.P.C();
                C7398rW2 c7398rW2 = c4898iA4.P;
                C1091Km0 c1091Km0 = (C1091Km0) c7398rW2.Q;
                c7398rW2.T(ji0);
                c7398rW2.V(layoutDirection);
                c7398rW2.S(q9);
                c7398rW2.W(jD);
                c7398rW2.Q = null;
                q9.o();
                try {
                    ((LW1) ji0.O.P.P).M(f5, f6);
                    try {
                        ji0.b();
                        float f7 = -f5;
                        float f8 = -f6;
                        ((LW1) ji0.O.P.P).M(f7, f8);
                        q9.k();
                        C7398rW2 c7398rW3 = c4898iA4.P;
                        c7398rW3.T(gyV);
                        c7398rW3.V(enumC8144uI0Z);
                        c7398rW3.S(interfaceC3024bAT3);
                        c7398rW3.W(jC);
                        c7398rW3.Q = c1091Km0;
                        t().endRecording();
                        int iSave = canvas4.save();
                        canvas4.translate(f7, f8);
                        canvas4.drawRenderNode(t());
                        canvas4.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((LW1) ji0.O.P.P).M(-f5, -f6);
                        throw th;
                    }
                } catch (Throwable th2) {
                    q9.k();
                    C7398rW2 c7398rW4 = c4898iA4.P;
                    c7398rW4.T(gyV);
                    c7398rW4.V(enumC8144uI0Z);
                    c7398rW4.S(interfaceC3024bAT3);
                    c7398rW4.W(jC);
                    c7398rW4.Q = c1091Km0;
                    throw th2;
                }
        }
    }

    public RenderNode t() {
        RenderNode renderNode = (RenderNode) this.f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeD = AbstractC3257c30.d();
        this.f = renderNodeD;
        return renderNodeD;
    }

    public Y20(C3935eb c3935eb, C8886x40 c8886x40, C0612Fw1 c0612Fw1) {
        this.d = c3935eb;
        this.e = c8886x40;
        this.f = c0612Fw1;
    }
}
