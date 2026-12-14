package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class TL2 extends View {
    public static final YZ b0 = new YZ(3);
    public final View O;
    public final C5164jA P;
    public final C4898iA Q;
    public boolean R;
    public Outline S;
    public boolean T;
    public GY U;
    public EnumC8144uI0 V;
    public InterfaceC0139Bi0 W;
    public C1091Km0 a0;

    public TL2(View view, C5164jA c5164jA, C4898iA c4898iA) {
        super(view.getContext());
        this.O = view;
        this.P = c5164jA;
        this.Q = c4898iA;
        setOutlineProvider(b0);
        this.T = true;
        this.U = AbstractC9137y03.a;
        this.V = EnumC8144uI0.O;
        InterfaceC1195Lm0.a.getClass();
        this.W = C3169bi0.k0;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C5164jA c5164jA = this.P;
        Q9 q9 = c5164jA.a;
        Canvas canvas2 = q9.a;
        q9.a = canvas;
        GY gy = this.U;
        EnumC8144uI0 enumC8144uI0 = this.V;
        long jA = AbstractC4986iW.a(getWidth(), getHeight());
        C1091Km0 c1091Km0 = this.a0;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.W;
        C4898iA c4898iA = this.Q;
        GY gyV = c4898iA.H().v();
        EnumC8144uI0 enumC8144uI0Z = c4898iA.H().z();
        InterfaceC3024bA interfaceC3024bAT = c4898iA.H().t();
        long jC = c4898iA.H().C();
        C1091Km0 c1091Km1 = (C1091Km0) c4898iA.H().Q;
        C7398rW2 c7398rW2H = c4898iA.H();
        c7398rW2H.T(gy);
        c7398rW2H.V(enumC8144uI0);
        c7398rW2H.S(q9);
        c7398rW2H.W(jA);
        c7398rW2H.Q = c1091Km0;
        q9.o();
        try {
            interfaceC0139Bi0.k(c4898iA);
            q9.k();
            C7398rW2 c7398rW2H2 = c4898iA.H();
            c7398rW2H2.T(gyV);
            c7398rW2H2.V(enumC8144uI0Z);
            c7398rW2H2.S(interfaceC3024bAT);
            c7398rW2H2.W(jC);
            c7398rW2H2.Q = c1091Km1;
            c5164jA.a.a = canvas2;
            this.R = false;
        } catch (Throwable th) {
            q9.k();
            C7398rW2 c7398rW2H3 = c4898iA.H();
            c7398rW2H3.T(gyV);
            c7398rW2H3.V(enumC8144uI0Z);
            c7398rW2H3.S(interfaceC3024bAT);
            c7398rW2H3.W(jC);
            c7398rW2H3.Q = c1091Km1;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.T;
    }

    public final C5164jA getCanvasHolder() {
        return this.P;
    }

    public final View getOwnerView() {
        return this.O;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.T;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.R) {
            return;
        }
        this.R = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z) {
        if (this.T != z) {
            this.T = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.R = z;
    }
}
