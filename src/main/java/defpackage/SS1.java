package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class SS1 implements InterfaceC1339Mw1 {
    public final C6608oa O;
    public InterfaceC0555Fi0 P;
    public InterfaceC0035Ai0 Q;
    public boolean R;
    public boolean T;
    public boolean U;
    public C0734Hb V;
    public final EZ Z;
    public int a0;
    public final C3227bw1 S = new C3227bw1();
    public final C6805pI0 W = new C6805pI0(C7884tK0.f0);
    public final C5164jA X = new C5164jA();
    public long Y = BE2.b;

    public SS1(C6608oa c6608oa, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = c6608oa;
        this.P = interfaceC0555Fi0;
        this.Q = interfaceC0035Ai0;
        EZ qs1 = Build.VERSION.SDK_INT >= 29 ? new QS1() : new PS1(c6608oa);
        qs1.J();
        qs1.x(false);
        this.Z = qs1;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void a(QU1 qu1) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        int i = qu1.O | this.a0;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.Y = qu1.b0;
        }
        EZ ez = this.Z;
        boolean zE = ez.E();
        C3227bw1 c3227bw1 = this.S;
        boolean z = false;
        boolean z2 = zE && !(c3227bw1.g ^ true);
        if ((i & 1) != 0) {
            ez.i(qu1.P);
        }
        if ((i & 2) != 0) {
            ez.l(qu1.Q);
        }
        if ((i & 4) != 0) {
            ez.e(qu1.R);
        }
        if ((i & 8) != 0) {
            ez.k(qu1.S);
        }
        if ((i & 16) != 0) {
            ez.g(qu1.T);
        }
        if ((i & 32) != 0) {
            ez.C(qu1.U);
        }
        if ((i & 64) != 0) {
            ez.z(Qh3.n(qu1.V));
        }
        if ((i & 128) != 0) {
            ez.I(Qh3.n(qu1.W));
        }
        if ((i & 1024) != 0) {
            ez.f(qu1.Z);
        }
        if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            ez.p(qu1.X);
        }
        if ((i & 512) != 0) {
            ez.d(qu1.Y);
        }
        if ((i & 2048) != 0) {
            ez.m(qu1.a0);
        }
        if (i2 != 0) {
            ez.w(BE2.b(this.Y) * ez.b());
            ez.B(BE2.c(this.Y) * ez.a());
        }
        boolean z3 = qu1.d0;
        GD0 gd0 = AbstractC5416k63.a;
        boolean z4 = z3 && qu1.c0 != gd0;
        if ((i & 24576) != 0) {
            ez.G(z4);
            ez.x(qu1.d0 && qu1.c0 == gd0);
        }
        if ((131072 & i) != 0) {
            ez.h(qu1.i0);
        }
        if ((32768 & i) != 0) {
            ez.H(qu1.e0);
        }
        boolean zC = this.S.c(qu1.j0, qu1.R, z4, qu1.U, qu1.f0);
        if (c3227bw1.f) {
            ez.o(c3227bw1.b());
        }
        if (z4 && !(!c3227bw1.g)) {
            z = true;
        }
        C6608oa c6608oa = this.O;
        if (z2 == z && (!z || !zC)) {
            MW2.a.a(c6608oa);
        } else if (!this.R && !this.T) {
            c6608oa.invalidate();
            m(true);
        }
        if (!this.U && ez.L() > 0.0f && (interfaceC0035Ai0 = this.Q) != null) {
            interfaceC0035Ai0.a();
        }
        if ((i & 7963) != 0) {
            this.W.c();
        }
        this.a0 = qu1.O;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final long b(long j, boolean z) {
        EZ ez = this.Z;
        C6805pI0 c6805pI0 = this.W;
        if (!z) {
            return C7672sY0.b(j, c6805pI0.b(ez));
        }
        float[] fArrA = c6805pI0.a(ez);
        if (fArrA != null) {
            return C7672sY0.b(j, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void c(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float fB = BE2.b(this.Y) * i;
        EZ ez = this.Z;
        ez.w(fB);
        ez.B(BE2.c(this.Y) * i2);
        if (ez.y(ez.v(), ez.u(), ez.v() + i, ez.u() + i2)) {
            ez.o(this.S.b());
            if (!this.R && !this.T) {
                this.O.invalidate();
                m(true);
            }
            this.W.c();
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void d(float[] fArr) {
        C7672sY0.g(fArr, this.W.b(this.Z));
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void e(C3981ek1 c3981ek1, boolean z) {
        EZ ez = this.Z;
        C6805pI0 c6805pI0 = this.W;
        if (!z) {
            C7672sY0.c(c6805pI0.b(ez), c3981ek1);
            return;
        }
        float[] fArrA = c6805pI0.a(ez);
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
        m(false);
        this.T = false;
        this.U = false;
        int i = BE2.c;
        this.Y = BE2.b;
        this.P = interfaceC0555Fi0;
        this.Q = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void g(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        Canvas canvas = R9.a;
        Canvas canvas2 = ((Q9) interfaceC3024bA).a;
        boolean zIsHardwareAccelerated = canvas2.isHardwareAccelerated();
        EZ ez = this.Z;
        if (zIsHardwareAccelerated) {
            k();
            boolean z = ez.L() > 0.0f;
            this.U = z;
            if (z) {
                interfaceC3024bA.u();
            }
            ez.t(canvas2);
            if (this.U) {
                interfaceC3024bA.q();
                return;
            }
            return;
        }
        float fV = ez.v();
        float fU = ez.u();
        float fD = ez.D();
        float fR = ez.r();
        if (ez.c() < 1.0f) {
            C0734Hb c0734HbA = this.V;
            if (c0734HbA == null) {
                c0734HbA = AbstractC5808la3.a();
                this.V = c0734HbA;
            }
            c0734HbA.g(ez.c());
            canvas2.saveLayer(fV, fU, fD, fR, (Paint) c0734HbA.b);
        } else {
            interfaceC3024bA.o();
        }
        interfaceC3024bA.f(fV, fU);
        interfaceC3024bA.t(this.W.b(ez));
        if (ez.E() || ez.s()) {
            this.S.a(interfaceC3024bA);
        }
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.P;
        if (interfaceC0555Fi0 != null) {
            interfaceC0555Fi0.j(interfaceC3024bA, null);
        }
        interfaceC3024bA.k();
        m(false);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void h(float[] fArr) {
        float[] fArrA = this.W.a(this.Z);
        if (fArrA != null) {
            C7672sY0.g(fArr, fArrA);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void i() {
        EZ ez = this.Z;
        if (ez.n()) {
            ez.j();
        }
        this.P = null;
        this.Q = null;
        this.T = true;
        m(false);
        C6608oa c6608oa = this.O;
        c6608oa.q0 = true;
        c6608oa.A(this);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void invalidate() {
        if (this.R || this.T) {
            return;
        }
        this.O.invalidate();
        m(true);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void j(long j) {
        EZ ez = this.Z;
        int iV = ez.v();
        int iU = ez.u();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (iV == i && iU == i2) {
            return;
        }
        if (iV != i) {
            ez.q(i - iV);
        }
        if (iU != i2) {
            ez.F(i2 - iU);
        }
        MW2.a.a(this.O);
        this.W.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // defpackage.InterfaceC1339Mw1
    public final void k() {
        InterfaceC0620Fy1 interfaceC0620Fy1;
        boolean z = this.R;
        EZ ez = this.Z;
        if (z || !ez.n()) {
            if (ez.E()) {
                C3227bw1 c3227bw1 = this.S;
                if (!c3227bw1.g) {
                    interfaceC0620Fy1 = null;
                } else {
                    c3227bw1.d();
                    interfaceC0620Fy1 = c3227bw1.e;
                }
            } else {
                interfaceC0620Fy1 = null;
            }
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.P;
            if (interfaceC0555Fi0 != null) {
                ez.A(this.X, interfaceC0620Fy1, new C8072u20(interfaceC0555Fi0, 1));
            }
            m(false);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final boolean l(long j) {
        AbstractC2959aw1 abstractC2959aw1;
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        EZ ez = this.Z;
        if (ez.s()) {
            return 0.0f <= fE && fE < ((float) ez.b()) && 0.0f <= f && f < ((float) ez.a());
        }
        if (!ez.E()) {
            return true;
        }
        C3227bw1 c3227bw1 = this.S;
        if (c3227bw1.m && (abstractC2959aw1 = c3227bw1.c) != null) {
            return AbstractC5848li3.k(abstractC2959aw1, C1935Sp1.e(j), C1935Sp1.f(j), null, null);
        }
        return true;
    }

    public final void m(boolean z) {
        if (z != this.R) {
            this.R = z;
            this.O.r(this, z);
        }
    }
}
