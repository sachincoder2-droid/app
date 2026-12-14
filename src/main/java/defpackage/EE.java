package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class EE extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ NA2 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Map S;
    public final /* synthetic */ int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ int[] V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ int X;
    public final /* synthetic */ C2505Yc Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ C2505Yc a0;
    public final /* synthetic */ C8322uy1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ C8322uy1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EE(boolean z, NA2 na2, int i, Map map, int i2, List list, int[] iArr, C2505Yc c2505Yc, int i3, C2505Yc c2505Yc2, List list2, C2505Yc c2505Yc3, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk2) {
        super(1);
        this.P = z;
        this.Q = na2;
        this.R = i;
        this.S = map;
        this.T = i2;
        this.U = list;
        this.V = iArr;
        this.W = c2505Yc;
        this.X = i3;
        this.Y = c2505Yc2;
        this.Z = list2;
        this.a0 = c2505Yc3;
        this.b0 = c8322uy1;
        this.c0 = interfaceC6123mk1;
        this.d0 = c8322uy2;
        this.e0 = interfaceC6123mk2;
    }

    public static final long c(float f, float f2, int i, boolean z) {
        long jE = e(f2, f, i, z);
        float f3 = f / 2.0f;
        return C1935Sp1.i(jE, R73.a(f3, f3));
    }

    public static final long e(float f, float f2, int i, boolean z) {
        int i2 = i & 7;
        int i3 = i >> 3;
        if (z) {
            i2 = 7 - i2;
        }
        if (!z) {
            i3 = 7 - i3;
        }
        return R73.a((i2 * f2) + f, (i3 * f2) + f);
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0653  */
    /* JADX WARN: Code duplicated, block: B:88:0x0367  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        boolean z;
        C8395vE c8395vE;
        float f;
        float f2;
        C8395vE c8395vE2;
        long j;
        float f3;
        int iH;
        int i;
        float f4;
        C5911ly1 c5911ly1D;
        long j2;
        C7398rW2 c7398rW2;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d()) * 0.0f;
        float fD2 = (C2088Ub2.d(interfaceC2990b30.d()) - (2 * fD)) / 8.0f;
        C8127uE c8127uE = (C8127uE) AbstractC8931xE.a.getValue();
        int iH2 = AbstractC8931xE.c.h();
        C8395vE c8395vE3 = (C8395vE) AbstractC8931xE.b.get(iH2);
        boolean z2 = this.P;
        if (c8127uE == null || iH2 != 0) {
            z = z2;
            c8395vE = c8395vE3;
            f = fD2;
            f2 = fD;
            int i2 = 0;
            while (i2 < 64) {
                if (((i2 & 7) + (i2 >> 3)) % 2 == 1) {
                    c8395vE2 = c8395vE;
                    j = c8395vE2.a;
                } else {
                    c8395vE2 = c8395vE;
                    j = c8395vE2.b;
                }
                long j3 = j;
                boolean z3 = z;
                float f5 = f;
                float f6 = f2;
                float f7 = f5 + 0.5f;
                InterfaceC2990b30.e0(interfaceC2990b30, j3, e(f6, f5, i2, z3), AbstractC4986iW.a(f7, f7), 0.0f, null, 120);
                i2++;
                f2 = f6;
                f = f5;
                z = z3;
                c8395vE = c8395vE2;
            }
        } else {
            C7398rW2 c7398rW2H = interfaceC2990b30.H();
            long jC = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                LW1 lw1 = (LW1) c7398rW2H.P;
                if (z2) {
                    lw1.I(180.0f, R73.a(C2088Ub2.d(((C7398rW2) lw1.P).C()) / 2.0f, C2088Ub2.b(((C7398rW2) lw1.P).C()) / 2.0f));
                }
                C6613ob c6613ob = c8127uE.a;
                c8395vE = c8395vE3;
                z = z2;
                f = fD2;
                f2 = fD;
                try {
                    InterfaceC2990b30.j(interfaceC2990b30, c6613ob, 0L, Mf3.a(c6613ob.a.getWidth(), c8127uE.a.a.getHeight()), 0L, Mf3.a(AbstractC7404rY0.l(C2088Ub2.d(interfaceC2990b30.d())), AbstractC7404rY0.l(C2088Ub2.b(interfaceC2990b30.d()))), 0.0f, null, 3, 480);
                    AbstractC3708dj.p(c7398rW2H, jC);
                } catch (Throwable th) {
                    th = th;
                    j2 = jC;
                    c7398rW2 = c7398rW2H;
                    AbstractC3708dj.p(c7398rW2, j2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j2 = jC;
                c7398rW2 = c7398rW2H;
            }
        }
        C8395vE c8395vE4 = c8395vE;
        boolean z4 = z;
        float f8 = f;
        float f9 = f2;
        ZA2 za2 = new ZA2(0L, interfaceC2990b30.r0(f8 * 0.2f), C1794Rg0.V, null, 0L, null, 0, 0L, null, 16777209);
        int i3 = 0;
        while (true) {
            if (i3 >= 8) {
                break;
            }
            int i4 = ((z4 ? 7 : 0) * 8) + (z4 ? 7 - i3 : i3);
            long jE = e(f9, f8, i4, z4);
            int i5 = i4 & 7;
            float f10 = f9;
            C9550zY2.f(interfaceC2990b30, this.Q, String.valueOf((char) (i5 + 97)), R73.a((f8 * 0.8f) + C1935Sp1.e(jE), (0.7f * f8) + C1935Sp1.f(jE)), ZA2.b(za2, ((i4 >> 3) + i5) % 2 == 1 ? c8395vE4.c : c8395vE4.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214));
            int i6 = ((z4 ? i3 : 7 - i3) * 8) + (z4 ? 7 : 0);
            long jE2 = e(f10, f8, i6, z4);
            int i7 = i6 & 7;
            int i8 = i6 >> 3;
            C9550zY2.f(interfaceC2990b30, this.Q, String.valueOf((char) (i8 + 49)), R73.a((f8 * 0.06f) + C1935Sp1.e(jE2), (0.03f * f8) + C1935Sp1.f(jE2)), ZA2.b(za2, (i7 + i8) % 2 == 1 ? c8395vE4.c : c8395vE4.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214));
            i3++;
            f9 = f10;
        }
        float f11 = f9;
        EE ee = this;
        int i9 = ee.R;
        if (i9 != 0) {
            long j4 = GE.a;
            f3 = f11;
            InterfaceC2990b30.e0(interfaceC2990b30, j4, e(f11, f8, i9 & 63, z4), AbstractC4986iW.a(f8, f8), 0.0f, null, 120);
            InterfaceC2990b30.e0(interfaceC2990b30, j4, e(f3, f8, (i9 >> 6) & 63, z4), AbstractC4986iW.a(f8, f8), 0.0f, null, 120);
        } else {
            f3 = f11;
        }
        for (Map.Entry entry : ee.S.entrySet()) {
            InterfaceC2990b30.e0(interfaceC2990b30, ((C8427vM) entry.getValue()).a, e(f3, f8, ((Number) entry.getKey()).intValue(), z4), AbstractC4986iW.a(f8, f8), 0.0f, null, 120);
        }
        C8322uy1 c8322uy1 = ee.b0;
        if (c8322uy1.h() >= 0) {
            InterfaceC2990b30.e0(interfaceC2990b30, GE.b, e(f3, f8, c8322uy1.h(), z4), AbstractC4986iW.a(f8, f8), 0.0f, null, 120);
        }
        int i10 = ee.T;
        if (i10 >= 0) {
            long j5 = FG.d;
            float f12 = 0.62f * f8;
            InterfaceC2990b30.W(interfaceC2990b30, C0675Gm0.Q(AbstractC6820pM.i(new C8427vM(C8427vM.b(0.95f, j5)), new C8427vM(C8427vM.b(0.35f, j5)), new C8427vM(C8427vM.g)), c(f8, f3, i10, z4), f12, 8), f12, c(f8, f3, i10, z4), 120);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = ee.c0;
        C1935Sp1 c1935Sp1 = (C1935Sp1) interfaceC6123mk1.getValue();
        C8322uy1 c8322uy2 = ee.d0;
        if (c1935Sp1 != null) {
            int iH3 = c8322uy2.h();
            Integer numValueOf = Integer.valueOf(iH3);
            if (iH3 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iH = numValueOf.intValue();
            } else {
                iH = c8322uy1.h();
            }
        } else {
            iH = c8322uy1.h();
        }
        int i11 = iH;
        int[] iArr = ee.V;
        if (i11 >= 0) {
            Iterator it = ee.U.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if ((iIntValue & 63) == i11) {
                    int i12 = iIntValue >> 6;
                    int i13 = i12 & 63;
                    long j6 = ((i12 & 7) + (i13 >> 3)) % 2 == 1 ? c8395vE4.e : c8395vE4.f;
                    if (iArr[i13] != 0 || ((iIntValue >> 15) & 3) == 2) {
                        interfaceC2990b30.G(j6, f8 * 0.45f, (120 & 4) != 0 ? interfaceC2990b30.b0() : c(f8, f3, i13, z4), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f8 * 0.08f, 0.0f, 0, 0, null, 30), null, 3);
                    } else {
                        interfaceC2990b30.G(j6, f8 * 0.16f, (120 & 4) != 0 ? interfaceC2990b30.b0() : c(f8, f3, i13, z4), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    }
                    iArr = iArr;
                    i11 = i11;
                    c8322uy2 = c8322uy2;
                }
            }
        }
        int[] iArr2 = iArr;
        C8322uy1 c8322uy3 = c8322uy2;
        char c = 26214;
        C3710dj1 c3710dj1 = (C3710dj1) ee.e0.getValue();
        float fFloatValue = ((Number) ee.W.d()).floatValue();
        HashSet hashSet = new HashSet();
        if (c3710dj1 != null) {
            int i14 = c3710dj1.b;
            hashSet.add(Integer.valueOf((i14 >> 6) & 63));
            C5911ly1 c5911ly1D2 = GE.d(i14);
            if (c5911ly1D2 != null) {
                hashSet.add(c5911ly1D2.P);
            }
        }
        if (((C1935Sp1) interfaceC6123mk1.getValue()) != null && c8322uy3.h() >= 0) {
            hashSet.add(Integer.valueOf(c8322uy3.h()));
        }
        int i15 = 0;
        int i16 = 8;
        while (i15 < i16) {
            int i17 = 0;
            while (i17 < i16) {
                int i18 = ((z4 ? i15 : 7 - i15) * i16) + (z4 ? 7 - i17 : i17);
                int i19 = iArr2[i18];
                if (i19 != 0 && !hashSet.contains(Integer.valueOf(i18))) {
                    C0675Gm0.y(interfaceC2990b30, i19, e(f3, f8, i18, z4), f8, 0.0f, 0.0f, 0.0f, i18 == ee.X ? ((Number) ee.Y.d()).floatValue() * (-82.0f) : 0.0f, 112);
                }
                i17++;
                i16 = 8;
                c = c;
                hashSet = hashSet;
                interfaceC6123mk1 = interfaceC6123mk1;
                i15 = i15;
                fFloatValue = fFloatValue;
                ee = this;
            }
            i15++;
            i16 = 8;
            ee = this;
        }
        float f13 = fFloatValue;
        InterfaceC6123mk1 interfaceC6123mk2 = interfaceC6123mk1;
        float f14 = 1.0f;
        if (c3710dj1 != null) {
            int i20 = c3710dj1.b;
            int i21 = i20 >> 6;
            int i22 = i21 & 63;
            if (c3710dj1.c != 0) {
                int i23 = ((i20 >> 15) & 3) == 2 ? (((i20 & 63) >> 3) * 8) + (i21 & 7) : i22;
                float f15 = f13;
                float fH = AbstractC9316yf3.h(1.0f - (1.4f * f15), 0.0f, 1.0f);
                if (fH > 0.0f) {
                    C0675Gm0.y(interfaceC2990b30, c3710dj1.c, e(f3, f8, i23, z4), f8, fH, (fH * 0.25f) + 0.75f, 0.0f, 0.0f, 192);
                }
                if (f15 > 0.55f) {
                    float f16 = (f15 - 0.55f) / 0.45f;
                    float f17 = f14 - f16;
                    int i24 = i23;
                    interfaceC2990b30.G(C8427vM.b(0.55f * f17, FG.j), AbstractC6494o8.r(f16, 0.45f, 0.25f, f8), (120 & 4) != 0 ? interfaceC2990b30.b0() : c(f8, f3, i24, z4), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2((0.07f * f8 * f17) + f14, 0.0f, 0, 0, null, 30), null, 3);
                    int i25 = 0;
                    int i26 = 8;
                    while (i25 < i26) {
                        double d = (((double) i25) * 6.283185307179586d) / ((double) i26);
                        float fR = AbstractC6494o8.r(f16, 0.35f, 0.3f, f8);
                        long jC2 = c(f8, f3, i24, z4);
                        float f18 = f16;
                        double d2 = fR;
                        interfaceC2990b30.G(C8427vM.b(f17 * 0.8f, FG.j), f8 * 0.035f, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C1935Sp1.e(jC2) + ((float) (Math.cos(d) * d2)), C1935Sp1.f(jC2) + ((float) (Math.sin(d) * d2))), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        i25++;
                        i26 = 8;
                        f16 = f18;
                        f17 = f17;
                        f15 = f15;
                    }
                    f13 = f15;
                    i = i26;
                } else {
                    f13 = f15;
                }
                int i27 = i22;
                f4 = f13;
                C0675Gm0.y(interfaceC2990b30, iArr2[i27], GE.c(f4, e(f3, f8, i20 & 63, z4), e(f3, f8, i27, z4)), f8, 0.0f, 0.0f, ((float) Math.sin(((double) f4) * 3.141592653589793d)) * 0.35f, 0.0f, 176);
                c5911ly1D = GE.d(i20);
                if (c5911ly1D != null) {
                    int iIntValue2 = ((Number) c5911ly1D.O).intValue();
                    int iIntValue3 = ((Number) c5911ly1D.P).intValue();
                    C0675Gm0.y(interfaceC2990b30, iArr2[iIntValue3], GE.c(f4, e(f3, f8, iIntValue2, z4), e(f3, f8, iIntValue3, z4)), f8, 0.0f, 0.0f, 0.0f, 0.0f, 240);
                }
            } else {
                i22 = i22;
                i20 = i20;
                f14 = 1.0f;
            }
            i = 8;
            int i28 = i22;
            f4 = f13;
            C0675Gm0.y(interfaceC2990b30, iArr2[i28], GE.c(f4, e(f3, f8, i20 & 63, z4), e(f3, f8, i28, z4)), f8, 0.0f, 0.0f, ((float) Math.sin(((double) f4) * 3.141592653589793d)) * 0.35f, 0.0f, 176);
            c5911ly1D = GE.d(i20);
            if (c5911ly1D != null) {
                int iIntValue4 = ((Number) c5911ly1D.O).intValue();
                int iIntValue5 = ((Number) c5911ly1D.P).intValue();
                C0675Gm0.y(interfaceC2990b30, iArr2[iIntValue5], GE.c(f4, e(f3, f8, iIntValue4, z4), e(f3, f8, iIntValue5, z4)), f8, 0.0f, 0.0f, 0.0f, 0.0f, 240);
            }
        } else {
            f14 = 1.0f;
            i = 8;
        }
        for (C2665Zq c2665Zq : this.Z) {
            C1935Sp1 c1935Sp2 = new C1935Sp1(c(f8, f3, Integer.valueOf(c2665Zq.a).intValue(), z4));
            long j7 = new C1935Sp1(c(f8, f3, Integer.valueOf(c2665Zq.b).intValue(), z4)).a;
            float f19 = C1935Sp1.f(j7);
            long j8 = c1935Sp2.a;
            float fAtan2 = (float) Math.atan2(f19 - C1935Sp1.f(j8), C1935Sp1.e(j7) - C1935Sp1.e(j8));
            if (((float) Math.hypot(C1935Sp1.e(j7) - C1935Sp1.e(j8), C1935Sp1.f(j7) - C1935Sp1.f(j8))) >= f14) {
                float f20 = 0.42f * f8;
                double d3 = fAtan2;
                interfaceC2990b30.y(c2665Zq.c, R73.a((((float) Math.cos(d3)) * f8 * 0.18f) + C1935Sp1.e(j8), (((float) Math.sin(d3)) * f8 * 0.18f) + C1935Sp1.f(j8)), R73.a(C1935Sp1.e(j7) - ((((float) Math.cos(d3)) * f20) * 0.8f), C1935Sp1.f(j7) - ((((float) Math.sin(d3)) * f20) * 0.8f)), f8 * 0.17f, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                C1461Ob c1461ObA = AbstractC7148qa3.a();
                c1461ObA.i(C1935Sp1.e(j7), C1935Sp1.f(j7));
                double d4 = fAtan2 - 0.5f;
                c1461ObA.h(C1935Sp1.e(j7) - (((float) Math.cos(d4)) * f20), C1935Sp1.f(j7) - (((float) Math.sin(d4)) * f20));
                double d5 = fAtan2 + 0.5f;
                c1461ObA.h(C1935Sp1.e(j7) - (((float) Math.cos(d5)) * f20), C1935Sp1.f(j7) - (((float) Math.sin(d5)) * f20));
                c1461ObA.e();
                InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, c2665Zq.c, null, 60);
            }
            i = i;
            f3 = f3;
            z4 = z4;
        }
        float f21 = f3;
        int i29 = i;
        C1935Sp1 c1935Sp3 = (C1935Sp1) interfaceC6123mk2.getValue();
        if (c1935Sp3 != null && c8322uy3.h() >= 0) {
            long j9 = c1935Sp3.a;
            int iE = (int) ((C1935Sp1.e(j9) - f21) / f8);
            int iF = (int) ((C1935Sp1.f(j9) - f21) / f8);
            if (iE >= 0 && iE < i29 && iF >= 0 && iF < i29) {
                InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b(0.35f, FG.c), R73.a((iE * f8) + f21, (iF * f8) + f21), AbstractC4986iW.a(f8, f8), 0.0f, new C8279un2(f8 * 0.06f, 0.0f, 0, 0, null, 30), 104);
            }
            C0675Gm0.y(interfaceC2990b30, iArr2[c8322uy3.h()], R73.a(C1935Sp1.e(j9) - (f8 * 0.6f), C1935Sp1.f(j9) - (f8 * 0.85f)), f8 * 1.2f, 0.0f, 0.0f, ((Number) this.a0.d()).floatValue(), 0.0f, 176);
        }
        return UG2.a;
    }
}
