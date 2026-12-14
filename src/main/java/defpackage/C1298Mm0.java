package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: Mm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1298Mm0 implements InterfaceC1339Mw1 {
    public C1091Km0 O;
    public final InterfaceC0987Jm0 P;
    public final C6608oa Q;
    public InterfaceC0555Fi0 R;
    public InterfaceC0035Ai0 S;
    public boolean U;
    public float[] W;
    public boolean X;
    public int b0;
    public AbstractC2959aw1 d0;
    public C1461Ob e0;
    public C0734Hb f0;
    public boolean g0;
    public long T = Mf3.a(Reader.READ_DONE, Reader.READ_DONE);
    public final float[] V = C7672sY0.a();
    public GY Y = Y03.a();
    public EnumC8144uI0 Z = EnumC8144uI0.O;
    public final C4898iA a0 = new C4898iA();
    public long c0 = BE2.b;
    public final I h0 = new I(this, 29);

    public C1298Mm0(C1091Km0 c1091Km0, InterfaceC0987Jm0 interfaceC0987Jm0, C6608oa c6608oa, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = c1091Km0;
        this.P = interfaceC0987Jm0;
        this.Q = c6608oa;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void a(QU1 qu1) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        int i;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i2 = qu1.O | this.b0;
        this.Z = qu1.h0;
        this.Y = qu1.g0;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.c0 = qu1.b0;
        }
        if ((i2 & 1) != 0) {
            C1091Km0 c1091Km0 = this.O;
            float f = qu1.P;
            InterfaceC1195Lm0 interfaceC1195Lm0 = c1091Km0.a;
            if (interfaceC1195Lm0.b() != f) {
                interfaceC1195Lm0.i(f);
            }
        }
        if ((i2 & 2) != 0) {
            C1091Km0 c1091Km1 = this.O;
            float f2 = qu1.Q;
            InterfaceC1195Lm0 interfaceC1195Lm1 = c1091Km1.a;
            if (interfaceC1195Lm1.I() != f2) {
                interfaceC1195Lm1.l(f2);
            }
        }
        if ((i2 & 4) != 0) {
            this.O.f(qu1.R);
        }
        if ((i2 & 8) != 0) {
            C1091Km0 c1091Km2 = this.O;
            float f3 = qu1.S;
            InterfaceC1195Lm0 interfaceC1195Lm2 = c1091Km2.a;
            if (interfaceC1195Lm2.x() != f3) {
                interfaceC1195Lm2.k(f3);
            }
        }
        if ((i2 & 16) != 0) {
            C1091Km0 c1091Km3 = this.O;
            float f4 = qu1.T;
            InterfaceC1195Lm0 interfaceC1195Lm3 = c1091Km3.a;
            if (interfaceC1195Lm3.r() != f4) {
                interfaceC1195Lm3.g(f4);
            }
        }
        boolean z = false;
        if ((i2 & 32) != 0) {
            C1091Km0 c1091Km4 = this.O;
            float f5 = qu1.U;
            InterfaceC1195Lm0 interfaceC1195Lm4 = c1091Km4.a;
            if (interfaceC1195Lm4.H() != f5) {
                interfaceC1195Lm4.q(f5);
                interfaceC1195Lm4.A(interfaceC1195Lm4.a() || f5 > 0.0f);
                c1091Km4.f = true;
                c1091Km4.a();
            }
            if (qu1.U > 0.0f && !this.g0 && (interfaceC0035Ai1 = this.S) != null) {
                interfaceC0035Ai1.a();
            }
        }
        if ((i2 & 64) != 0) {
            C1091Km0 c1091Km5 = this.O;
            long j = qu1.V;
            InterfaceC1195Lm0 interfaceC1195Lm5 = c1091Km5.a;
            if (!C8427vM.c(j, interfaceC1195Lm5.M())) {
                interfaceC1195Lm5.u(j);
            }
        }
        if ((i2 & 128) != 0) {
            C1091Km0 c1091Km6 = this.O;
            long j2 = qu1.W;
            InterfaceC1195Lm0 interfaceC1195Lm6 = c1091Km6.a;
            if (!C8427vM.c(j2, interfaceC1195Lm6.t())) {
                interfaceC1195Lm6.E(j2);
            }
        }
        if ((i2 & 1024) != 0) {
            C1091Km0 c1091Km7 = this.O;
            float f6 = qu1.Z;
            InterfaceC1195Lm0 interfaceC1195Lm7 = c1091Km7.a;
            if (interfaceC1195Lm7.J() != f6) {
                interfaceC1195Lm7.f(f6);
            }
        }
        if ((i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            C1091Km0 c1091Km8 = this.O;
            float f7 = qu1.X;
            InterfaceC1195Lm0 interfaceC1195Lm8 = c1091Km8.a;
            if (interfaceC1195Lm8.C() != f7) {
                interfaceC1195Lm8.p(f7);
            }
        }
        if ((i2 & 512) != 0) {
            C1091Km0 c1091Km9 = this.O;
            float f8 = qu1.Y;
            InterfaceC1195Lm0 interfaceC1195Lm9 = c1091Km9.a;
            if (interfaceC1195Lm9.G() != f8) {
                interfaceC1195Lm9.d(f8);
            }
        }
        if ((i2 & 2048) != 0) {
            C1091Km0 c1091Km10 = this.O;
            float f9 = qu1.a0;
            InterfaceC1195Lm0 interfaceC1195Lm10 = c1091Km10.a;
            if (interfaceC1195Lm10.v() != f9) {
                interfaceC1195Lm10.m(f9);
            }
        }
        if (i3 != 0) {
            if (BE2.a(this.c0, BE2.b)) {
                C1091Km0 c1091Km11 = this.O;
                if (!C1935Sp1.c(c1091Km11.t, 9205357640488583168L)) {
                    c1091Km11.t = 9205357640488583168L;
                    c1091Km11.a.L(9205357640488583168L);
                }
            } else {
                C1091Km0 c1091Km12 = this.O;
                long jA = R73.a(BE2.b(this.c0) * ((int) (this.T >> 32)), BE2.c(this.c0) * ((int) (this.T & 4294967295L)));
                if (!C1935Sp1.c(c1091Km12.t, jA)) {
                    c1091Km12.t = jA;
                    c1091Km12.a.L(jA);
                }
            }
        }
        if ((i2 & 16384) != 0) {
            C1091Km0 c1091Km13 = this.O;
            boolean z2 = qu1.d0;
            InterfaceC1195Lm0 interfaceC1195Lm11 = c1091Km13.a;
            if (interfaceC1195Lm11.a() != z2) {
                interfaceC1195Lm11.A(z2);
                c1091Km13.f = true;
                c1091Km13.a();
            }
        }
        if ((131072 & i2) != 0) {
            C1091Km0 c1091Km14 = this.O;
            NS1 ns1 = qu1.i0;
            InterfaceC1195Lm0 interfaceC1195Lm12 = c1091Km14.a;
            if (!AbstractC2894ag3.b(interfaceC1195Lm12.s(), ns1)) {
                interfaceC1195Lm12.h(ns1);
            }
        }
        if ((32768 & i2) != 0) {
            C1091Km0 c1091Km15 = this.O;
            int i4 = qu1.e0;
            if (AbstractC3707di3.c(i4, 0)) {
                i = 0;
            } else if (AbstractC3707di3.c(i4, 1)) {
                i = 1;
            } else {
                i = 2;
                if (!AbstractC3707di3.c(i4, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            InterfaceC1195Lm0 interfaceC1195Lm13 = c1091Km15.a;
            if (!AbstractC3439ci3.c(interfaceC1195Lm13.B(), i)) {
                interfaceC1195Lm13.D(i);
            }
        }
        if (!AbstractC2894ag3.b(this.d0, qu1.j0)) {
            AbstractC2959aw1 abstractC2959aw1 = qu1.j0;
            this.d0 = abstractC2959aw1;
            if (abstractC2959aw1 != null) {
                C1091Km0 c1091Km16 = this.O;
                if (abstractC2959aw1 instanceof C2583Yv1) {
                    C6298nP1 c6298nP1 = ((C2583Yv1) abstractC2959aw1).a;
                    c1091Km16.g(0.0f, R73.a(c6298nP1.a, c6298nP1.b), AbstractC4986iW.a(c6298nP1.g(), c6298nP1.d()));
                } else if (abstractC2959aw1 instanceof C2479Xv1) {
                    c1091Km16.j = null;
                    c1091Km16.h = 9205357640488583168L;
                    c1091Km16.g = 0L;
                    c1091Km16.i = 0.0f;
                    c1091Km16.f = true;
                    c1091Km16.m = false;
                    c1091Km16.k = ((C2479Xv1) abstractC2959aw1).a;
                    c1091Km16.a();
                } else if (abstractC2959aw1 instanceof C2687Zv1) {
                    C2687Zv1 c2687Zv1 = (C2687Zv1) abstractC2959aw1;
                    C1461Ob c1461Ob = c2687Zv1.b;
                    if (c1461Ob != null) {
                        c1091Km16.j = null;
                        c1091Km16.h = 9205357640488583168L;
                        c1091Km16.g = 0L;
                        c1091Km16.i = 0.0f;
                        c1091Km16.f = true;
                        c1091Km16.m = false;
                        c1091Km16.k = c1461Ob;
                        c1091Km16.a();
                    } else {
                        PW1 pw1 = c2687Zv1.a;
                        c1091Km16.g(LU.b(pw1.h), R73.a(pw1.a, pw1.b), AbstractC4986iW.a(pw1.b(), pw1.a()));
                    }
                }
                if ((abstractC2959aw1 instanceof C2479Xv1) && Build.VERSION.SDK_INT < 33 && (interfaceC0035Ai0 = this.S) != null) {
                    interfaceC0035Ai0.a();
                }
            }
            z = true;
        }
        this.b0 = qu1.O;
        if (i2 != 0 || z) {
            MW2.a.a(this.Q);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final long b(long j, boolean z) {
        if (!z) {
            return C7672sY0.b(j, n());
        }
        float[] fArrM = m();
        if (fArrM != null) {
            return C7672sY0.b(j, fArrM);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void c(long j) {
        if (C3568dC0.a(j, this.T)) {
            return;
        }
        this.T = j;
        if (this.X || this.U) {
            return;
        }
        C6608oa c6608oa = this.Q;
        c6608oa.invalidate();
        if (true != this.X) {
            this.X = true;
            c6608oa.r(this, true);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void d(float[] fArr) {
        C7672sY0.g(fArr, n());
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void e(C3981ek1 c3981ek1, boolean z) {
        if (!z) {
            C7672sY0.c(n(), c3981ek1);
            return;
        }
        float[] fArrM = m();
        if (fArrM != null) {
            C7672sY0.c(fArrM, c3981ek1);
            return;
        }
        c3981ek1.b = 0.0f;
        c3981ek1.c = 0.0f;
        c3981ek1.d = 0.0f;
        c3981ek1.e = 0.0f;
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void f(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        InterfaceC0987Jm0 interfaceC0987Jm0 = this.P;
        if (interfaceC0987Jm0 == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle".toString());
        }
        if (!this.O.q) {
            throw new IllegalArgumentException("layer should have been released before reuse".toString());
        }
        this.O = interfaceC0987Jm0.b();
        this.U = false;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC0035Ai0;
        int i = BE2.c;
        this.c0 = BE2.b;
        this.g0 = false;
        this.T = Mf3.a(Reader.READ_DONE, Reader.READ_DONE);
        this.d0 = null;
        this.b0 = 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.InterfaceC1339Mw1
    public final void g(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        int i;
        boolean z;
        Canvas canvas = R9.a;
        Canvas canvas2 = ((Q9) interfaceC3024bA).a;
        if (!canvas2.isHardwareAccelerated()) {
            C1091Km0 c1091Km1 = this.O;
            long j = c1091Km1.r;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            long j2 = this.T;
            float f3 = f + ((int) (j2 >> 32));
            float f4 = f2 + ((int) (4294967295L & j2));
            if (c1091Km1.a.c() < 1.0f) {
                C0734Hb c0734HbA = this.f0;
                if (c0734HbA == null) {
                    c0734HbA = AbstractC5808la3.a();
                    this.f0 = c0734HbA;
                }
                c0734HbA.g(this.O.a.c());
                canvas2.saveLayer(f, f2, f3, f4, (Paint) c0734HbA.b);
            } else {
                interfaceC3024bA.o();
            }
            interfaceC3024bA.f(f, f2);
            interfaceC3024bA.t(n());
            if (this.O.a.a() && this.O.a.a()) {
                AbstractC2959aw1 abstractC2959aw1C = this.O.c();
                if (abstractC2959aw1C instanceof C2583Yv1) {
                    InterfaceC3024bA.n(interfaceC3024bA, ((C2583Yv1) abstractC2959aw1C).a);
                } else if (abstractC2959aw1C instanceof C2687Zv1) {
                    C1461Ob c1461ObA = this.e0;
                    if (c1461ObA == null) {
                        c1461ObA = AbstractC7148qa3.a();
                        this.e0 = c1461ObA;
                    }
                    c1461ObA.k();
                    InterfaceC0620Fy1.c(c1461ObA, ((C2687Zv1) abstractC2959aw1C).a);
                    interfaceC3024bA.d(c1461ObA, 1);
                } else if (abstractC2959aw1C instanceof C2479Xv1) {
                    interfaceC3024bA.d(((C2479Xv1) abstractC2959aw1C).a, 1);
                }
            }
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.R;
            if (interfaceC0555Fi0 != null) {
                interfaceC0555Fi0.j(interfaceC3024bA, null);
            }
            interfaceC3024bA.k();
            return;
        }
        k();
        this.g0 = this.O.a.H() > 0.0f;
        C4898iA c4898iA = this.a0;
        C7398rW2 c7398rW2 = c4898iA.P;
        c7398rW2.S(interfaceC3024bA);
        c7398rW2.Q = c1091Km0;
        C1091Km0 c1091Km2 = this.O;
        InterfaceC3024bA interfaceC3024bAT = c4898iA.H().t();
        C1091Km0 c1091Km3 = (C1091Km0) c4898iA.H().Q;
        if (c1091Km2.q) {
            return;
        }
        InterfaceC1195Lm0 interfaceC1195Lm0 = c1091Km2.a;
        if (!interfaceC1195Lm0.n()) {
            try {
                c1091Km2.e();
            } catch (Throwable unused) {
            }
        }
        c1091Km2.a();
        boolean z2 = interfaceC1195Lm0.H() > 0.0f;
        if (z2) {
            interfaceC3024bAT.u();
        }
        Canvas canvas3 = R9.a;
        Canvas canvas4 = ((Q9) interfaceC3024bAT).a;
        boolean z3 = !canvas4.isHardwareAccelerated();
        if (z3) {
            canvas4.save();
            long j3 = c1091Km2.r;
            float f5 = (int) (j3 >> 32);
            float f6 = (int) (j3 & 4294967295L);
            long j4 = c1091Km2.s;
            float f7 = f5 + ((int) (j4 >> 32));
            float f8 = f6 + ((int) (4294967295L & j4));
            float fC = interfaceC1195Lm0.c();
            int iK = interfaceC1195Lm0.K();
            if (fC < 1.0f || !We3.h(iK, 3) || AbstractC3439ci3.c(interfaceC1195Lm0.B(), 1)) {
                C0734Hb c0734HbA2 = c1091Km2.n;
                if (c0734HbA2 == null) {
                    c0734HbA2 = AbstractC5808la3.a();
                    c1091Km2.n = c0734HbA2;
                }
                c0734HbA2.g(fC);
                c0734HbA2.h(iK);
                c0734HbA2.j(null);
                canvas4.saveLayer(f5, f6, f7, f8, (Paint) c0734HbA2.b);
            } else {
                canvas4.save();
            }
            canvas4.translate(f5, f6);
            canvas4.concat(interfaceC1195Lm0.F());
        }
        boolean z4 = c1091Km2.m || (z3 && interfaceC1195Lm0.a());
        if (z4) {
            interfaceC3024bAT.o();
            AbstractC2959aw1 abstractC2959aw1C2 = c1091Km2.c();
            if (abstractC2959aw1C2 instanceof C2583Yv1) {
                InterfaceC3024bA.n(interfaceC3024bAT, abstractC2959aw1C2.a());
            } else if (abstractC2959aw1C2 instanceof C2687Zv1) {
                C1461Ob c1461ObA2 = c1091Km2.l;
                if (c1461ObA2 != null) {
                    c1461ObA2.a.rewind();
                } else {
                    c1461ObA2 = AbstractC7148qa3.a();
                    c1091Km2.l = c1461ObA2;
                }
                InterfaceC0620Fy1.c(c1461ObA2, ((C2687Zv1) abstractC2959aw1C2).a);
                interfaceC3024bAT.d(c1461ObA2, 1);
            } else if (abstractC2959aw1C2 instanceof C2479Xv1) {
                interfaceC3024bAT.d(((C2479Xv1) abstractC2959aw1C2).a, 1);
            }
        }
        if (c1091Km3 != 0) {
            TR tr = c1091Km3.p;
            if (!tr.a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            C5319jk1 c5319jk1 = (C5319jk1) tr.d;
            if (c5319jk1 != null) {
                c5319jk1.a(c1091Km2);
            } else if (((C1091Km0) tr.b) != null) {
                int i2 = DY1.a;
                C5319jk1 c5319jk2 = new C5319jk1();
                c5319jk2.a((C1091Km0) tr.b);
                c5319jk2.a(c1091Km2);
                tr.d = c5319jk2;
                tr.b = null;
            } else {
                tr.b = c1091Km2;
            }
            C5319jk1 c5319jk3 = (C5319jk1) tr.e;
            if (c5319jk3 != null) {
                boolean zJ = c5319jk3.j(c1091Km2);
                i = 1;
                z = !zJ;
            } else {
                i = 1;
                if (((C1091Km0) tr.c) != c1091Km2) {
                    z = true;
                } else {
                    tr.c = null;
                    z = false;
                }
            }
            if (z) {
                c1091Km2.o += i;
            }
        }
        interfaceC1195Lm0.z(interfaceC3024bAT);
        if (z4) {
            interfaceC3024bAT.k();
        }
        if (z2) {
            interfaceC3024bAT.q();
        }
        if (z3) {
            canvas4.restore();
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void h(float[] fArr) {
        float[] fArrM = m();
        if (fArrM != null) {
            C7672sY0.g(fArr, fArrM);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void i() {
        this.R = null;
        this.S = null;
        this.U = true;
        boolean z = this.X;
        C6608oa c6608oa = this.Q;
        if (z) {
            this.X = false;
            c6608oa.r(this, false);
        }
        InterfaceC0987Jm0 interfaceC0987Jm0 = this.P;
        if (interfaceC0987Jm0 != null) {
            interfaceC0987Jm0.a(this.O);
            c6608oa.A(this);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void invalidate() {
        if (this.X || this.U) {
            return;
        }
        C6608oa c6608oa = this.Q;
        c6608oa.invalidate();
        if (true != this.X) {
            this.X = true;
            c6608oa.r(this, true);
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void j(long j) {
        C1091Km0 c1091Km0 = this.O;
        if (!WB0.a(c1091Km0.r, j)) {
            c1091Km0.r = j;
            c1091Km0.a.w(c1091Km0.s, (int) (j >> 32), (int) (j & 4294967295L));
        }
        MW2.a.a(this.Q);
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final void k() {
        if (this.X) {
            if (!BE2.a(this.c0, BE2.b) && !C3568dC0.a(this.O.s, this.T)) {
                C1091Km0 c1091Km0 = this.O;
                long jA = R73.a(BE2.b(this.c0) * ((int) (this.T >> 32)), BE2.c(this.c0) * ((int) (this.T & 4294967295L)));
                if (!C1935Sp1.c(c1091Km0.t, jA)) {
                    c1091Km0.t = jA;
                    c1091Km0.a.L(jA);
                }
            }
            C1091Km0 c1091Km1 = this.O;
            GY gy = this.Y;
            EnumC8144uI0 enumC8144uI0 = this.Z;
            long j = this.T;
            boolean zA = C3568dC0.a(c1091Km1.s, j);
            InterfaceC1195Lm0 interfaceC1195Lm0 = c1091Km1.a;
            if (!zA) {
                c1091Km1.s = j;
                long j2 = c1091Km1.r;
                interfaceC1195Lm0.w(j, (int) (j2 >> 32), (int) (4294967295L & j2));
                if (c1091Km1.h == 9205357640488583168L) {
                    c1091Km1.f = true;
                    c1091Km1.a();
                }
            }
            c1091Km1.b = gy;
            c1091Km1.c = enumC8144uI0;
            c1091Km1.d = this.h0;
            interfaceC1195Lm0.getClass();
            c1091Km1.e();
            if (this.X) {
                this.X = false;
                this.Q.r(this, false);
            }
        }
    }

    @Override // defpackage.InterfaceC1339Mw1
    public final boolean l(long j) {
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        if (this.O.a.a()) {
            return AbstractC5848li3.k(this.O.c(), fE, f, null, null);
        }
        return true;
    }

    public final float[] m() {
        float[] fArrN = n();
        float[] fArrA = this.W;
        if (fArrA == null) {
            fArrA = C7672sY0.a();
            this.W = fArrA;
        }
        if (AbstractC6374ng3.c(fArrN, fArrA)) {
            return fArrA;
        }
        return null;
    }

    public final float[] n() {
        C1091Km0 c1091Km0 = this.O;
        long jH = R73.h(c1091Km0.t) ? AbstractC4986iW.h(Mf3.d(this.T)) : c1091Km0.t;
        float[] fArr = this.V;
        C7672sY0.d(fArr);
        float[] fArrA = C7672sY0.a();
        C7672sY0.h(-C1935Sp1.e(jH), -C1935Sp1.f(jH), 0.0f, fArrA);
        C7672sY0.g(fArr, fArrA);
        float[] fArrA2 = C7672sY0.a();
        InterfaceC1195Lm0 interfaceC1195Lm0 = c1091Km0.a;
        C7672sY0.h(interfaceC1195Lm0.x(), interfaceC1195Lm0.r(), 0.0f, fArrA2);
        double dC = (((double) interfaceC1195Lm0.C()) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(dC);
        float fSin = (float) Math.sin(dC);
        float f = fArrA2[1];
        float f2 = fArrA2[2];
        float f3 = fArrA2[5];
        float f4 = fArrA2[6];
        float f5 = fArrA2[9];
        float f6 = fArrA2[10];
        float f7 = fArrA2[13];
        float f8 = fArrA2[14];
        fArrA2[1] = (f * fCos) - (f2 * fSin);
        fArrA2[2] = (f2 * fCos) + (f * fSin);
        fArrA2[5] = (f3 * fCos) - (f4 * fSin);
        fArrA2[6] = (f4 * fCos) + (f3 * fSin);
        fArrA2[9] = (f5 * fCos) - (f6 * fSin);
        fArrA2[10] = (f6 * fCos) + (f5 * fSin);
        fArrA2[13] = (f7 * fCos) - (f8 * fSin);
        fArrA2[14] = (f8 * fCos) + (f7 * fSin);
        double dG = (((double) interfaceC1195Lm0.G()) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(dG);
        float fSin2 = (float) Math.sin(dG);
        float f9 = fArrA2[0];
        float f10 = fArrA2[2];
        float f11 = fArrA2[4];
        float f12 = fArrA2[6];
        float f13 = (f12 * fSin2) + (f11 * fCos2);
        float f14 = (f12 * fCos2) + ((-f11) * fSin2);
        float f15 = fArrA2[8];
        float f16 = fArrA2[10];
        float f17 = fArrA2[12];
        float f18 = fArrA2[14];
        fArrA2[0] = (f10 * fSin2) + (f9 * fCos2);
        fArrA2[2] = (f10 * fCos2) + ((-f9) * fSin2);
        fArrA2[4] = f13;
        fArrA2[6] = f14;
        fArrA2[8] = (f16 * fSin2) + (f15 * fCos2);
        fArrA2[10] = (f16 * fCos2) + ((-f15) * fSin2);
        fArrA2[12] = (f18 * fSin2) + (f17 * fCos2);
        fArrA2[14] = (f18 * fCos2) + ((-f17) * fSin2);
        C7672sY0.e(fArrA2, interfaceC1195Lm0.J());
        C7672sY0.f(interfaceC1195Lm0.b(), interfaceC1195Lm0.I(), 1.0f, fArrA2);
        C7672sY0.g(fArr, fArrA2);
        float[] fArrA3 = C7672sY0.a();
        C7672sY0.h(C1935Sp1.e(jH), C1935Sp1.f(jH), 0.0f, fArrA3);
        C7672sY0.g(fArr, fArrA3);
        return fArr;
    }
}
