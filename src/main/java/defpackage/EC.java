package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class EC extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C7147qa2 Q;
    public final /* synthetic */ C2505Yc R;
    public final /* synthetic */ C8387vC S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C6879pa2 U;
    public final /* synthetic */ C6879pa2 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ C8590vy1 X;
    public final /* synthetic */ C8590vy1 Y;
    public final /* synthetic */ C8322uy1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ C8322uy1 b0;
    public final /* synthetic */ C8322uy1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EC(int i, C7147qa2 c7147qa2, C2505Yc c2505Yc, C8387vC c8387vC, boolean z, C6879pa2 c6879pa2, C6879pa2 c6879pa3, int i2, C8590vy1 c8590vy1, C8590vy1 c8590vy2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy2, C8322uy1 c8322uy3) {
        super(1);
        this.P = i;
        this.Q = c7147qa2;
        this.R = c2505Yc;
        this.S = c8387vC;
        this.T = z;
        this.U = c6879pa2;
        this.V = c6879pa3;
        this.W = i2;
        this.X = c8590vy1;
        this.Y = c8590vy2;
        this.Z = c8322uy1;
        this.a0 = interfaceC6123mk1;
        this.b0 = c8322uy2;
        this.c0 = c8322uy3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x0704  */
    /* JADX WARN: Code duplicated, block: B:104:0x070f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0716  */
    /* JADX WARN: Code duplicated, block: B:108:0x071a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0736  */
    /* JADX WARN: Code duplicated, block: B:111:0x0746  */
    /* JADX WARN: Code duplicated, block: B:126:0x062b A[EDGE_INSN: B:126:0x062b->B:86:0x062b BREAK  A[LOOP:8: B:80:0x0608->B:85:0x0628], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0471  */
    /* JADX WARN: Code duplicated, block: B:82:0x060c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0612  */
    /* JADX WARN: Code duplicated, block: B:88:0x0640  */
    /* JADX WARN: Code duplicated, block: B:90:0x065c  */
    /* JADX WARN: Code duplicated, block: B:91:0x066c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0691  */
    /* JADX WARN: Code duplicated, block: B:95:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:98:0x06b1  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float f;
        int i;
        long j;
        long[] jArr;
        long[] jArr2;
        int i2;
        float f2;
        C8387vC c8387vC;
        C6879pa2 c6879pa2;
        long j2;
        C5911ly1 c5911ly1;
        C8322uy1 c8322uy1;
        boolean zC;
        long jH;
        C5911ly1 c5911ly2;
        C6879pa2 c6879pa3;
        C8427vM c8427vM;
        C8322uy1 c8322uy2;
        Object next;
        boolean z;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d());
        int i3 = this.P;
        C1498Ok0 c1498Ok0 = new C1498Ok0(fD, i3);
        float fD2 = C2088Ub2.d(interfaceC2990b30.d());
        long j3 = AbstractC4902iB.b;
        EN0 en0L = C0675Gm0.L(8, R73.a(fD2, fD2), AbstractC6820pM.i(new C8427vM(j3), new C8427vM(AbstractC4902iB.a), new C8427vM(j3)));
        float f3 = 0.03f * fD2;
        InterfaceC2990b30.o0(interfaceC2990b30, en0L, 0L, 0L, AbstractC6923pj1.a(f3, f3), 0.0f, null, 246);
        float f4 = c1498Ok0.b;
        long jA = R73.a(f4, f4);
        List listI = AbstractC6820pM.i(new C8427vM(AbstractC4902iB.c), new C8427vM(AbstractC4902iB.d));
        float f5 = fD2 / 2;
        long jA2 = R73.a(f5, f5);
        float f6 = c1498Ok0.c;
        InterfaceC2990b30.u0(interfaceC2990b30, C0675Gm0.Q(listI, jA2, 0.75f * f6, 8), jA, AbstractC4986iW.a(f6, f6), 0.0f, null, 120);
        int i4 = 0;
        while (i4 < 26) {
            float f7 = (((((i4 * 37) % 26) + 0.5f) * f6) / 26.0f) + f4;
            interfaceC2990b30.y(AbstractC4902iB.e, R73.a(f4, f7), R73.a(f4 + f6, f7 + (0.004f * f6 * (((i4 * 13) % 5) - 2))), ((i4 % 3) * 0.6f) + 1.2f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            i4++;
            f6 = f6;
            f4 = f4;
        }
        float f8 = f6;
        InterfaceC2990b30.e0(interfaceC2990b30, AbstractC4902iB.f, jA, AbstractC4986iW.a(f8, f8), 0.0f, new C8279un2(fD2 * 0.004f, 0.0f, 0, 0, null, 30), 104);
        float f9 = 0.0035f * fD2;
        int i5 = 0;
        while (true) {
            f = c1498Ok0.d;
            i = 4;
            j = 4096;
            if (i5 >= 4) {
                break;
            }
            double d = 4096L;
            double d2 = d * 101.5d;
            double d3 = d * 133.3d;
            double d4 = d * 135.0d;
            double d5 = d * 605.0d;
            long j4 = AbstractC4902iB.f;
            int i6 = i5;
            int i7 = i5;
            interfaceC2990b30.y(j4, Eg3.e(i6, c1498Ok0, d4, d2), Eg3.e(i6, c1498Ok0, d5, d2), f9, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2990b30.y(j4, Eg3.e(i7, c1498Ok0, d4, d3), Eg3.e(i7, c1498Ok0, d5, d3), f9, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            float f10 = (651264 / ((long) 10)) * f;
            double d6 = d * 15.9d;
            Iterator it = AbstractC6820pM.i(Double.valueOf(d4 + d6), Double.valueOf(d5 - d6)).iterator();
            while (it.hasNext()) {
                long jE = Eg3.e(i7, c1498Ok0, ((Number) it.next()).doubleValue(), (d2 + d3) / ((double) 2));
                interfaceC2990b30.G(AbstractC4902iB.g, f10 * 0.72f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jE, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                interfaceC2990b30.G(AbstractC4902iB.f, f10, (120 & 4) != 0 ? interfaceC2990b30.b0() : jE, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f9, 0.0f, 0, 0, null, 30), null, 3);
            }
            i5 = i7 + 1;
        }
        int i8 = 0;
        while (true) {
            jArr = AbstractC1743Qt1.b;
            jArr2 = AbstractC1743Qt1.a;
            if (i8 >= i) {
                break;
            }
            double d7 = jArr2[i8];
            double d8 = jArr[i8];
            double d9 = 1515520.0d - d7;
            double d10 = 1515520.0d - d8;
            float f11 = f9;
            long jA3 = c1498Ok0.a((long) ((d9 * 0.17d) + d7), (long) ((0.17d * d10) + d8));
            long jA4 = c1498Ok0.a((long) ((d9 * 0.52d) + d7), (long) ((d10 * 0.52d) + d8));
            long j5 = AbstractC4902iB.f;
            interfaceC2990b30.y(j5, jA3, jA4, f11, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            long jB = C1935Sp1.b(C1935Sp1.d(C1935Sp1.h(jA4, jA3)), C1935Sp1.h(jA4, jA3));
            long jA5 = R73.a(-C1935Sp1.f(jB), C1935Sp1.e(jB));
            float f12 = ((long) 14) * 4096 * f;
            interfaceC2990b30.y(j5, jA4, C1935Sp1.i(C1935Sp1.h(jA4, C1935Sp1.j(f12, jB)), C1935Sp1.j(0.6f, C1935Sp1.j(f12, jA5))), f11, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2990b30.y(j5, jA4, C1935Sp1.h(C1935Sp1.h(jA4, C1935Sp1.j(f12, jB)), C1935Sp1.j(0.6f, C1935Sp1.j(f12, jA5))), f11, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2990b30.G(j5, ((long) 10) * 4096 * f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f11, 0.0f, 0, 0, null, 30), null, 3);
            i8++;
            i = 4;
            f9 = f11;
            j = 4096;
        }
        float f13 = f9;
        long j6 = j;
        long jA6 = c1498Ok0.a(1515520L, 1515520L);
        long j7 = AbstractC4902iB.f;
        interfaceC2990b30.G(j7, ((long) 85) * j6 * f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA6, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f13, 0.0f, 0, 0, null, 30), null, 3);
        interfaceC2990b30.G(j7, ((long) 80) * j6 * f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA6, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f13 * 0.6f, 0.0f, 0, 0, null, 30), null, 3);
        int i9 = 0;
        for (int i10 = 8; i9 < i10; i10 = 8) {
            double d11 = (((double) i9) * 3.141592653589793d) / ((double) 4);
            double d12 = ((long) 78) * j6 * f;
            interfaceC2990b30.y(C8427vM.b(0.55f, AbstractC4902iB.g), jA6, C1935Sp1.i(jA6, R73.a((float) (Math.cos(d11) * d12), (float) (Math.sin(d11) * d12))), f13 * 0.8f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            i9++;
        }
        interfaceC2990b30.G(AbstractC4902iB.g, ((long) 16) * j6 * f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA6, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f13 * 1.4f, 0.0f, 0, 0, null, 30), null, 3);
        for (int i11 = 0; i11 < 4; i11++) {
            long jA7 = c1498Ok0.a(jArr2[i11], jArr[i11]);
            float f14 = 91136 * f;
            interfaceC2990b30.G(AbstractC4902iB.i, f14 * 1.12f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA7, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
            InterfaceC2990b30.W(interfaceC2990b30, C0675Gm0.Q(AbstractC6820pM.i(new C8427vM(C8427vM.b), new C8427vM(AbstractC4902iB.h)), jA7, f14, 8), f14, jA7, 120);
        }
        C8427vM c8427vM2 = null;
        long j8 = 84582;
        C7147qa2 c7147qa2 = this.Q;
        if (c7147qa2 != null) {
            List list = c7147qa2.d;
            if (list.size() >= 2) {
                C8590vy1 c8590vy1 = this.X;
                long jH2 = c8590vy1.h();
                long j9 = c7147qa2.a;
                if (jH2 == j9 || j9 != this.Y.h()) {
                    float fFloatValue = c8590vy1.h() == j9 ? ((Number) this.R.d()).floatValue() : 0.0f;
                    int size = list.size();
                    int i12 = size - 1;
                    int i13 = AbstractC9316yf3.i((int) fFloatValue, 0, i12);
                    int iMin = Math.min(i13 + 1, i12);
                    float f15 = fFloatValue - i13;
                    int[] iArr = (int[]) list.get(i13);
                    int[] iArr2 = (int[]) list.get(iMin);
                    List list2 = c7147qa2.e;
                    int iIntValue = ((Number) list2.get(i13)).intValue();
                    float f16 = 65126 * f;
                    int i14 = 0;
                    while (i14 < 20) {
                        int i15 = i14 * 2;
                        int i16 = iArr[i15];
                        float f17 = ((iArr2[i15] - i16) * f15) + i16;
                        int i17 = i15 + 1;
                        int i18 = iArr[i17];
                        long jA8 = c1498Ok0.a((long) f17, (long) (((iArr2[i17] - i18) * f15) + i18));
                        int i19 = 1 << i14;
                        if ((iIntValue & i19) != 0) {
                            if (i14 == 19) {
                                Eg3.d(interfaceC2990b30, jA8, j8 * f, c8427vM2);
                            } else {
                                Eg3.c(interfaceC2990b30, jA8, f16, i14, 1.0f);
                            }
                            size = size;
                            list2 = list2;
                        } else {
                            i14 = i14;
                            if ((((Number) list2.get(0)).intValue() & i19) != 0) {
                                YB0 it2 = AbstractC9316yf3.o(0, size).iterator();
                                do {
                                    if (!it2.Q) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while ((((Number) list2.get(((Number) next).intValue())).intValue() & i19) != 0);
                                Integer num = (Integer) next;
                                if (num != null) {
                                    float fIntValue = fFloatValue - num.intValue();
                                    if (0.0f > fIntValue || fIntValue > 10.0f) {
                                        size = size;
                                        list2 = list2;
                                    } else {
                                        float fMax = Math.max(0.0f, 1.0f - (fIntValue / 10.0f));
                                        float f18 = i14 == 19 ? j8 * f : f16;
                                        if (i14 == 19) {
                                            Eg3.d(interfaceC2990b30, jA8, f18 * fMax, null);
                                            z = false;
                                        } else {
                                            z = false;
                                            Eg3.c(interfaceC2990b30, jA8, f18, i14, fMax);
                                        }
                                        float f19 = (fIntValue / 8.0f) + 1.0f;
                                        size = size;
                                        list2 = list2;
                                        interfaceC2990b30.G(C8427vM.b(fMax * 0.5f, C8427vM.d), f19 * 91136 * f, (120 & 4) != 0 ? interfaceC2990b30.b0() : jA8, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(3.0f, 0.0f, 0, 0, null, 30), null, 3);
                                    }
                                }
                            }
                        }
                        i14++;
                        list2 = list2;
                        size = size;
                        c8427vM2 = null;
                        j8 = 84582;
                    }
                } else {
                    i2 = 0;
                    f2 = 65126 * f;
                    while (true) {
                        c8387vC = this.S;
                        if (i2 >= 19) {
                            break;
                        }
                        if (c8387vC.c[i2]) {
                            Eg3.c(interfaceC2990b30, c1498Ok0.a(c8387vC.a[i2], c8387vC.b[i2]), f2, i2, 1.0f);
                        }
                        i2++;
                    }
                    if (this.T) {
                        List list3 = C4906iC.a;
                        c8322uy1 = this.Z;
                        zC = C4906iC.c(c8387vC, i3, c8322uy1.h());
                        jH = ((((long) c8322uy1.h()) * 1794867) / 1000) + 618086;
                        if (i3 == 1) {
                            c5911ly2 = new C5911ly1(Long.valueOf(3031040 - jH), 2550170L);
                        } else {
                            c5911ly2 = new C5911ly1(Long.valueOf(jH), 480870L);
                        }
                        long jA9 = c1498Ok0.a(((Number) c5911ly2.O).longValue(), ((Number) c5911ly2.P).longValue());
                        c6879pa3 = this.U;
                        if (c6879pa3 != null) {
                            Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa3, AbstractC4902iB.s, 0.75f, true);
                        }
                        if (((Boolean) this.a0.getValue()).booleanValue()) {
                            c8322uy2 = this.b0;
                            if (c8322uy2.h() > 0) {
                                C6879pa2 c6879pa4 = new C6879pa2(c8322uy1.h(), this.c0.h(), c8322uy2.h());
                                float fH = c8322uy2.h() / 1000.0f;
                                Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa4, Qh3.a((0.7f * fH) + 0.3f, 0.9f - (fH * 0.6f), 0.25f, 0.95f, GM.c), c8322uy2.h() / 1000.0f, false);
                            }
                        }
                        float f20 = 84582 * f;
                        if (zC) {
                            c8427vM = new C8427vM(AbstractC4902iB.u);
                        } else {
                            c8427vM = null;
                        }
                        Eg3.d(interfaceC2990b30, jA9, f20, c8427vM);
                    } else {
                        c6879pa2 = this.V;
                        if (c6879pa2 != null) {
                            Eg3.b(interfaceC2990b30, c1498Ok0, this.W, c6879pa2, AbstractC4902iB.t, 0.6f, true);
                            j2 = ((((long) c6879pa2.a) * 1794867) / 1000) + 618086;
                            if (this.W == 1) {
                                c5911ly1 = new C5911ly1(Long.valueOf(3031040 - j2), 2550170L);
                            } else {
                                c5911ly1 = new C5911ly1(Long.valueOf(j2), 480870L);
                            }
                            Eg3.d(interfaceC2990b30, c1498Ok0.a(((Number) c5911ly1.O).longValue(), ((Number) c5911ly1.P).longValue()), 84582 * f, null);
                        }
                    }
                }
            } else {
                i2 = 0;
                f2 = 65126 * f;
                while (true) {
                    c8387vC = this.S;
                    if (i2 >= 19) {
                        break;
                        break;
                    }
                    if (c8387vC.c[i2]) {
                        Eg3.c(interfaceC2990b30, c1498Ok0.a(c8387vC.a[i2], c8387vC.b[i2]), f2, i2, 1.0f);
                    }
                    i2++;
                }
                if (this.T) {
                    List list4 = C4906iC.a;
                    c8322uy1 = this.Z;
                    zC = C4906iC.c(c8387vC, i3, c8322uy1.h());
                    jH = ((((long) c8322uy1.h()) * 1794867) / 1000) + 618086;
                    if (i3 == 1) {
                        c5911ly2 = new C5911ly1(Long.valueOf(3031040 - jH), 2550170L);
                    } else {
                        c5911ly2 = new C5911ly1(Long.valueOf(jH), 480870L);
                    }
                    long jA10 = c1498Ok0.a(((Number) c5911ly2.O).longValue(), ((Number) c5911ly2.P).longValue());
                    c6879pa3 = this.U;
                    if (c6879pa3 != null) {
                        Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa3, AbstractC4902iB.s, 0.75f, true);
                    }
                    if (((Boolean) this.a0.getValue()).booleanValue()) {
                        c8322uy2 = this.b0;
                        if (c8322uy2.h() > 0) {
                            C6879pa2 c6879pa5 = new C6879pa2(c8322uy1.h(), this.c0.h(), c8322uy2.h());
                            float fH2 = c8322uy2.h() / 1000.0f;
                            Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa5, Qh3.a((0.7f * fH2) + 0.3f, 0.9f - (fH2 * 0.6f), 0.25f, 0.95f, GM.c), c8322uy2.h() / 1000.0f, false);
                        }
                    }
                    float f21 = 84582 * f;
                    if (zC) {
                        c8427vM = new C8427vM(AbstractC4902iB.u);
                    } else {
                        c8427vM = null;
                    }
                    Eg3.d(interfaceC2990b30, jA10, f21, c8427vM);
                } else {
                    c6879pa2 = this.V;
                    if (c6879pa2 != null) {
                        Eg3.b(interfaceC2990b30, c1498Ok0, this.W, c6879pa2, AbstractC4902iB.t, 0.6f, true);
                        j2 = ((((long) c6879pa2.a) * 1794867) / 1000) + 618086;
                        if (this.W == 1) {
                            c5911ly1 = new C5911ly1(Long.valueOf(3031040 - j2), 2550170L);
                        } else {
                            c5911ly1 = new C5911ly1(Long.valueOf(j2), 480870L);
                        }
                        Eg3.d(interfaceC2990b30, c1498Ok0.a(((Number) c5911ly1.O).longValue(), ((Number) c5911ly1.P).longValue()), 84582 * f, null);
                    }
                }
            }
        } else {
            i2 = 0;
            f2 = 65126 * f;
            while (true) {
                c8387vC = this.S;
                if (i2 >= 19) {
                    break;
                    break;
                }
                if (c8387vC.c[i2]) {
                    Eg3.c(interfaceC2990b30, c1498Ok0.a(c8387vC.a[i2], c8387vC.b[i2]), f2, i2, 1.0f);
                }
                i2++;
            }
            if (this.T) {
                List list5 = C4906iC.a;
                c8322uy1 = this.Z;
                zC = C4906iC.c(c8387vC, i3, c8322uy1.h());
                jH = ((((long) c8322uy1.h()) * 1794867) / 1000) + 618086;
                if (i3 == 1) {
                    c5911ly2 = new C5911ly1(Long.valueOf(3031040 - jH), 2550170L);
                } else {
                    c5911ly2 = new C5911ly1(Long.valueOf(jH), 480870L);
                }
                long jA11 = c1498Ok0.a(((Number) c5911ly2.O).longValue(), ((Number) c5911ly2.P).longValue());
                c6879pa3 = this.U;
                if (c6879pa3 != null) {
                    Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa3, AbstractC4902iB.s, 0.75f, true);
                }
                if (((Boolean) this.a0.getValue()).booleanValue()) {
                    c8322uy2 = this.b0;
                    if (c8322uy2.h() > 0) {
                        C6879pa2 c6879pa6 = new C6879pa2(c8322uy1.h(), this.c0.h(), c8322uy2.h());
                        float fH3 = c8322uy2.h() / 1000.0f;
                        Eg3.b(interfaceC2990b30, c1498Ok0, this.P, c6879pa6, Qh3.a((0.7f * fH3) + 0.3f, 0.9f - (fH3 * 0.6f), 0.25f, 0.95f, GM.c), c8322uy2.h() / 1000.0f, false);
                    }
                }
                float f22 = 84582 * f;
                if (zC) {
                    c8427vM = new C8427vM(AbstractC4902iB.u);
                } else {
                    c8427vM = null;
                }
                Eg3.d(interfaceC2990b30, jA11, f22, c8427vM);
            } else {
                c6879pa2 = this.V;
                if (c6879pa2 != null) {
                    Eg3.b(interfaceC2990b30, c1498Ok0, this.W, c6879pa2, AbstractC4902iB.t, 0.6f, true);
                    j2 = ((((long) c6879pa2.a) * 1794867) / 1000) + 618086;
                    if (this.W == 1) {
                        c5911ly1 = new C5911ly1(Long.valueOf(3031040 - j2), 2550170L);
                    } else {
                        c5911ly1 = new C5911ly1(Long.valueOf(j2), 480870L);
                    }
                    Eg3.d(interfaceC2990b30, c1498Ok0.a(((Number) c5911ly1.O).longValue(), ((Number) c5911ly1.P).longValue()), 84582 * f, null);
                }
            }
        }
        return UG2.a;
    }
}
