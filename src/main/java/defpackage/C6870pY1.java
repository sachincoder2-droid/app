package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: pY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6870pY1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6870pY1(long j, boolean z, boolean z2, C9184yA0 c9184yA0, C9184yA0 c9184yA1, C9184yA0 c9184yA2) {
        super(1);
        this.P = j;
        this.Q = z;
        this.R = z2;
        this.S = c9184yA0;
        this.T = c9184yA1;
        this.U = c9184yA2;
    }

    public static final void c(InterfaceC2990b30 interfaceC2990b30, long j, float f, long j2, float f2, float f3, float f4, float f5) {
        interfaceC2990b30.y(j, R73.a(f2, f3), R73.a((f * f4) + f2, f3), 6.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        interfaceC2990b30.y(j, R73.a(f2, f3), R73.a(f2, (f * f5) + f3), 6.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        long jB = C8427vM.b(0.35f, j2);
        float f6 = f4 * 14.0f;
        float f7 = f2 + f6;
        float f8 = 14.0f * f5;
        float f9 = f3 + f8;
        float f10 = f * 0.6f;
        interfaceC2990b30.y(jB, R73.a(f7, f9), R73.a((f10 * f4) + f2 + f6, f9), 2.5f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        interfaceC2990b30.y(jB, R73.a(f7, f9), R73.a(f7, (f10 * f5) + f3 + f8), 2.5f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        float f;
        long j;
        C7398rW2 c7398rW2;
        long j2;
        C7398rW2 c7398rW3;
        long j3;
        C7398rW2 c7398rW4;
        long j4;
        C7398rW2 c7398rW5;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d());
        float fB = C2088Ub2.b(interfaceC2990b30.d());
        float f2 = fD / 2.0f;
        float f3 = fB / 2.0f;
        long j5 = C8427vM.g;
        InterfaceC2990b30.u0(interfaceC2990b30, C0675Gm0.Q(AbstractC6820pM.i(new C8427vM(j5), new C8427vM(j5), new C8427vM(Qh3.b(1711276032))), R73.a(f2, f3), Math.max(fD, fB) * 0.75f, 8), 0L, 0L, 0.0f, null, 126);
        long j6 = this.P;
        long jB = C8427vM.b(0.07f, j6);
        float f4 = fD / 8.0f;
        float f5 = f4;
        while (true) {
            f = 0.0f;
            if (f5 >= fD) {
                break;
            }
            interfaceC2990b30.y(jB, R73.a(f5, 0.0f), R73.a(f5, fB), 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            f5 += f4;
            j6 = j6;
            f3 = f3;
            f2 = f2;
        }
        long j7 = j6;
        float f6 = f3;
        float f7 = f2;
        float f8 = f4;
        while (f8 < fB) {
            interfaceC2990b30.y(jB, R73.a(f, f8), R73.a(fD, f8), 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            f8 += f4;
            f = 0.0f;
        }
        float f9 = fB;
        interfaceC2990b30.y(C8427vM.b(0.16f, j7), R73.a(f7, 0.0f), R73.a(f7, fB), 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        float f10 = f6;
        interfaceC2990b30.y(C8427vM.b(0.16f, j7), R73.a(0.0f, f10), R73.a(fD, f10), 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        float f11 = fD * 0.075f;
        float f12 = fD * 0.11f;
        boolean z = this.Q;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.S;
        long jB2 = C8427vM.b(z ? ((Number) ((C9184yA0) interfaceC2232Vl2).R.getValue()).floatValue() : 0.4f, j7);
        c(interfaceC2990b30, jB2, f12, this.P, f11, f11, 1.0f, 1.0f);
        float f13 = fD - f11;
        c(interfaceC2990b30, jB2, f12, this.P, f13, f11, -1.0f, 1.0f);
        float f14 = f9 - f11;
        c(interfaceC2990b30, jB2, f12, this.P, f11, f14, 1.0f, -1.0f);
        c(interfaceC2990b30, jB2, f12, this.P, f13, f14, -1.0f, -1.0f);
        float f15 = fD * 0.3f;
        float f16 = fD * 0.24f;
        C1565Pb c1565PbQ = Ki3.q(new float[]{34.0f, 22.0f});
        C9184yA0 c9184yA0 = (C9184yA0) this.T;
        float fFloatValue = ((Number) c9184yA0.R.getValue()).floatValue();
        float f17 = f7;
        long jA = R73.a(f17, f10);
        C7398rW2 c7398rW2H = interfaceC2990b30.H();
        long jC = c7398rW2H.C();
        c7398rW2H.t().o();
        try {
            ((LW1) c7398rW2H.P).I(fFloatValue, jA);
            long j8 = j7;
            float f18 = f11;
            c7398rW2 = c7398rW2H;
            try {
                interfaceC2990b30.G(C8427vM.b(0.55f, j7), f15, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f17, f10), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(3.0f, 0.0f, 0, 0, c1565PbQ, 14), null, 3);
                AbstractC3708dj.p(c7398rW2, jC);
                float f19 = (-((Number) c9184yA0.R.getValue()).floatValue()) * 1.4f;
                long jA2 = R73.a(f17, f10);
                C7398rW2 c7398rW2H2 = interfaceC2990b30.H();
                long jC2 = c7398rW2H2.C();
                c7398rW2H2.t().o();
                try {
                    ((LW1) c7398rW2H2.P).I(f19, jA2);
                    int i = 0;
                    while (i < 4) {
                        long j9 = j8;
                        try {
                            float f20 = 2 * f16;
                            int i2 = i;
                            j4 = jC2;
                            float f21 = f17;
                            float f22 = f18;
                            c7398rW5 = c7398rW2H2;
                            float f23 = f9;
                            float f24 = f10;
                            float f25 = fD;
                            try {
                                interfaceC2990b30.j0(C8427vM.b(0.8f, j9), (i * 90.0f) + 12.0f, 46.0f, R73.a(f17 - f16, f10 - f16), AbstractC4986iW.a(f20, f20), 1.0f, new C8279un2(5.0f, 0.0f, 0, 0, null, 30), null, 3);
                                i = i2 + 1;
                                c7398rW2H2 = c7398rW5;
                                f9 = f23;
                                fD = f25;
                                j8 = j9;
                                jC2 = j4;
                                f17 = f21;
                                f18 = f22;
                                f10 = f24;
                            } catch (Throwable th) {
                                th = th;
                                c7398rW3 = c7398rW5;
                                j2 = j4;
                                AbstractC3708dj.p(c7398rW3, j2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jC2;
                            c7398rW5 = c7398rW2H2;
                        }
                    }
                    float f26 = f9;
                    float f27 = f17;
                    float f28 = f10;
                    float f29 = fD;
                    float f30 = f18;
                    long j10 = j8;
                    C7398rW2 c7398rW6 = c7398rW2H2;
                    c7398rW6.t().k();
                    c7398rW6.W(jC2);
                    Iterator it = AbstractC6820pM.i(Float.valueOf(0.0f), Float.valueOf(90.0f), Float.valueOf(180.0f), Float.valueOf(270.0f)).iterator();
                    while (it.hasNext()) {
                        float fFloatValue2 = ((Number) it.next()).floatValue();
                        float f31 = f27;
                        float f32 = f28;
                        long jA3 = R73.a(f31, f32);
                        C7398rW2 c7398rW2H3 = interfaceC2990b30.H();
                        long jC3 = c7398rW2H3.C();
                        c7398rW2H3.t().o();
                        try {
                            ((LW1) c7398rW2H3.P).I(fFloatValue2, jA3);
                            long j11 = j10;
                            float f33 = (f32 - f16) + 8.0f;
                            Iterator it2 = it;
                            try {
                                interfaceC2990b30.y(C8427vM.b(0.9f, j11), R73.a(f31, f33), R73.a(f31, f33 + 18.0f), 3.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                                AbstractC3708dj.p(c7398rW2H3, jC3);
                                f28 = f32;
                                f27 = f31;
                                j10 = j11;
                                it = it2;
                            } catch (Throwable th3) {
                                th = th3;
                                j3 = jC3;
                                c7398rW4 = c7398rW2H3;
                                AbstractC3708dj.p(c7398rW4, j3);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            j3 = jC3;
                            c7398rW4 = c7398rW2H3;
                        }
                    }
                    long j12 = j10;
                    C9184yA0 c9184yA1 = (C9184yA0) interfaceC2232Vl2;
                    interfaceC2990b30.G(C8427vM.b(((Number) c9184yA1.R.getValue()).floatValue(), j12), 3.0f + (((Number) c9184yA1.R.getValue()).floatValue() * 7.0f), (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f27, f28), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    if (z) {
                        float f34 = 2 * f30;
                        float fFloatValue3 = (((Number) this.U.getValue()).floatValue() * (f26 - f34)) + f30;
                        float f35 = fFloatValue3 - 170.0f;
                        InterfaceC2990b30.u0(interfaceC2990b30, C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(C8427vM.g), new C8427vM(C8427vM.b(0.28f, j12))), f35, fFloatValue3, 8), R73.a(f30, f35), AbstractC4986iW.a(f29 - f34, 170.0f), 0.0f, null, 120);
                        interfaceC2990b30.y(this.P, R73.a(f30, fFloatValue3), R73.a(f13, fFloatValue3), 4.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                        interfaceC2990b30.G(this.P, 6.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f30, fFloatValue3), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        interfaceC2990b30.G(this.P, 6.0f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(f13, fFloatValue3), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    }
                    if (this.R) {
                        C4506gi.a.a();
                        InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b((((Number) c9184yA1.R.getValue()).floatValue() * 0.45f) + 0.25f, C4506gi.c().o), R73.a(6.0f, 6.0f), AbstractC4986iW.a(f29 - 12.0f, f26 - 12.0f), 0.0f, new C8279un2(6.0f, 0.0f, 0, 0, null, 30), 104);
                    }
                    return UG2.a;
                } catch (Throwable th5) {
                    th = th5;
                    j2 = jC2;
                    c7398rW3 = c7398rW2H2;
                }
            } catch (Throwable th6) {
                th = th6;
                j = jC;
                AbstractC3708dj.p(c7398rW2, j);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            j = jC;
            c7398rW2 = c7398rW2H;
        }
    }
}
