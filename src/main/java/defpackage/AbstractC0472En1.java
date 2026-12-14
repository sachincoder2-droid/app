package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: En1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0472En1 extends FR0 implements InterfaceC2299Wc1, InterfaceC7876tI0, InterfaceC2483Xw1 {
    public static final QU1 u0;
    public static final C7073qI0 v0;
    public static final float[] w0;
    public static final C7057qE0 x0;
    public static final C7324rE0 y0;
    public final HI0 Z;
    public boolean a0;
    public AbstractC0472En1 b0;
    public AbstractC0472En1 c0;
    public boolean d0;
    public boolean e0;
    public InterfaceC0139Bi0 f0;
    public GY g0;
    public EnumC8144uI0 h0;
    public InterfaceC2877ad1 j0;
    public LinkedHashMap k0;
    public float m0;
    public C3981ek1 n0;
    public C7073qI0 o0;
    public boolean r0;
    public InterfaceC1339Mw1 s0;
    public C1091Km0 t0;
    public float i0 = 0.8f;
    public long l0 = 0;
    public final K p0 = new K(this, 24);
    public final QA0 q0 = new QA0(this, 20);

    static {
        QU1 qu1 = new QU1();
        qu1.P = 1.0f;
        qu1.Q = 1.0f;
        qu1.R = 1.0f;
        long j = AbstractC1402Nm0.a;
        qu1.V = j;
        qu1.W = j;
        qu1.a0 = 8.0f;
        qu1.b0 = BE2.b;
        qu1.c0 = AbstractC5416k63.a;
        qu1.e0 = 0;
        qu1.f0 = 9205357640488583168L;
        qu1.g0 = Y03.a();
        qu1.h0 = EnumC8144uI0.O;
        u0 = qu1;
        v0 = new C7073qI0();
        w0 = C7672sY0.a();
        x0 = new C7057qE0(5);
        y0 = new C7324rE0();
    }

    public AbstractC0472En1(HI0 hi0) {
        this.Z = hi0;
        this.g0 = hi0.f0;
        this.h0 = hi0.g0;
    }

    public static AbstractC0472En1 r1(InterfaceC7876tI0 interfaceC7876tI0) {
        AbstractC0472En1 abstractC0472En1;
        IR0 ir0 = interfaceC7876tI0 instanceof IR0 ? (IR0) interfaceC7876tI0 : null;
        return (ir0 == null || (abstractC0472En1 = ir0.O.Z) == null) ? (AbstractC0472En1) interfaceC7876tI0 : abstractC0472En1;
    }

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return (this.s0 == null || this.d0 || !this.Z.E()) ? false : true;
    }

    @Override // defpackage.FR0
    public final FR0 E0() {
        return this.b0;
    }

    @Override // defpackage.FR0
    public final InterfaceC7876tI0 F0() {
        return this;
    }

    @Override // defpackage.FR0
    public final boolean G0() {
        return this.j0 != null;
    }

    @Override // defpackage.FR0
    public final HI0 H0() {
        return this.Z;
    }

    @Override // defpackage.FR0
    public final InterfaceC2877ad1 I0() {
        InterfaceC2877ad1 interfaceC2877ad1 = this.j0;
        if (interfaceC2877ad1 != null) {
            return interfaceC2877ad1;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    @Override // defpackage.InterfaceC7876tI0
    public final boolean J() {
        return Z0().a0;
    }

    @Override // defpackage.FR0
    public final FR0 J0() {
        return this.c0;
    }

    @Override // defpackage.FR0
    public final long K0() {
        return this.l0;
    }

    @Override // defpackage.InterfaceC7876tI0
    public final void L(float[] fArr) {
        InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(this.Z);
        u1(r1(Sg3.f(this)), fArr);
        C6608oa c6608oa = (C6608oa) interfaceC1443Nw1A;
        c6608oa.z();
        C7672sY0.g(fArr, c6608oa.D0);
        float fE = C1935Sp1.e(c6608oa.H0);
        float f = C1935Sp1.f(c6608oa.H0);
        float[] fArr2 = c6608oa.C0;
        C7672sY0.d(fArr2);
        C7672sY0.h(fE, f, 0.0f, fArr2);
        AbstractC0834Ia.e(fArr, fArr2);
    }

    @Override // defpackage.FR0
    public final void M0() {
        C1091Km0 c1091Km0 = this.t0;
        if (c1091Km0 != null) {
            m1(this.l0, this.m0, c1091Km0);
        } else {
            p0(this.l0, this.m0, this.f0);
        }
    }

    public final void N0(AbstractC0472En1 abstractC0472En1, C3981ek1 c3981ek1, boolean z) {
        if (abstractC0472En1 == this) {
            return;
        }
        AbstractC0472En1 abstractC0472En2 = this.c0;
        if (abstractC0472En2 != null) {
            abstractC0472En2.N0(abstractC0472En1, c3981ek1, z);
        }
        long j = this.l0;
        float f = (int) (j >> 32);
        c3981ek1.b -= f;
        c3981ek1.d -= f;
        float f2 = (int) (j & 4294967295L);
        c3981ek1.c -= f2;
        c3981ek1.e -= f2;
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            interfaceC1339Mw1.e(c3981ek1, true);
            if (this.e0 && z) {
                long j2 = this.Q;
                c3981ek1.e(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    @Override // defpackage.InterfaceC7876tI0
    public final void O(InterfaceC7876tI0 interfaceC7876tI0, float[] fArr) {
        AbstractC0472En1 abstractC0472En1R1 = r1(interfaceC7876tI0);
        abstractC0472En1R1.i1();
        AbstractC0472En1 abstractC0472En1V0 = V0(abstractC0472En1R1);
        C7672sY0.d(fArr);
        abstractC0472En1R1.u1(abstractC0472En1V0, fArr);
        t1(abstractC0472En1V0, fArr);
    }

    public final long O0(AbstractC0472En1 abstractC0472En1, long j) {
        if (abstractC0472En1 == this) {
            return j;
        }
        AbstractC0472En1 abstractC0472En2 = this.c0;
        return (abstractC0472En2 == null || AbstractC2894ag3.b(abstractC0472En1, abstractC0472En2)) ? W0(j, true) : W0(abstractC0472En2.O0(abstractC0472En1, j), true);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final C6298nP1 P(InterfaceC7876tI0 interfaceC7876tI0, boolean z) {
        if (!Z0().a0) {
            Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!interfaceC7876tI0.J()) {
            Cf3.d("LayoutCoordinates " + interfaceC7876tI0 + " is not attached!");
            throw null;
        }
        AbstractC0472En1 abstractC0472En1R1 = r1(interfaceC7876tI0);
        abstractC0472En1R1.i1();
        AbstractC0472En1 abstractC0472En1V0 = V0(abstractC0472En1R1);
        C3981ek1 c3981ek1 = this.n0;
        if (c3981ek1 == null) {
            c3981ek1 = new C3981ek1();
            c3981ek1.b = 0.0f;
            c3981ek1.c = 0.0f;
            c3981ek1.d = 0.0f;
            c3981ek1.e = 0.0f;
            this.n0 = c3981ek1;
        }
        c3981ek1.b = 0.0f;
        c3981ek1.c = 0.0f;
        c3981ek1.d = (int) (interfaceC7876tI0.S() >> 32);
        c3981ek1.e = (int) (interfaceC7876tI0.S() & 4294967295L);
        while (abstractC0472En1R1 != abstractC0472En1V0) {
            abstractC0472En1R1.o1(c3981ek1, z, false);
            if (c3981ek1.f()) {
                return C6298nP1.e;
            }
            abstractC0472En1R1 = abstractC0472En1R1.c0;
        }
        N0(abstractC0472En1V0, c3981ek1, z);
        return new C6298nP1(c3981ek1.b, c3981ek1.c, c3981ek1.d, c3981ek1.e);
    }

    public final long P0(long j) {
        return AbstractC4986iW.a(Math.max(0.0f, (C2088Ub2.d(j) - m0()) / 2.0f), Math.max(0.0f, (C2088Ub2.b(j) - k0()) / 2.0f));
    }

    public final float Q0(long j, long j2) {
        if (m0() >= C2088Ub2.d(j2) && k0() >= C2088Ub2.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jP0 = P0(j2);
        float fD = C2088Ub2.d(jP0);
        float fB = C2088Ub2.b(jP0);
        float fE = C1935Sp1.e(j);
        float fMax = Math.max(0.0f, fE < 0.0f ? -fE : fE - m0());
        float f = C1935Sp1.f(j);
        long jA = R73.a(fMax, Math.max(0.0f, f < 0.0f ? -f : f - k0()));
        if ((fD <= 0.0f && fB <= 0.0f) || C1935Sp1.e(jA) > fD || C1935Sp1.f(jA) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jA & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void R0(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            interfaceC1339Mw1.g(interfaceC3024bA, c1091Km0);
            return;
        }
        long j = this.l0;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        interfaceC3024bA.f(f, f2);
        T0(interfaceC3024bA, c1091Km0);
        interfaceC3024bA.f(-f, -f2);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long S() {
        return this.Q;
    }

    public final void S0(InterfaceC3024bA interfaceC3024bA, C0734Hb c0734Hb) {
        long j = this.Q;
        interfaceC3024bA.getClass();
        interfaceC3024bA.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, c0734Hb);
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long T(long j) {
        if (!Z0().a0) {
            Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        i1();
        for (AbstractC0472En1 abstractC0472En1 = this; abstractC0472En1 != null; abstractC0472En1 = abstractC0472En1.c0) {
            j = abstractC0472En1.s1(j, true);
        }
        return j;
    }

    public final void T0(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        AbstractC2902ai1 abstractC2902ai1A1 = a1(4);
        if (abstractC2902ai1A1 == null) {
            l1(interfaceC3024bA, c1091Km0);
            return;
        }
        HI0 hi0 = this.Z;
        hi0.getClass();
        JI0 sharedDrawScope = ((C6608oa) KI0.a(hi0)).getSharedDrawScope();
        long jD = Mf3.d(this.Q);
        sharedDrawScope.getClass();
        C8266uk1 c8266uk1 = null;
        while (abstractC2902ai1A1 != null) {
            if (abstractC2902ai1A1 instanceof InterfaceC2722a30) {
                sharedDrawScope.c(interfaceC3024bA, jD, this, (InterfaceC2722a30) abstractC2902ai1A1, c1091Km0);
            } else if ((abstractC2902ai1A1.Q & 4) != 0 && (abstractC2902ai1A1 instanceof AbstractC5260jY)) {
                int i = 0;
                for (AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) abstractC2902ai1A1).c0; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
                    if ((abstractC2902ai1.Q & 4) != 0) {
                        i++;
                        if (i == 1) {
                            abstractC2902ai1A1 = abstractC2902ai1;
                        } else {
                            if (c8266uk1 == null) {
                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (abstractC2902ai1A1 != null) {
                                c8266uk1.c(abstractC2902ai1A1);
                                abstractC2902ai1A1 = null;
                            }
                            c8266uk1.c(abstractC2902ai1);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            abstractC2902ai1A1 = S03.b(c8266uk1);
        }
    }

    public abstract void U0();

    public final AbstractC0472En1 V0(AbstractC0472En1 abstractC0472En1) {
        HI0 hi0S = abstractC0472En1.Z;
        HI0 hi0 = this.Z;
        if (hi0S == hi0) {
            AbstractC2902ai1 abstractC2902ai1Z0 = abstractC0472En1.Z0();
            AbstractC2902ai1 abstractC2902ai1 = Z0().O;
            if (!abstractC2902ai1.a0) {
                Cf3.d("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.S) {
                if ((abstractC2902ai2.Q & 2) != 0 && abstractC2902ai2 == abstractC2902ai1Z0) {
                    return abstractC0472En1;
                }
            }
            return this;
        }
        while (hi0S.Y > hi0.Y) {
            hi0S = hi0S.s();
        }
        HI0 hi0S2 = hi0;
        while (hi0S2.Y > hi0S.Y) {
            hi0S2 = hi0S2.s();
        }
        while (hi0S != hi0S2) {
            hi0S = hi0S.s();
            hi0S2 = hi0S2.s();
            if (hi0S == null || hi0S2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (hi0S2 == hi0) {
            return this;
        }
        return hi0S == abstractC0472En1.Z ? abstractC0472En1 : (IA0) hi0S.k0.c;
    }

    public final long W0(long j, boolean z) {
        if (z || !this.T) {
            long j2 = this.l0;
            j = R73.a(C1935Sp1.e(j) - ((int) (j2 >> 32)), C1935Sp1.f(j) - ((int) (j2 & 4294967295L)));
        }
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        return interfaceC1339Mw1 != null ? interfaceC1339Mw1.b(j, true) : j;
    }

    public abstract HR0 X0();

    public final long Y0() {
        return this.g0.h0(this.Z.h0.g());
    }

    public abstract AbstractC2902ai1 Z0();

    @Override // defpackage.GY
    public final float a() {
        return this.Z.f0.a();
    }

    public final AbstractC2902ai1 a1(int i) {
        boolean zH = AbstractC0576Fn1.h(i);
        AbstractC2902ai1 abstractC2902ai1Z0 = Z0();
        if (!zH && (abstractC2902ai1Z0 = abstractC2902ai1Z0.S) == null) {
            return null;
        }
        for (AbstractC2902ai1 abstractC2902ai1B1 = b1(zH); abstractC2902ai1B1 != null && (abstractC2902ai1B1.R & i) != 0; abstractC2902ai1B1 = abstractC2902ai1B1.T) {
            if ((abstractC2902ai1B1.Q & i) != 0) {
                return abstractC2902ai1B1;
            }
            if (abstractC2902ai1B1 == abstractC2902ai1Z0) {
                return null;
            }
        }
        return null;
    }

    public final AbstractC2902ai1 b1(boolean z) {
        AbstractC2902ai1 abstractC2902ai1Z0;
        C8711wQ c8711wQ = this.Z.k0;
        if (((AbstractC0472En1) c8711wQ.d) == this) {
            return (AbstractC2902ai1) c8711wQ.f;
        }
        if (z) {
            AbstractC0472En1 abstractC0472En1 = this.c0;
            if (abstractC0472En1 != null && (abstractC2902ai1Z0 = abstractC0472En1.Z0()) != null) {
                return abstractC2902ai1Z0.T;
            }
        } else {
            AbstractC0472En1 abstractC0472En2 = this.c0;
            if (abstractC0472En2 != null) {
                return abstractC0472En2.Z0();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ai1] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void c1(AbstractC2902ai1 abstractC2902ai1, InterfaceC0160Bn1 interfaceC0160Bn1, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        if (abstractC2902ai1 == null) {
            e1(interfaceC0160Bn1, j, c2250Vq0, z, z2);
            return;
        }
        c2250Vq0.e(abstractC2902ai1, -1.0f, z2, new C0264Cn1(this, abstractC2902ai1, interfaceC0160Bn1, j, c2250Vq0, z, z2));
        AbstractC0472En1 abstractC0472En1 = abstractC2902ai1.V;
        if (abstractC0472En1 != null) {
            AbstractC2902ai1 abstractC2902ai1B1 = abstractC0472En1.b1(AbstractC0576Fn1.h(16));
            if (abstractC2902ai1B1 != null && abstractC2902ai1B1.a0) {
                AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1B1.O;
                if (!abstractC2902ai2.a0) {
                    Cf3.d("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC2902ai2.R & 16) != 0) {
                    while (abstractC2902ai2 != null) {
                        if ((abstractC2902ai2.Q & 16) != 0) {
                            ?? B = abstractC2902ai2;
                            ?? c8266uk1 = 0;
                            while (B != 0) {
                                if (B instanceof CJ1) {
                                    if (((CJ1) B).c0()) {
                                        return;
                                    }
                                } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai3 != null) {
                                        if ((abstractC2902ai3.Q & 16) != 0) {
                                            i++;
                                            c8266uk1 = c8266uk1;
                                            if (i == 1) {
                                                B = abstractC2902ai3;
                                            } else {
                                                if (c8266uk1 == 0) {
                                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk1.c(B);
                                                    B = 0;
                                                }
                                                c8266uk1.c(abstractC2902ai3);
                                            }
                                        }
                                        abstractC2902ai3 = abstractC2902ai3.T;
                                        B = B;
                                        c8266uk1 = c8266uk1;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = S03.b(c8266uk1);
                            }
                        }
                        abstractC2902ai2 = abstractC2902ai2.T;
                    }
                }
            }
            c2250Vq0.S = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f5, code lost:
    
        if (defpackage.AbstractC5659l13.a(r21.d(), defpackage.AbstractC8765wc3.a(r15, r23)) > 0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d1(defpackage.InterfaceC0160Bn1 r18, long r19, defpackage.C2250Vq0 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC0472En1.d1(Bn1, long, Vq0, boolean, boolean):void");
    }

    public void e1(InterfaceC0160Bn1 interfaceC0160Bn1, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        AbstractC0472En1 abstractC0472En1 = this.b0;
        if (abstractC0472En1 != null) {
            abstractC0472En1.d1(interfaceC0160Bn1, abstractC0472En1.W0(j, true), c2250Vq0, z, z2);
        }
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long f(long j) {
        if (!Z0().a0) {
            Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        InterfaceC7876tI0 interfaceC7876tI0F = Sg3.f(this);
        C6608oa c6608oa = (C6608oa) KI0.a(this.Z);
        c6608oa.z();
        return h1(interfaceC7876tI0F, C1935Sp1.h(C7672sY0.b(j, c6608oa.E0), interfaceC7876tI0F.T(0L)));
    }

    public final void f1() {
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            interfaceC1339Mw1.invalidate();
            return;
        }
        AbstractC0472En1 abstractC0472En1 = this.c0;
        if (abstractC0472En1 != null) {
            abstractC0472En1.f1();
        }
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long g(long j) {
        long jT = T(j);
        C6608oa c6608oa = (C6608oa) KI0.a(this.Z);
        c6608oa.z();
        return C7672sY0.b(jT, c6608oa.D0);
    }

    public final boolean g1() {
        if (this.s0 != null && this.i0 <= 0.0f) {
            return true;
        }
        AbstractC0472En1 abstractC0472En1 = this.c0;
        if (abstractC0472En1 != null) {
            return abstractC0472En1.g1();
        }
        return false;
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.Z.g0;
    }

    public final long h1(InterfaceC7876tI0 interfaceC7876tI0, long j) {
        if (interfaceC7876tI0 instanceof IR0) {
            ((IR0) interfaceC7876tI0).O.Z.i1();
            return ((IR0) interfaceC7876tI0).b(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        AbstractC0472En1 abstractC0472En1R1 = r1(interfaceC7876tI0);
        abstractC0472En1R1.i1();
        AbstractC0472En1 abstractC0472En1V0 = V0(abstractC0472En1R1);
        while (abstractC0472En1R1 != abstractC0472En1V0) {
            j = abstractC0472En1R1.s1(j, true);
            abstractC0472En1R1 = abstractC0472En1R1.c0;
        }
        return O0(abstractC0472En1V0, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // defpackage.AbstractC4380gE1, defpackage.InterfaceC2299Wc1
    public final Object i() {
        HI0 hi0 = this.Z;
        if (!hi0.k0.f(64)) {
            return null;
        }
        Z0();
        Object objJ = null;
        for (AbstractC2902ai1 abstractC2902ai1 = (C2568Yr2) hi0.k0.e; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.S) {
            if ((abstractC2902ai1.Q & 64) != 0) {
                ?? B = abstractC2902ai1;
                ?? c8266uk1 = 0;
                while (B != 0) {
                    if (B instanceof InterfaceC9662zy1) {
                        objJ = ((InterfaceC9662zy1) B).J(hi0.f0, objJ);
                    } else if ((B.Q & 64) != 0 && (B instanceof AbstractC5260jY)) {
                        AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                        int i = 0;
                        B = B;
                        c8266uk1 = c8266uk1;
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 64) != 0) {
                                i++;
                                c8266uk1 = c8266uk1;
                                if (i == 1) {
                                    B = abstractC2902ai2;
                                } else {
                                    if (c8266uk1 == 0) {
                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                    }
                                    if (B != 0) {
                                        c8266uk1.c(B);
                                        B = 0;
                                    }
                                    c8266uk1.c(abstractC2902ai2);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.T;
                            B = B;
                            c8266uk1 = c8266uk1;
                        }
                        if (i == 1) {
                        }
                    }
                    B = S03.b(c8266uk1);
                }
            }
        }
        return objJ;
    }

    public final void i1() {
        OI0 oi0 = this.Z.l0;
        int i = oi0.a.l0.c;
        if (i == 3 || i == 4) {
            if (oi0.r.l0) {
                oi0.e(true);
            } else {
                oi0.d(true);
            }
        }
        if (i == 4) {
            MI0 mi0 = oi0.s;
            if (mi0 == null || !mi0.i0) {
                oi0.f(true);
            } else {
                oi0.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v7, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void j1() {
        AbstractC2902ai1 abstractC2902ai1Z0;
        AbstractC2902ai1 abstractC2902ai1B1 = b1(AbstractC0576Fn1.h(128));
        if (abstractC2902ai1B1 == null || (abstractC2902ai1B1.O.R & 128) == 0) {
            return;
        }
        AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
        InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
        AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
        try {
            boolean zH = AbstractC0576Fn1.h(128);
            if (!zH) {
                abstractC2902ai1Z0 = Z0().S;
                if (abstractC2902ai1Z0 == null) {
                }
            }
            abstractC2902ai1Z0 = Z0();
            for (AbstractC2902ai1 abstractC2902ai1B2 = b1(zH); abstractC2902ai1B2 != null && (abstractC2902ai1B2.R & 128) != 0; abstractC2902ai1B2 = abstractC2902ai1B2.T) {
                if ((abstractC2902ai1B2.Q & 128) != 0) {
                    ?? c8266uk1 = 0;
                    ?? B = abstractC2902ai1B2;
                    while (B != 0) {
                        if (B instanceof InterfaceC7340rI0) {
                            ((InterfaceC7340rI0) B).t(this.Q);
                        } else if ((B.Q & 128) != 0 && (B instanceof AbstractC5260jY)) {
                            AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B).c0;
                            int i = 0;
                            B = B;
                            c8266uk1 = c8266uk1;
                            while (abstractC2902ai1 != null) {
                                if ((abstractC2902ai1.Q & 128) != 0) {
                                    i++;
                                    c8266uk1 = c8266uk1;
                                    if (i == 1) {
                                        B = abstractC2902ai1;
                                    } else {
                                        if (c8266uk1 == 0) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (B != 0) {
                                            c8266uk1.c(B);
                                            B = 0;
                                        }
                                        c8266uk1.c(abstractC2902ai1);
                                    }
                                }
                                abstractC2902ai1 = abstractC2902ai1.T;
                                B = B;
                                c8266uk1 = c8266uk1;
                            }
                            if (i == 1) {
                            }
                        }
                        B = S03.b(c8266uk1);
                    }
                }
                if (abstractC2902ai1B2 != abstractC2902ai1Z0) {
                }
            }
        } finally {
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void k1() {
        boolean zH = AbstractC0576Fn1.h(128);
        AbstractC2902ai1 abstractC2902ai1Z0 = Z0();
        if (!zH && (abstractC2902ai1Z0 = abstractC2902ai1Z0.S) == null) {
            return;
        }
        for (AbstractC2902ai1 abstractC2902ai1B1 = b1(zH); abstractC2902ai1B1 != null && (abstractC2902ai1B1.R & 128) != 0; abstractC2902ai1B1 = abstractC2902ai1B1.T) {
            if ((abstractC2902ai1B1.Q & 128) != 0) {
                ?? B = abstractC2902ai1B1;
                ?? c8266uk1 = 0;
                while (B != 0) {
                    if (B instanceof InterfaceC7340rI0) {
                        ((InterfaceC7340rI0) B).r(this);
                    } else if ((B.Q & 128) != 0 && (B instanceof AbstractC5260jY)) {
                        AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B).c0;
                        int i = 0;
                        B = B;
                        c8266uk1 = c8266uk1;
                        while (abstractC2902ai1 != null) {
                            if ((abstractC2902ai1.Q & 128) != 0) {
                                i++;
                                c8266uk1 = c8266uk1;
                                if (i == 1) {
                                    B = abstractC2902ai1;
                                } else {
                                    if (c8266uk1 == 0) {
                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                    }
                                    if (B != 0) {
                                        c8266uk1.c(B);
                                        B = 0;
                                    }
                                    c8266uk1.c(abstractC2902ai1);
                                }
                            }
                            abstractC2902ai1 = abstractC2902ai1.T;
                            B = B;
                            c8266uk1 = c8266uk1;
                        }
                        if (i == 1) {
                        }
                    }
                    B = S03.b(c8266uk1);
                }
            }
            if (abstractC2902ai1B1 == abstractC2902ai1Z0) {
                return;
            }
        }
    }

    @Override // defpackage.InterfaceC7876tI0
    public final InterfaceC7876tI0 l() {
        if (Z0().a0) {
            i1();
            return ((AbstractC0472En1) this.Z.k0.d).c0;
        }
        Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public abstract void l1(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0);

    public abstract void m1(long j, float f, C1091Km0 c1091Km0);

    public final void n1(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0, C1091Km0 c1091Km0) {
        HI0 hi0 = this.Z;
        if (c1091Km0 == null) {
            if (this.t0 != null) {
                this.t0 = null;
                v1(null, false);
            }
            v1(interfaceC0139Bi0, false);
        } else {
            if (interfaceC0139Bi0 != null) {
                Cf3.c("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.t0 != c1091Km0) {
                this.t0 = null;
                v1(null, false);
                this.t0 = c1091Km0;
            }
            if (this.s0 == null) {
                C6608oa c6608oa = (C6608oa) KI0.a(hi0);
                K k = this.p0;
                QA0 qa0 = this.q0;
                InterfaceC1339Mw1 interfaceC1339Mw1G = c6608oa.g(k, qa0, c1091Km0);
                interfaceC1339Mw1G.c(this.Q);
                interfaceC1339Mw1G.j(j);
                this.s0 = interfaceC1339Mw1G;
                hi0.o0 = true;
                qa0.a();
            }
        }
        if (!WB0.a(this.l0, j)) {
            this.l0 = j;
            hi0.l0.r.F0();
            InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
            if (interfaceC1339Mw1 != null) {
                interfaceC1339Mw1.j(j);
            } else {
                AbstractC0472En1 abstractC0472En1 = this.c0;
                if (abstractC0472En1 != null) {
                    abstractC0472En1.f1();
                }
            }
            FR0.L0(this);
            InterfaceC1443Nw1 interfaceC1443Nw1 = hi0.W;
            if (interfaceC1443Nw1 != null) {
                ((C6608oa) interfaceC1443Nw1).u(hi0);
            }
        }
        this.m0 = f;
        if (this.V) {
            return;
        }
        x0(new C4916iE1(I0(), this));
    }

    public final void o1(C3981ek1 c3981ek1, boolean z, boolean z2) {
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            if (this.e0) {
                if (z2) {
                    long jY0 = Y0();
                    float fD = C2088Ub2.d(jY0) / 2.0f;
                    float fB = C2088Ub2.b(jY0) / 2.0f;
                    long j = this.Q;
                    c3981ek1.e(-fD, -fB, ((int) (j >> 32)) + fD, ((int) (j & 4294967295L)) + fB);
                } else if (z) {
                    long j2 = this.Q;
                    c3981ek1.e(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (c3981ek1.f()) {
                    return;
                }
            }
            interfaceC1339Mw1.e(c3981ek1, false);
        }
        long j3 = this.l0;
        float f = (int) (j3 >> 32);
        c3981ek1.b += f;
        c3981ek1.d += f;
        float f2 = (int) (j3 & 4294967295L);
        c3981ek1.c += f2;
        c3981ek1.e += f2;
    }

    @Override // defpackage.GY
    public final float p() {
        return this.Z.f0.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public final void p1(InterfaceC2877ad1 interfaceC2877ad1) {
        AbstractC0472En1 abstractC0472En1;
        InterfaceC2877ad1 interfaceC2877ad2 = this.j0;
        if (interfaceC2877ad1 != interfaceC2877ad2) {
            this.j0 = interfaceC2877ad1;
            HI0 hi0 = this.Z;
            if (interfaceC2877ad2 == null || interfaceC2877ad1.b() != interfaceC2877ad2.b() || interfaceC2877ad1.a() != interfaceC2877ad2.a()) {
                int iB = interfaceC2877ad1.b();
                int iA = interfaceC2877ad1.a();
                InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
                if (interfaceC1339Mw1 != null) {
                    interfaceC1339Mw1.c(Mf3.a(iB, iA));
                } else if (hi0.F() && (abstractC0472En1 = this.c0) != null) {
                    abstractC0472En1.f1();
                }
                q0(Mf3.a(iB, iA));
                if (this.f0 != null) {
                    w1(false);
                }
                boolean zH = AbstractC0576Fn1.h(4);
                AbstractC2902ai1 abstractC2902ai1Z0 = Z0();
                if (zH || (abstractC2902ai1Z0 = abstractC2902ai1Z0.S) != null) {
                    for (AbstractC2902ai1 abstractC2902ai1B1 = b1(zH); abstractC2902ai1B1 != null && (abstractC2902ai1B1.R & 4) != 0; abstractC2902ai1B1 = abstractC2902ai1B1.T) {
                        if ((abstractC2902ai1B1.Q & 4) != 0) {
                            ?? B = abstractC2902ai1B1;
                            ?? c8266uk1 = 0;
                            while (B != 0) {
                                if (B instanceof InterfaceC2722a30) {
                                    ((InterfaceC2722a30) B).t0();
                                } else if ((B.Q & 4) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B).c0;
                                    int i = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai1 != null) {
                                        if ((abstractC2902ai1.Q & 4) != 0) {
                                            i++;
                                            c8266uk1 = c8266uk1;
                                            if (i == 1) {
                                                B = abstractC2902ai1;
                                            } else {
                                                if (c8266uk1 == 0) {
                                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk1.c(B);
                                                    B = 0;
                                                }
                                                c8266uk1.c(abstractC2902ai1);
                                            }
                                        }
                                        abstractC2902ai1 = abstractC2902ai1.T;
                                        B = B;
                                        c8266uk1 = c8266uk1;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = S03.b(c8266uk1);
                            }
                        }
                        if (abstractC2902ai1B1 == abstractC2902ai1Z0) {
                            break;
                        }
                    }
                }
                InterfaceC1443Nw1 interfaceC1443Nw1 = hi0.W;
                if (interfaceC1443Nw1 != null) {
                    ((C6608oa) interfaceC1443Nw1).u(hi0);
                }
            }
            LinkedHashMap linkedHashMap = this.k0;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!interfaceC2877ad1.c().isEmpty())) || AbstractC2894ag3.b(interfaceC2877ad1.c(), this.k0)) {
                return;
            }
            hi0.l0.r.i0.g();
            LinkedHashMap linkedHashMap2 = this.k0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.k0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC2877ad1.c());
        }
    }

    public final void q1(AbstractC2902ai1 abstractC2902ai1, InterfaceC0160Bn1 interfaceC0160Bn1, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2, float f) {
        if (abstractC2902ai1 == null) {
            e1(interfaceC0160Bn1, j, c2250Vq0, z, z2);
            return;
        }
        if (!interfaceC0160Bn1.d(abstractC2902ai1)) {
            q1(AbstractC7832t73.a(abstractC2902ai1, interfaceC0160Bn1.e()), interfaceC0160Bn1, j, c2250Vq0, z, z2, f);
            return;
        }
        C0368Dn1 c0368Dn1 = new C0368Dn1(this, abstractC2902ai1, interfaceC0160Bn1, j, c2250Vq0, z, z2, f, 1);
        if (c2250Vq0.Q == AbstractC6820pM.f(c2250Vq0)) {
            c2250Vq0.e(abstractC2902ai1, f, z2, c0368Dn1);
            if (c2250Vq0.Q + 1 == AbstractC6820pM.f(c2250Vq0)) {
                c2250Vq0.f();
                return;
            }
            return;
        }
        long jD = c2250Vq0.d();
        int i = c2250Vq0.Q;
        c2250Vq0.Q = AbstractC6820pM.f(c2250Vq0);
        c2250Vq0.e(abstractC2902ai1, f, z2, c0368Dn1);
        if (c2250Vq0.Q + 1 < AbstractC6820pM.f(c2250Vq0) && AbstractC5659l13.a(jD, c2250Vq0.d()) > 0) {
            int i2 = c2250Vq0.Q + 1;
            int i3 = i + 1;
            Object[] objArr = c2250Vq0.O;
            AbstractC0450Ei.n(objArr, objArr, i3, i2, c2250Vq0.R);
            long[] jArr = c2250Vq0.P;
            System.arraycopy(jArr, i2, jArr, i3, c2250Vq0.R - i2);
            c2250Vq0.Q = ((c2250Vq0.R + i) - c2250Vq0.Q) - 1;
        }
        c2250Vq0.f();
        c2250Vq0.Q = i;
    }

    public final long s1(long j, boolean z) {
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            j = interfaceC1339Mw1.b(j, false);
        }
        if (!z && this.T) {
            return j;
        }
        long j2 = this.l0;
        return R73.a(C1935Sp1.e(j) + ((int) (j2 >> 32)), C1935Sp1.f(j) + ((int) (j2 & 4294967295L)));
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long t(InterfaceC7876tI0 interfaceC7876tI0, long j) {
        return h1(interfaceC7876tI0, j);
    }

    public final void t1(AbstractC0472En1 abstractC0472En1, float[] fArr) {
        if (AbstractC2894ag3.b(abstractC0472En1, this)) {
            return;
        }
        this.c0.t1(abstractC0472En1, fArr);
        if (!WB0.a(this.l0, 0L)) {
            float[] fArr2 = w0;
            C7672sY0.d(fArr2);
            long j = this.l0;
            C7672sY0.h(-((int) (j >> 32)), -((int) (j & 4294967295L)), 0.0f, fArr2);
            C7672sY0.g(fArr, fArr2);
        }
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 != null) {
            interfaceC1339Mw1.h(fArr);
        }
    }

    public final void u1(AbstractC0472En1 abstractC0472En1, float[] fArr) {
        for (AbstractC0472En1 abstractC0472En2 = this; !abstractC0472En2.equals(abstractC0472En1); abstractC0472En2 = abstractC0472En2.c0) {
            InterfaceC1339Mw1 interfaceC1339Mw1 = abstractC0472En2.s0;
            if (interfaceC1339Mw1 != null) {
                interfaceC1339Mw1.d(fArr);
            }
            long j = abstractC0472En2.l0;
            if (!WB0.a(j, 0L)) {
                float[] fArr2 = w0;
                C7672sY0.d(fArr2);
                C7672sY0.h((int) (j >> 32), (int) (j & 4294967295L), 0.0f, fArr2);
                C7672sY0.g(fArr, fArr2);
            }
        }
    }

    @Override // defpackage.InterfaceC7876tI0
    public final long v(long j) {
        if (Z0().a0) {
            return h1(Sg3.f(this), ((C6608oa) KI0.a(this.Z)).C(j));
        }
        Cf3.d("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final void v1(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        InterfaceC1443Nw1 interfaceC1443Nw1;
        if (!(interfaceC0139Bi0 == null || this.t0 == null)) {
            Cf3.c("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        HI0 hi0 = this.Z;
        boolean z2 = (!z && this.f0 == interfaceC0139Bi0 && AbstractC2894ag3.b(this.g0, hi0.f0) && this.h0 == hi0.g0) ? false : true;
        this.g0 = hi0.f0;
        this.h0 = hi0.g0;
        boolean zE = hi0.E();
        QA0 qa0 = this.q0;
        if (!zE || interfaceC0139Bi0 == null) {
            this.f0 = null;
            InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
            if (interfaceC1339Mw1 != null) {
                interfaceC1339Mw1.i();
                hi0.o0 = true;
                qa0.a();
                if (Z0().a0 && (interfaceC1443Nw1 = hi0.W) != null) {
                    ((C6608oa) interfaceC1443Nw1).u(hi0);
                }
            }
            this.s0 = null;
            this.r0 = false;
            return;
        }
        this.f0 = interfaceC0139Bi0;
        if (this.s0 != null) {
            if (z2) {
                w1(true);
                return;
            }
            return;
        }
        InterfaceC1339Mw1 interfaceC1339Mw1G = ((C6608oa) KI0.a(hi0)).g(this.p0, qa0, null);
        interfaceC1339Mw1G.c(this.Q);
        interfaceC1339Mw1G.j(this.l0);
        this.s0 = interfaceC1339Mw1G;
        w1(true);
        hi0.o0 = true;
        qa0.a();
    }

    public final void w1(boolean z) {
        InterfaceC1443Nw1 interfaceC1443Nw1;
        if (this.t0 != null) {
            return;
        }
        InterfaceC1339Mw1 interfaceC1339Mw1 = this.s0;
        if (interfaceC1339Mw1 == null) {
            if (this.f0 == null) {
                return;
            }
            Cf3.d("null layer with a non-null layerBlock");
            throw null;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.f0;
        if (interfaceC0139Bi0 == null) {
            Cf3.e("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        QU1 qu1 = u0;
        qu1.i(1.0f);
        qu1.l(1.0f);
        qu1.b(1.0f);
        qu1.t(0.0f);
        qu1.v(0.0f);
        qu1.m(0.0f);
        long j = AbstractC1402Nm0.a;
        qu1.c(j);
        qu1.r(j);
        if (qu1.X != 0.0f) {
            qu1.O |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            qu1.X = 0.0f;
        }
        if (qu1.Y != 0.0f) {
            qu1.O |= 512;
            qu1.Y = 0.0f;
        }
        qu1.h(0.0f);
        if (qu1.a0 != 8.0f) {
            qu1.O |= 2048;
            qu1.a0 = 8.0f;
        }
        qu1.s(BE2.b);
        qu1.o(AbstractC5416k63.a);
        qu1.e(false);
        qu1.g(null);
        qu1.f(0);
        qu1.f0 = 9205357640488583168L;
        qu1.j0 = null;
        qu1.O = 0;
        HI0 hi0 = this.Z;
        qu1.g0 = hi0.f0;
        qu1.h0 = hi0.g0;
        qu1.f0 = Mf3.d(this.Q);
        ((C6608oa) KI0.a(hi0)).getSnapshotObserver().a(this, C0880Il1.d0, new C4863i3(14, interfaceC0139Bi0));
        C7073qI0 c7073qI0 = this.o0;
        if (c7073qI0 == null) {
            c7073qI0 = new C7073qI0();
            this.o0 = c7073qI0;
        }
        c7073qI0.a = qu1.P;
        c7073qI0.b = qu1.Q;
        c7073qI0.c = qu1.S;
        c7073qI0.d = qu1.T;
        c7073qI0.e = qu1.X;
        c7073qI0.f = qu1.Y;
        c7073qI0.g = qu1.Z;
        c7073qI0.h = qu1.a0;
        c7073qI0.i = qu1.b0;
        interfaceC1339Mw1.a(qu1);
        this.e0 = qu1.d0;
        this.i0 = qu1.R;
        if (!z || (interfaceC1443Nw1 = hi0.W) == null) {
            return;
        }
        ((C6608oa) interfaceC1443Nw1).u(hi0);
    }
}
