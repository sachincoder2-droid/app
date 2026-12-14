package defpackage;

import androidx.compose.foundation.layout.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: gJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4399gJ0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4399gJ0(C2234Vm0 c2234Vm0, InterfaceC3170bi1 interfaceC3170bi1, DJ0 dj0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, C6060mX c6060mX, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(2);
        this.W = c2234Vm0;
        this.X = interfaceC3170bi1;
        this.Y = dj0;
        this.R = interfaceC1967Sx1;
        this.Q = z;
        this.T = interfaceC7451ri;
        this.U = interfaceC6916pi;
        this.Z = c6060mX;
        this.S = z2;
        this.a0 = interfaceC0139Bi0;
        this.V = i;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x0665  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        float fB;
        long jA;
        long j;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        C7616sK0 c7616sK0;
        List arrayList;
        float f;
        int i8;
        ArrayList arrayList2;
        int i9;
        boolean z;
        List arrayList3;
        UJ0 uj0;
        boolean z2;
        C6813pK0 c6813pK0;
        InterfaceC4802ho2 interfaceC4802ho2;
        C7348rK0 c7348rK0;
        int[] iArr;
        XB0 xb0;
        int i10;
        C7616sK0 c7616sK1;
        float f2;
        C7616sK0 c7616sK2;
        Object obj3;
        int i11;
        Object obj4;
        int iMin;
        int i12;
        C7616sK0 c7616sK3;
        Object obj5;
        int i13;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC2899ah3.a((C2234Vm0) this.W, (InterfaceC3170bi1) this.X, (DJ0) this.Y, (InterfaceC1967Sx1) this.R, this.Q, (InterfaceC7451ri) this.T, (InterfaceC6916pi) this.U, (C6060mX) this.Z, this.S, (InterfaceC0139Bi0) this.a0, (C7639sQ) obj, Gf3.e(this.V | 1));
                return UG2.a;
            case 1:
                UJ0 uj1 = (UJ0) obj;
                long j2 = ((C5772lS) obj2).a;
                C9224yK0 c9224yK0 = (C9224yK0) this.W;
                c9224yK0.s.getValue();
                boolean z3 = c9224yK0.b || uj1.P.u();
                EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
                EnumC1855Rv1 enumC1855Rv2 = EnumC1855Rv1.O;
                boolean z4 = this.Q;
                Zg3.c(j2, z4 ? enumC1855Rv2 : enumC1855Rv1);
                InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) this.R;
                int iV = z4 ? uj1.P.V(interfaceC1967Sx1.a(uj1.P.getLayoutDirection())) : uj1.P.V(a.g(interfaceC1967Sx1, uj1.P.getLayoutDirection()));
                int iV2 = z4 ? uj1.P.V(interfaceC1967Sx1.b(uj1.P.getLayoutDirection())) : uj1.P.V(a.f(interfaceC1967Sx1, uj1.P.getLayoutDirection()));
                int iV3 = uj1.P.V(interfaceC1967Sx1.d());
                float fC = interfaceC1967Sx1.c();
                InterfaceC4802ho2 interfaceC4802ho3 = uj1.P;
                int iV4 = interfaceC4802ho3.V(fC);
                int i14 = iV3 + iV4;
                int i15 = iV + iV2;
                int i16 = z4 ? i14 : i15;
                boolean z5 = this.S;
                if (z4 && !z5) {
                    iV2 = iV3;
                } else if (z4 && z5) {
                    iV2 = iV4;
                } else if (!z4 && !z5) {
                    iV2 = iV;
                }
                int i17 = i16 - iV2;
                long jO = AbstractC5848li3.o(j2, -i15, -i14);
                C6277nK0 c6277nK0 = (C6277nK0) ((InterfaceC0035Ai0) this.X).a();
                GJ0 gj0 = c6277nK0.c;
                int i18 = iV2;
                int i19 = C5772lS.i(jO);
                int iH = C5772lS.h(jO);
                gj0.a.i(i19);
                gj0.b.i(iH);
                InterfaceC6916pi interfaceC6916pi = (InterfaceC6916pi) this.U;
                InterfaceC7451ri interfaceC7451ri = (InterfaceC7451ri) this.T;
                if (z4) {
                    if (interfaceC7451ri == null) {
                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                    }
                    fB = interfaceC7451ri.b();
                } else {
                    if (interfaceC6916pi == null) {
                        throw new IllegalArgumentException("null horizontalAlignment when isVertical == false".toString());
                    }
                    fB = interfaceC6916pi.b();
                }
                int iV5 = interfaceC4802ho3.V(fB);
                int i20 = c6277nK0.b.c().P;
                int iH2 = z4 ? C5772lS.h(j2) - i14 : C5772lS.i(j2) - i15;
                if (!z5 || iH2 > 0) {
                    jA = Kf3.a(iV, iV3);
                } else {
                    if (!z4) {
                        iV += iH2;
                    }
                    if (z4) {
                        iV3 += iH2;
                    }
                    jA = Kf3.a(iV, iV3);
                }
                C9224yK0 c9224yK1 = c9224yK0;
                C6813pK0 c6813pK1 = new C6813pK0(jO, this.Q, c6277nK0, uj1, i20, iV5, (W8) this.Z, (C1309Mp) this.a0, this.S, i18, i17, jA, (C9224yK0) this.W);
                AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
                AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
                try {
                    C8148uJ0 c8148uJ0 = c9224yK1.d;
                    int iH3 = c8148uJ0.b.h();
                    int iB = AbstractC5575kh3.b(iH3, c6277nK0, c8148uJ0.e);
                    if (iH3 != iB) {
                        c8148uJ0.b.i(iB);
                        c8148uJ0.f.c(iH3);
                    }
                    int iH4 = c8148uJ0.c.h();
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                    List listA = AbstractC4505gh3.a(c6277nK0, c9224yK1.r, c9224yK1.o);
                    float fFloatValue = (interfaceC4802ho3.u() || !z3) ? c9224yK1.h : ((Number) c9224yK1.w.P.getValue()).floatValue();
                    boolean zU = interfaceC4802ho3.u();
                    C7348rK0 c7348rK1 = c9224yK1.c;
                    if (i18 < 0) {
                        throw new IllegalArgumentException("invalid beforeContentPadding".toString());
                    }
                    if (i17 < 0) {
                        throw new IllegalArgumentException("invalid afterContentPadding".toString());
                    }
                    Q50 q50 = Q50.O;
                    R50 r50 = R50.O;
                    androidx.compose.foundation.lazy.layout.a aVar = c9224yK1.n;
                    WU wu = (WU) this.Y;
                    if (i20 <= 0) {
                        int iK = C5772lS.k(jO);
                        int iJ = C5772lS.j(jO);
                        aVar.c(iK, iJ, new ArrayList(), (C0991Jn0) c6277nK0.d, c6813pK1, zU, 1, z3, 0, 0);
                        if (!zU) {
                            aVar.b();
                            if (!C3568dC0.a(0L, 0L)) {
                                iK = AbstractC5848li3.h((int) 0, jO);
                                iJ = AbstractC5848li3.g((int) 0, jO);
                            }
                        }
                        c7348rK0 = new C7348rK0(null, 0, false, 0.0f, interfaceC4802ho3.q(AbstractC5848li3.h(iK + i15, j2), AbstractC5848li3.g(iJ + i14, j2), r50, C7872tH0.Z), 0.0f, false, (C3639dU) wu, uj1, c6813pK1.c, q50, -i18, iH2 + i17, 0, z4 ? enumC1855Rv2 : enumC1855Rv1, i17, iV5);
                        interfaceC4802ho2 = interfaceC4802ho3;
                    } else {
                        if (iB >= i20) {
                            iB = i20 - 1;
                            iH4 = 0;
                        }
                        int iRound = Math.round(fFloatValue);
                        int i21 = iH4 - iRound;
                        if (iB == 0 && i21 < 0) {
                            iRound += i21;
                            i21 = 0;
                        }
                        C8791wi c8791wi = new C8791wi();
                        int i22 = -i18;
                        int i23 = iB;
                        int i24 = i22 + (iV5 < 0 ? iV5 : 0);
                        int i25 = i21 + i24;
                        int iMax = 0;
                        while (true) {
                            j = c6813pK1.c;
                            if (i25 < 0 && i23 > 0) {
                                C9224yK0 c9224yK2 = c9224yK1;
                                int i26 = i23 - 1;
                                C7616sK0 c7616sK0A = c6813pK1.a(i26, j);
                                c8791wi.add(0, c7616sK0A);
                                iMax = Math.max(iMax, c7616sK0A.p);
                                i25 += c7616sK0A.o;
                                i23 = i26;
                                c9224yK1 = c9224yK2;
                            }
                        }
                        C9224yK0 c9224yK3 = c9224yK1;
                        if (i25 < i24) {
                            iRound += i25;
                            i25 = i24;
                        }
                        int i27 = iRound;
                        int i28 = i25 - i24;
                        int i29 = iH2 + i17;
                        int i30 = iMax;
                        int i31 = i29 >= 0 ? i29 : 0;
                        int i32 = -i28;
                        int i33 = i28;
                        int i34 = i23;
                        int i35 = 0;
                        boolean z6 = false;
                        while (i35 < c8791wi.Q) {
                            if (i32 >= i31) {
                                c8791wi.e(i35);
                                z6 = true;
                            } else {
                                i34++;
                                i32 += ((C7616sK0) c8791wi.get(i35)).o;
                                i35++;
                            }
                        }
                        int i36 = i32;
                        int iMax2 = i30;
                        boolean z7 = z6;
                        int i37 = i34;
                        while (i37 < i20 && (i36 < i31 || i36 <= 0 || c8791wi.isEmpty())) {
                            int i38 = i31;
                            C7616sK0 c7616sK0A2 = c6813pK1.a(i37, j);
                            C7348rK0 c7348rK2 = c7348rK1;
                            int i39 = c7616sK0A2.o;
                            i36 += i39;
                            if (i36 <= i24) {
                                i13 = i24;
                                if (i37 != i20 - 1) {
                                    i33 -= i39;
                                    i23 = i37 + 1;
                                    z7 = true;
                                }
                                i37++;
                                i31 = i38;
                                c7348rK1 = c7348rK2;
                                i24 = i13;
                            } else {
                                i13 = i24;
                            }
                            int iMax3 = Math.max(iMax2, c7616sK0A2.p);
                            c8791wi.h(c7616sK0A2);
                            iMax2 = iMax3;
                            i37++;
                            i31 = i38;
                            c7348rK1 = c7348rK2;
                            i24 = i13;
                        }
                        C7348rK0 c7348rK3 = c7348rK1;
                        int i40 = iH2;
                        if (i36 < i40) {
                            int i41 = i40 - i36;
                            int i42 = i36 + i41;
                            int i43 = i33 - i41;
                            while (i43 < i18 && i23 > 0) {
                                int i44 = i37;
                                int i45 = i23 - 1;
                                int i46 = i40;
                                C7616sK0 c7616sK0A3 = c6813pK1.a(i45, j);
                                c8791wi.add(0, c7616sK0A3);
                                iMax2 = Math.max(iMax2, c7616sK0A3.p);
                                i43 += c7616sK0A3.o;
                                i23 = i45;
                                i37 = i44;
                                i40 = i46;
                            }
                            i = i40;
                            i2 = i37;
                            i3 = i27;
                            int i47 = i3 + i41;
                            if (i43 < 0) {
                                i5 = i42 + i43;
                                i4 = i47 + i43;
                                i6 = 0;
                            } else {
                                i5 = i42;
                                i4 = i47;
                                i6 = i43;
                            }
                        } else {
                            i = i40;
                            i2 = i37;
                            i3 = i27;
                            i4 = i3;
                            i5 = i36;
                            i6 = i33;
                        }
                        int iRound2 = Math.round(fFloatValue);
                        int i48 = iMax2;
                        float f3 = ((iRound2 < 0 ? (byte) -1 : iRound2 > 0 ? (byte) 1 : (byte) 0) != (i4 < 0 ? (byte) -1 : i4 > 0 ? (byte) 1 : (byte) 0) || Math.abs(Math.round(fFloatValue)) < Math.abs(i4)) ? fFloatValue : i4;
                        float f4 = fFloatValue - f3;
                        float f5 = (!zU || i4 <= i3 || f4 > 0.0f) ? 0.0f : (i4 - i3) + f4;
                        if (i6 < 0) {
                            throw new IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
                        }
                        int i49 = -i6;
                        C7616sK0 c7616sK4 = (C7616sK0) c8791wi.first();
                        if (i18 > 0 || iV5 < 0) {
                            int i50 = c8791wi.Q;
                            int i51 = i6;
                            int i52 = 0;
                            while (true) {
                                if (i52 < i50) {
                                    int i53 = ((C7616sK0) c8791wi.get(i52)).o;
                                    if (i51 != 0 && i53 <= i51) {
                                        if (i52 != AbstractC6820pM.f(c8791wi)) {
                                            i51 -= i53;
                                            i52++;
                                            c7616sK4 = (C7616sK0) c8791wi.get(i52);
                                        }
                                    }
                                }
                            }
                            i7 = i51;
                            c7616sK0 = c7616sK4;
                        } else {
                            i7 = i6;
                            c7616sK0 = c7616sK4;
                        }
                        int i54 = this.V;
                        int iMax4 = Math.max(0, i23 - i54);
                        int i55 = i23 - 1;
                        if (iMax4 <= i55) {
                            List arrayList4 = null;
                            while (true) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList = arrayList4;
                                arrayList.add(c6813pK1.a(i55, j));
                                if (i55 != iMax4) {
                                    i55--;
                                    arrayList4 = arrayList;
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        int size = listA.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                int i56 = size - 1;
                                int iIntValue = ((Number) listA.get(size)).intValue();
                                if (iIntValue < iMax4) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(c6813pK1.a(iIntValue, j));
                                }
                                if (i56 >= 0) {
                                    size = i56;
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = q50;
                        }
                        int iMax5 = i48;
                        int i57 = 0;
                        for (int size2 = arrayList.size(); i57 < size2; size2 = size2) {
                            iMax5 = Math.max(iMax5, ((C7616sK0) arrayList.get(i57)).p);
                            i57++;
                        }
                        int i58 = ((C7616sK0) AbstractC6552oM.R(c8791wi)).a + i54;
                        int i59 = i20 - 1;
                        int iMin2 = Math.min(i58, i59);
                        int i60 = ((C7616sK0) AbstractC6552oM.R(c8791wi)).a + 1;
                        if (i60 <= iMin2) {
                            ArrayList arrayList5 = null;
                            while (true) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                f = f5;
                                i8 = iMax5;
                                arrayList2 = arrayList5;
                                arrayList2.add(c6813pK1.a(i60, j));
                                if (i60 != iMin2) {
                                    i60++;
                                    arrayList5 = arrayList2;
                                    iMax5 = i8;
                                    f5 = f;
                                }
                            }
                        } else {
                            f = f5;
                            i8 = iMax5;
                            arrayList2 = null;
                        }
                        if (!zU || c7348rK3 == null) {
                            i9 = i49;
                            z = zU;
                            i5 = i5;
                            arrayList3 = arrayList2;
                        } else {
                            List list = c7348rK3.j;
                            if (!list.isEmpty()) {
                                ArrayList arrayList6 = arrayList2;
                                z = zU;
                                int size3 = list.size() - 1;
                                while (true) {
                                    if (-1 >= size3) {
                                        c7616sK1 = null;
                                    } else if (((C7616sK0) list.get(size3)).a <= iMin2 || (size3 != 0 && ((C7616sK0) list.get(size3 - 1)).a > iMin2)) {
                                        size3--;
                                    } else {
                                        c7616sK1 = (C7616sK0) list.get(size3);
                                    }
                                }
                                C7616sK0 c7616sK5 = (C7616sK0) AbstractC6552oM.R(list);
                                if (c7616sK1 == null || (i12 = c7616sK1.a) > (iMin = Math.min(c7616sK5.a, i59))) {
                                    i9 = i49;
                                    i5 = i5;
                                    arrayList3 = arrayList6;
                                } else {
                                    int i61 = i12;
                                    arrayList3 = arrayList6;
                                    while (true) {
                                        i9 = i49;
                                        if (arrayList3 != null) {
                                            int size4 = arrayList3.size();
                                            int i62 = 0;
                                            while (true) {
                                                if (i62 < size4) {
                                                    obj5 = arrayList3.get(i62);
                                                    int i63 = size4;
                                                    if (((C7616sK0) obj5).a != i61) {
                                                        i62++;
                                                        size4 = i63;
                                                    }
                                                } else {
                                                    obj5 = null;
                                                }
                                            }
                                            c7616sK3 = (C7616sK0) obj5;
                                        } else {
                                            c7616sK3 = null;
                                        }
                                        if (c7616sK3 == null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(c6813pK1.a(i61, j));
                                        }
                                        if (i61 != iMin) {
                                            i61++;
                                            i49 = i9;
                                            i5 = i5;
                                        }
                                    }
                                }
                                float f6 = ((c7348rK3.l - c7616sK5.m) - c7616sK5.n) - f3;
                                if (f6 > 0.0f) {
                                    int i64 = c7616sK5.a + 1;
                                    int i65 = 0;
                                    while (i64 < i20 && i65 < f6) {
                                        if (i64 <= iMin2) {
                                            int iD = c8791wi.d();
                                            int i66 = 0;
                                            while (true) {
                                                if (i66 < iD) {
                                                    obj4 = c8791wi.get(i66);
                                                    f2 = f6;
                                                    if (((C7616sK0) obj4).a != i64) {
                                                        i66++;
                                                        f6 = f2;
                                                    }
                                                } else {
                                                    f2 = f6;
                                                    obj4 = null;
                                                }
                                            }
                                            c7616sK2 = (C7616sK0) obj4;
                                        } else {
                                            f2 = f6;
                                            if (arrayList3 != null) {
                                                int size5 = arrayList3.size();
                                                int i67 = 0;
                                                while (true) {
                                                    if (i67 < size5) {
                                                        obj3 = arrayList3.get(i67);
                                                        if (((C7616sK0) obj3).a != i64) {
                                                            i67++;
                                                        }
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                }
                                                c7616sK2 = (C7616sK0) obj3;
                                            } else {
                                                c7616sK2 = null;
                                            }
                                        }
                                        if (c7616sK2 != null) {
                                            i64++;
                                            i11 = c7616sK2.o;
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(c6813pK1.a(i64, j));
                                            i64++;
                                            i11 = ((C7616sK0) AbstractC6552oM.R(arrayList3)).o;
                                        }
                                        i65 += i11;
                                        f6 = f2;
                                    }
                                }
                            } else {
                                i9 = i49;
                                z = zU;
                                i5 = i5;
                                arrayList3 = arrayList2;
                            }
                        }
                        if (arrayList3 != null && ((C7616sK0) AbstractC6552oM.R(arrayList3)).a > iMin2) {
                            iMin2 = ((C7616sK0) AbstractC6552oM.R(arrayList3)).a;
                        }
                        int size6 = listA.size();
                        for (int i68 = 0; i68 < size6; i68++) {
                            int iIntValue2 = ((Number) listA.get(i68)).intValue();
                            if (iIntValue2 > iMin2) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(c6813pK1.a(iIntValue2, j));
                            }
                        }
                        if (arrayList3 == null) {
                            arrayList3 = q50;
                        }
                        int size7 = arrayList3.size();
                        int iMax6 = i8;
                        for (int i69 = 0; i69 < size7; i69++) {
                            iMax6 = Math.max(iMax6, ((C7616sK0) arrayList3.get(i69)).p);
                        }
                        boolean z8 = AbstractC2894ag3.b(c7616sK0, c8791wi.first()) && arrayList.isEmpty() && arrayList3.isEmpty();
                        int iH5 = AbstractC5848li3.h(z4 ? iMax6 : i5, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x06e6: INVOKE (r10v4 'iH5' int) = 
                              (wrap int:?: TERNARY null = ((r10v1 'z4' boolean) != false) ? (r1v21 'iMax6' int) : (r58v1 'i5' int))
                              (r46v1 ?? I:??[long, double])
                             STATIC call: li3.h(int, long):int A[DECLARE_VAR, MD:(int, long):int (m)] in method: gJ0.j(java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r46v1 ??
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 2556
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4399gJ0.j(java.lang.Object, java.lang.Object):java.lang.Object");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C4399gJ0(C9224yK0 c9224yK0, boolean z, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z2, ZE0 ze0, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, boolean z3, int i, C3639dU c3639dU, InterfaceC0987Jm0 interfaceC0987Jm0, W8 w8, C1309Mp c1309Mp) {
                        super(2);
                        this.W = c9224yK0;
                        this.Q = z;
                        this.R = interfaceC1967Sx1;
                        this.S = z2;
                        this.X = ze0;
                        this.T = interfaceC7451ri;
                        this.U = interfaceC6916pi;
                        this.V = i;
                        this.Y = c3639dU;
                        this.Z = w8;
                        this.a0 = c1309Mp;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C4399gJ0(FW1 fw1, C5730lH1 c5730lH1, String str, String str2, String str3, boolean z, boolean z2, List list, Map map, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
                        super(2);
                        this.W = fw1;
                        this.X = c5730lH1;
                        this.Y = str;
                        this.R = str2;
                        this.T = str3;
                        this.Q = z;
                        this.S = z2;
                        this.U = list;
                        this.Z = map;
                        this.a0 = interfaceC0035Ai0;
                        this.V = i;
                    }
                }
