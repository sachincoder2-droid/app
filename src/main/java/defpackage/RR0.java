package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class RR0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ FT0 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ C2505Yc R;
    public final /* synthetic */ C8720wS0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ C8590vy1 X;
    public final /* synthetic */ C8322uy1 Y;
    public final /* synthetic */ InterfaceC2232Vl2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RR0(FT0 ft0, long j, C2505Yc c2505Yc, C8720wS0 c8720wS0, int i, List list, int i2, int i3, C8590vy1 c8590vy1, C8322uy1 c8322uy1, C9184yA0 c9184yA0) {
        super(1);
        this.P = ft0;
        this.Q = j;
        this.R = c2505Yc;
        this.S = c8720wS0;
        this.T = i;
        this.U = list;
        this.V = i2;
        this.W = i3;
        this.X = c8590vy1;
        this.Y = c8322uy1;
        this.Z = c9184yA0;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x05ed  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int iH;
        boolean z;
        float f;
        C5911ly1 c5911ly1A;
        float f2;
        float fSin;
        C5911ly1 c5911ly1A2;
        int i;
        C5911ly1 c5911ly1;
        int i2;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fD = C2088Ub2.d(interfaceC2990b30.d()) / 15.0f;
        int i3 = this.W;
        PR0 pr0 = new PR0(fD, i3);
        int i4 = i3;
        InterfaceC2990b30.e0(interfaceC2990b30, AbstractC8452vS0.a, 0L, AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d())), 0.0f, null, 120);
        FT0 ft0 = this.P;
        Set setT0 = AbstractC6552oM.t0(C6718oz0.f(ft0.a));
        C5954m70 c5954m70 = ZR0.W;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            ZR0 zr0 = (ZR0) c2974b0K.next();
            C5911ly1 c5911ly1C = AbstractC3097bS0.c(zr0);
            float fIntValue = ((Number) c5911ly1C.O).intValue();
            float fIntValue2 = ((Number) c5911ly1C.P).intValue();
            C1935Sp1 c1935Sp1 = (C1935Sp1) pr0.j(Float.valueOf(fIntValue), Float.valueOf(fIntValue2));
            C1935Sp1 c1935Sp2 = (C1935Sp1) pr0.j(Float.valueOf(fIntValue + 6.0f), Float.valueOf(fIntValue2 + 6.0f));
            long j = c1935Sp1.a;
            float fE = C1935Sp1.e(j);
            long j2 = c1935Sp2.a;
            long jA = R73.a(Math.min(fE, C1935Sp1.e(j2)), Math.min(C1935Sp1.f(j), C1935Sp1.f(j2)));
            float f3 = 6 * fD;
            Set set = setT0;
            FT0 ft1 = ft0;
            InterfaceC2990b30.e0(interfaceC2990b30, setT0.contains(zr0) ? AbstractC8452vS0.b(zr0) : C8427vM.b(0.35f, AbstractC8452vS0.b(zr0)), jA, AbstractC4986iW.a(f3, f3), 0.0f, null, 120);
            long j3 = C8427vM.d;
            float f4 = fD * 0.8f;
            long jI = C1935Sp1.i(jA, R73.a(f4, f4));
            float f5 = 4.4f * fD;
            long jA2 = AbstractC4986iW.a(f5, f5);
            float f6 = fD * 0.5f;
            int i5 = i4;
            PR0 pr1 = pr0;
            InterfaceC2990b30.d0(interfaceC2990b30, j3, jI, jA2, AbstractC6923pj1.a(f6, f6), null, 240);
            for (int i6 = 0; i6 < 4; i6++) {
                C5911ly1 c5911ly1A3 = AbstractC3097bS0.a(zr0, -1, i6);
                float fFloatValue = ((Number) c5911ly1A3.O).floatValue();
                float fFloatValue2 = ((Number) c5911ly1A3.P).floatValue();
                float f7 = fD * 0.55f;
                interfaceC2990b30.G(C8427vM.b(0.45f, C8427vM.b(0.18f, AbstractC8452vS0.b(zr0))), f7, (120 & 4) != 0 ? interfaceC2990b30.b0() : ((C1935Sp1) pr1.j(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).a, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                interfaceC2990b30.G(C8427vM.b(0.35f, AbstractC8452vS0.a(zr0)), f7, (120 & 4) != 0 ? interfaceC2990b30.b0() : ((C1935Sp1) pr1.j(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).a, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fD * 0.05f, 0.0f, 0, 0, null, 30), null, 3);
            }
            pr0 = pr1;
            setT0 = set;
            i4 = i5;
            ft0 = ft1;
        }
        FT0 ft2 = ft0;
        int i7 = i4;
        PR0 pr2 = pr0;
        ListIterator listIterator = AbstractC3097bS0.a.listIterator(0);
        int i8 = 0;
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            Object obj2 = null;
            if (!c2042Tq0.hasNext()) {
                C5954m70 c5954m71 = ZR0.W;
                C2974b0 c2974b0K2 = AbstractC0707Gu0.k(c5954m71, c5954m71);
                while (c2974b0K2.hasNext()) {
                    ZR0 zr1 = (ZR0) c2974b0K2.next();
                    for (C5911ly1 c5911ly2 : AbstractC3097bS0.b(zr1)) {
                        XR0.c(pr2, interfaceC2990b30, fD, ((Number) c5911ly2.O).intValue(), ((Number) c5911ly2.P).intValue(), AbstractC8452vS0.b(zr1));
                    }
                }
                C1935Sp1 c1935Sp3 = (C1935Sp1) pr2.j(Float.valueOf(7.5f), Float.valueOf(7.5f));
                C5954m70 c5954m72 = ZR0.W;
                C2974b0 c2974b0K3 = AbstractC0707Gu0.k(c5954m72, c5954m72);
                while (c2974b0K3.hasNext()) {
                    ZR0 zr2 = (ZR0) c2974b0K3.next();
                    int iOrdinal = zr2.ordinal();
                    if (iOrdinal == 0) {
                        c5911ly1 = new C5911ly1(new C5911ly1(Float.valueOf(6.0f), Float.valueOf(6.0f)), new C5911ly1(Float.valueOf(9.0f), Float.valueOf(6.0f)));
                    } else if (iOrdinal == 1) {
                        c5911ly1 = new C5911ly1(new C5911ly1(Float.valueOf(6.0f), Float.valueOf(6.0f)), new C5911ly1(Float.valueOf(6.0f), Float.valueOf(9.0f)));
                    } else if (iOrdinal == 2) {
                        c5911ly1 = new C5911ly1(new C5911ly1(Float.valueOf(6.0f), Float.valueOf(9.0f)), new C5911ly1(Float.valueOf(9.0f), Float.valueOf(9.0f)));
                    } else {
                        if (iOrdinal != 3) {
                            throw new C6288nN();
                        }
                        c5911ly1 = new C5911ly1(new C5911ly1(Float.valueOf(9.0f), Float.valueOf(6.0f)), new C5911ly1(Float.valueOf(9.0f), Float.valueOf(9.0f)));
                    }
                    C5911ly1 c5911ly3 = (C5911ly1) c5911ly1.O;
                    C5911ly1 c5911ly4 = (C5911ly1) c5911ly1.P;
                    C1461Ob c1461ObA = AbstractC7148qa3.a();
                    C1935Sp1 c1935Sp4 = (C1935Sp1) pr2.j(c5911ly3.O, c5911ly3.P);
                    C1935Sp1 c1935Sp5 = (C1935Sp1) pr2.j(c5911ly4.O, c5911ly4.P);
                    long j4 = c1935Sp4.a;
                    c1461ObA.i(C1935Sp1.e(j4), C1935Sp1.f(j4));
                    long j5 = c1935Sp5.a;
                    c1461ObA.h(C1935Sp1.e(j5), C1935Sp1.f(j5));
                    long j6 = c1935Sp3.a;
                    c1461ObA.h(C1935Sp1.e(j6), C1935Sp1.f(j6));
                    c1461ObA.e();
                    InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, AbstractC8452vS0.b(zr2), null, 60);
                    InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, C8427vM.b(0.35f, AbstractC8452vS0.b), new C8279un2(fD * 0.03f, 0.0f, 0, 0, null, 30), 52);
                }
                int i9 = 0;
                int i10 = -1;
                InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b(0.6f, AbstractC8452vS0.b), 0L, AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d())), 0.0f, new C8279un2(fD * 0.08f, 0.0f, 0, 0, null, 30), 104);
                boolean z2 = this.X.h() != this.Q;
                float fFloatValue3 = z2 ? 0.0f : ((Number) this.R.d()).floatValue();
                C8720wS0 c8720wS0 = this.S;
                if (!z2 || c8720wS0 == null) {
                    iH = this.Y.h();
                } else {
                    C7916tS0 c7916tS0 = C7916tS0.a;
                    iH = (int) C7916tS0.a(c8720wS0);
                }
                if (c8720wS0 == null || fFloatValue3 >= iH) {
                    c8720wS0 = null;
                }
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                FT0 ft3 = ft2;
                while (i11 < ft3.a) {
                    ZR0 zr0C = ft3.c(i11);
                    int i12 = i9;
                    int i13 = 4;
                    while (i12 < i13) {
                        int iJ = ft3.j(i11, i12);
                        if (c8720wS0 != null) {
                            C8184uS0 c8184uS0 = c8720wS0.b;
                            if (c8184uS0.c) {
                                arrayList = arrayList;
                                fD = fD;
                                c5911ly1A = null;
                                f2 = 0.0f;
                            } else {
                                int i14 = c8720wS0.d;
                                int i15 = c8720wS0.c;
                                int i16 = i15 == i10 ? 1 : i14 - i15;
                                float f8 = i16 * 150.0f;
                                int i17 = c8184uS0.b;
                                int i18 = c8720wS0.a;
                                if (i11 == i18 && i12 == i17 && fFloatValue3 < f8) {
                                    int i19 = AbstractC9316yf3.i((int) (fFloatValue3 / 150.0f), 0, i16 - 1);
                                    float f9 = (fFloatValue3 - (i19 * 150.0f)) / 150.0f;
                                    if (i15 == -1) {
                                        i = -1;
                                        c5911ly1A2 = AbstractC3097bS0.a(zr0C, -1, i12);
                                    } else {
                                        c5911ly1A2 = AbstractC3097bS0.a(zr0C, i15 + i19, i12);
                                        i = -1;
                                    }
                                    C5911ly1 c5911ly1A4 = i15 == i ? AbstractC3097bS0.a(zr0C, 0, i12) : AbstractC3097bS0.a(zr0C, i15 + i19 + 1, i12);
                                    Number number = (Number) c5911ly1A2.O;
                                    Float fValueOf = Float.valueOf(((((Number) c5911ly1A4.O).floatValue() - number.floatValue()) * f9) + number.floatValue());
                                    Number number2 = (Number) c5911ly1A2.P;
                                    c5911ly1A = new C5911ly1(fValueOf, Float.valueOf(((((Number) c5911ly1A4.P).floatValue() - number2.floatValue()) * f9) + number2.floatValue()));
                                    fSin = ((float) Math.sin(((double) f9) * 3.141592653589793d)) * 0.35f;
                                } else {
                                    arrayList = arrayList;
                                    c5911ly1A = null;
                                    fSin = 0.0f;
                                }
                                if (c8720wS0.e.contains(new C5911ly1(Integer.valueOf(i11), Integer.valueOf(i12)))) {
                                    C3348cO0 c3348cO0 = AbstractC3097bS0.a;
                                    C5911ly1 c5911ly1A5 = AbstractC3097bS0.a(ft3.c(i18), i14, i17);
                                    C5911ly1 c5911ly1A6 = AbstractC3097bS0.a(zr0C, -1, i12);
                                    if (fFloatValue3 < f8) {
                                        c5911ly1A = c5911ly1A5;
                                    } else {
                                        float fH = AbstractC9316yf3.h((fFloatValue3 - f8) / 520, 0.0f, 1.0f);
                                        Number number3 = (Number) c5911ly1A5.O;
                                        Float fValueOf2 = Float.valueOf(((((Number) c5911ly1A6.O).floatValue() - number3.floatValue()) * fH) + number3.floatValue());
                                        Number number4 = (Number) c5911ly1A5.P;
                                        c5911ly1A = new C5911ly1(fValueOf2, Float.valueOf(((((Number) c5911ly1A6.P).floatValue() - number4.floatValue()) * fH) + number4.floatValue()));
                                    }
                                    if (fFloatValue3 >= f8) {
                                        fSin = ((float) Math.sin(((double) AbstractC9316yf3.h((fFloatValue3 - f8) / 520, 0.0f, 1.0f)) * 3.141592653589793d)) * 0.8f;
                                    }
                                }
                                f2 = fSin;
                            }
                        } else {
                            arrayList = arrayList;
                            fD = fD;
                            c5911ly1A = null;
                            f2 = 0.0f;
                        }
                        if (c5911ly1A == null) {
                            c5911ly1A = AbstractC3097bS0.a(zr0C, iJ, i12);
                        }
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new QR0(((Number) c5911ly1A.O).floatValue(), ((Number) c5911ly1A.P).floatValue(), f2, i11, i12));
                        i12++;
                        arrayList = arrayList2;
                        interfaceC2990b30 = interfaceC2990b30;
                        fD = fD;
                        i13 = 4;
                        i10 = -1;
                    }
                    i11++;
                    i9 = 0;
                    i10 = -1;
                }
                ArrayList arrayList3 = arrayList;
                InterfaceC2990b30 interfaceC2990b31 = interfaceC2990b30;
                float f10 = fD;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : arrayList3) {
                    QR0 qr0 = (QR0) obj3;
                    float f11 = 4;
                    C5911ly1 c5911ly5 = new C5911ly1(Integer.valueOf((int) (qr0.c * f11)), Integer.valueOf((int) (qr0.d * f11)));
                    Object arrayList4 = linkedHashMap.get(c5911ly5);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(c5911ly5, arrayList4);
                    }
                    ((List) arrayList4).add(obj3);
                }
                int i20 = this.T;
                Set setT1 = i20 >= 0 ? AbstractC6552oM.t0(this.U) : V50.O;
                Iterator it = AbstractC6552oM.k0(arrayList3, new C6793pF0(8)).iterator();
                while (it.hasNext()) {
                    QR0 qr1 = (QR0) it.next();
                    float f12 = 4;
                    Integer numValueOf = Integer.valueOf((int) (qr1.c * f12));
                    float f13 = qr1.d;
                    List list = (List) linkedHashMap.get(new C5911ly1(numValueOf, Integer.valueOf((int) (f12 * f13))));
                    if (list == null) {
                        list = Q50.O;
                    }
                    int iIndexOf = list.indexOf(qr1);
                    int size = list.size();
                    float f14 = qr1.e;
                    char c = (size <= 1 || f14 != 0.0f) ? (char) 0 : (char) 18350;
                    double d = size > 1 ? (((double) iIndexOf) * 6.283185307179586d) / ((double) size) : 0.0d;
                    float fSin2 = (qr1.c + (size > 1 ? (float) (Math.sin(d) * ((double) c)) : 0.0f)) - f14;
                    float fCos = f13 + (size > 1 ? (float) (Math.cos(d) * ((double) c)) : 0.0f);
                    int i21 = i7;
                    int i22 = 0;
                    while (i22 < i21) {
                        i22++;
                        float f15 = fCos;
                        fCos = 15.0f - fSin2;
                        fSin2 = f15;
                    }
                    long jA3 = R73.a(fCos * f10, fSin2 * f10);
                    float fR = AbstractC6494o8.r(f14, 0.25f, 1.0f, ((size <= 1 || f14 != 0.0f) ? 0.4f : 0.33f) * f10);
                    int i23 = qr1.a;
                    ZR0 zr0C2 = ft3.c(i23);
                    int i24 = qr1.b;
                    if (i23 == i20 && setT1.contains(Integer.valueOf(i24))) {
                        long j7 = C8427vM.d;
                        C9184yA0 c9184yA0 = (C9184yA0) this.Z;
                        z = false;
                        f = fR;
                        interfaceC2990b31.G(C8427vM.b((((Number) c9184yA0.R.getValue()).floatValue() * 0.5f) + 0.35f, j7), ((((Number) c9184yA0.R.getValue()).floatValue() * 0.25f) + 1.35f) * fR, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                        interfaceC2990b31.G(C8427vM.b(((Number) c9184yA0.R.getValue()).floatValue() * 0.6f, AbstractC8452vS0.a(zr0C2)), ((((Number) c9184yA0.R.getValue()).floatValue() * 0.25f) + 1.35f) * f, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f10 * 0.06f, 0.0f, 0, 0, null, 30), null, 3);
                    } else {
                        z = false;
                        f = fR;
                    }
                    int i25 = i24 + 1;
                    boolean z3 = i23 == this.V ? true : z;
                    float f16 = f * 0.12f;
                    float f17 = f;
                    interfaceC2990b31.G(C8427vM.b(0.22f, C8427vM.b), f17, (120 & 4) != 0 ? interfaceC2990b31.b0() : C1935Sp1.i(jA3, R73.a(f16, f * 0.18f)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    interfaceC2990b31.G(AbstractC8452vS0.a(zr0C2), f17, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    interfaceC2990b31.G(AbstractC8452vS0.b(zr0C2), f * 0.82f, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    long j8 = C8427vM.d;
                    int i26 = i20;
                    Set set2 = setT1;
                    interfaceC2990b31.G(C8427vM.b(0.85f, j8), f * 0.52f, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    float f18 = -f;
                    interfaceC2990b31.G(C8427vM.b(0.35f, j8), f * 0.3f, (120 & 4) != 0 ? interfaceC2990b31.b0() : C1935Sp1.i(jA3, R73.a(f18 * 0.35f, f18 * 0.38f)), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    if (z3) {
                        interfaceC2990b31.G(j8, f * 1.02f, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA3, 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(f16, 0.0f, 0, 0, null, 30), null, 3);
                    }
                    Paint paint = (Paint) XR0.a.getValue();
                    paint.setColor(Qh3.n(AbstractC8452vS0.a(zr0C2)));
                    paint.setTextSize(f * 0.9f);
                    InterfaceC3024bA interfaceC3024bAT = interfaceC2990b31.H().t();
                    Canvas canvas = R9.a;
                    ((Q9) interfaceC3024bAT).a.drawText(String.valueOf(i25), C1935Sp1.e(jA3), (0.32f * f) + C1935Sp1.f(jA3), paint);
                    i7 = i21;
                    linkedHashMap = linkedHashMap;
                    it = it;
                    ft3 = ft3;
                    i20 = i26;
                    setT1 = set2;
                }
                return UG2.a;
            }
            Object next = c2042Tq0.next();
            int i27 = i8 + 1;
            if (i8 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C5911ly1 c5911ly6 = (C5911ly1) next;
            int iIntValue = ((Number) c5911ly6.O).intValue();
            int iIntValue2 = ((Number) c5911ly6.P).intValue();
            for (Object obj4 : ZR0.W) {
                if (((ZR0) obj4).ordinal() * 13 == i8) {
                    obj2 = obj4;
                    break;
                }
            }
            ZR0 zr3 = (ZR0) obj2;
            XR0.c(pr2, interfaceC2990b30, fD, iIntValue, iIntValue2, zr3 != null ? AbstractC8452vS0.b(zr3) : C8427vM.d);
            if (FT0.g.contains(Integer.valueOf(i8))) {
                Float fValueOf3 = Float.valueOf(iIntValue + 0.5f);
                i2 = iIntValue2;
                XR0.d(interfaceC2990b30, ((C1935Sp1) pr2.j(fValueOf3, Float.valueOf(i2 + 0.5f))).a, fD * 0.34f, C8427vM.b(0.55f, AbstractC8452vS0.b));
            } else {
                i2 = iIntValue2;
            }
            if (zr3 != null) {
                XR0.d(interfaceC2990b30, ((C1935Sp1) pr2.j(Float.valueOf(iIntValue + 0.5f), Float.valueOf(i2 + 0.5f))).a, fD * 0.3f, C8427vM.b(0.9f, C8427vM.d));
            }
            i8 = i27;
        }
    }
}
