package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: qJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7077qJ0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7077qJ0(DJ0 dj0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, ZE0 ze0, C2442Xm0 c2442Xm0, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, C3639dU c3639dU, InterfaceC0987Jm0 interfaceC0987Jm0) {
        super(2);
        this.P = 0;
        this.S = dj0;
        this.Q = true;
        this.T = interfaceC1967Sx1;
        this.R = z;
        this.U = ze0;
        this.V = c2442Xm0;
        this.W = interfaceC7451ri;
        this.X = interfaceC6916pi;
    }

    /* JADX WARN: Code duplicated, block: B:233:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:45:0x015e  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x01af  */
    /* JADX WARN: Code duplicated, block: B:55:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x020d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0247  */
    /* JADX WARN: Code duplicated, block: B:64:0x0269  */
    /* JADX WARN: Code duplicated, block: B:66:0x0279  */
    /* JADX WARN: Code duplicated, block: B:68:0x027e  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        C8416vJ0 c8416vJ0;
        float fB;
        long jA;
        int iH;
        int iD;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        C7880tJ0 c7880tJ0;
        long j;
        int iH2;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList;
        int i10;
        int iG;
        DJ0 dj0;
        ArrayList arrayList2;
        C7344rJ0 c7344rJ0;
        int[] iArr;
        XB0 zb0;
        C7612sJ0[] c7612sJ0Arr;
        C7612sJ0 c7612sJ0;
        MP mp;
        MP mp2;
        boolean z2;
        C6986pz0 c6986pz0H;
        int i11;
        WU wu;
        String str;
        C3454cm1 c3454cm1;
        C5398k30 c5398k30;
        String strI;
        String str2;
        ZA2 za2G;
        long jD;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i12;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        b bVar;
        String strC;
        boolean z3;
        Object obj3 = this.T;
        Object obj4 = this.X;
        boolean z4 = this.Q;
        int i13 = 0;
        Object obj5 = this.W;
        Object obj6 = this.V;
        Object obj7 = this.U;
        Object obj8 = this.S;
        switch (this.P) {
            case 0:
                UJ0 uj0 = (UJ0) obj;
                long j2 = ((C5772lS) obj2).a;
                DJ0 dj1 = (DJ0) obj8;
                dj1.q.getValue();
                EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
                EnumC1855Rv1 enumC1855Rv2 = EnumC1855Rv1.O;
                Zg3.c(j2, z4 ? enumC1855Rv2 : enumC1855Rv1);
                InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) obj3;
                int iV = z4 ? uj0.P.V(interfaceC1967Sx1.a(uj0.P.getLayoutDirection())) : uj0.P.V(a.g(interfaceC1967Sx1, uj0.P.getLayoutDirection()));
                int iV2 = z4 ? uj0.P.V(interfaceC1967Sx1.b(uj0.P.getLayoutDirection())) : uj0.P.V(a.f(interfaceC1967Sx1, uj0.P.getLayoutDirection()));
                int iV3 = uj0.P.V(interfaceC1967Sx1.d());
                float fC = interfaceC1967Sx1.c();
                InterfaceC4802ho2 interfaceC4802ho2 = uj0.P;
                int iV4 = interfaceC4802ho2.V(fC);
                int i14 = iV3 + iV4;
                int i15 = iV + iV2;
                int i16 = z4 ? i14 : i15;
                boolean z5 = this.R;
                if (z4 && !z5) {
                    i = iV3;
                } else if (z4 && z5) {
                    i = iV4;
                } else {
                    i = (z4 || z5) ? iV2 : iV;
                }
                int i17 = i16 - i;
                int i18 = i;
                int i19 = iV3;
                long jO = AbstractC5848li3.o(j2, -i15, -i14);
                C5469kJ0 c5469kJ0 = (C5469kJ0) ((InterfaceC0035Ai0) obj7).a();
                C9488zJ0 c9488zJ0 = c5469kJ0.b.a;
                C2442Xm0 c2442Xm0 = (C2442Xm0) obj6;
                if (c2442Xm0.d != null && C5772lS.c(c2442Xm0.b, j2) && c2442Xm0.c == interfaceC4802ho2.a()) {
                    c8416vJ0 = c2442Xm0.d;
                } else {
                    c2442Xm0.b = j2;
                    c2442Xm0.c = interfaceC4802ho2.a();
                    c8416vJ0 = (C8416vJ0) c2442Xm0.a.j(uj0, new C5772lS(j2));
                    c2442Xm0.d = c8416vJ0;
                }
                int length = c8416vJ0.a.length;
                if (length != c9488zJ0.f) {
                    c9488zJ0.f = length;
                    ArrayList arrayList3 = (ArrayList) c9488zJ0.h;
                    arrayList3.clear();
                    arrayList3.add(new C8684wJ0(0, 0));
                    c9488zJ0.b = 0;
                    c9488zJ0.c = 0;
                    c9488zJ0.d = 0;
                    c9488zJ0.e = -1;
                    ((ArrayList) c9488zJ0.i).clear();
                }
                InterfaceC6916pi interfaceC6916pi = (InterfaceC6916pi) obj4;
                InterfaceC7451ri interfaceC7451ri = (InterfaceC7451ri) obj5;
                if (z4) {
                    if (interfaceC7451ri == null) {
                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                    }
                    fB = interfaceC7451ri.b();
                } else {
                    if (interfaceC6916pi == null) {
                        throw new IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
                    }
                    fB = interfaceC6916pi.b();
                }
                int iV5 = interfaceC4802ho2.V(fB);
                int i20 = c5469kJ0.b.c().P;
                int iH3 = z4 ? C5772lS.h(j2) - i14 : C5772lS.i(j2) - i15;
                if (!z5 || iH3 > 0) {
                    jA = Kf3.a(iV, i19);
                } else {
                    if (!z4) {
                        iV += iH3;
                    }
                    if (z4) {
                        i19 += iH3;
                    }
                    jA = Kf3.a(iV, i19);
                }
                DJ0 dj2 = (DJ0) obj8;
                int i21 = i20;
                int i22 = iH3;
                C6541oJ0 c6541oJ0 = new C6541oJ0(c5469kJ0, uj0, iV5, dj2, this.R, i18, i17, jA);
                C6809pJ0 c6809pJ0 = new C6809pJ0();
                c6809pJ0.d = true;
                C8416vJ0 c8416vJ1 = c8416vJ0;
                c6809pJ0.f = c8416vJ1;
                c6809pJ0.c = true;
                c6809pJ0.e = c8416vJ1;
                c6809pJ0.a = i21;
                c6809pJ0.b = iV5;
                c6809pJ0.g = c6541oJ0;
                c6809pJ0.h = c9488zJ0;
                C1562Pa0 c1562Pa0 = new C1562Pa0(9, c9488zJ0, c6809pJ0);
                AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
                AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
                try {
                    C8148uJ0 c8148uJ0 = dj2.b;
                    int iH4 = c8148uJ0.b.h();
                    int iB = AbstractC5575kh3.b(iH4, c5469kJ0, c8148uJ0.e);
                    if (iH4 != iB) {
                        c8148uJ0.b.i(iB);
                        c8148uJ0.f.c(iH4);
                    }
                    if (iB < i21 || i21 <= 0) {
                        int iD2 = c9488zJ0.d(iB);
                        iH = c8148uJ0.c.h();
                        iD = iD2;
                    } else {
                        iD = c9488zJ0.d(i21 - 1);
                        iH = 0;
                    }
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                    List listA = AbstractC4505gh3.a(c5469kJ0, dj1.o, dj1.l);
                    float f = dj1.e;
                    if (i18 < 0) {
                        throw new IllegalArgumentException("negative beforeContentPadding".toString());
                    }
                    if (i17 < 0) {
                        throw new IllegalArgumentException("negative afterContentPadding".toString());
                    }
                    Q50 q50 = Q50.O;
                    R50 r50 = R50.O;
                    C6809pJ0 c6809pJ1 = c6809pJ0;
                    List list = listA;
                    androidx.compose.foundation.lazy.layout.a aVar = dj1.k;
                    if (i21 <= 0) {
                        int iK = C5772lS.k(jO);
                        int iJ = C5772lS.j(jO);
                        aVar.c(iK, iJ, new ArrayList(), (C0991Jn0) c5469kJ0.c, c6541oJ0, false, length, false, 0, 0);
                        aVar.b();
                        if (!C3568dC0.a(0L, 0L)) {
                            iK = AbstractC5848li3.h((int) 0, jO);
                            iJ = AbstractC5848li3.g((int) 0, jO);
                        }
                        c7344rJ0 = new C7344rJ0(null, 0, false, 0.0f, interfaceC4802ho2.q(AbstractC5848li3.h(iK + i15, j2), AbstractC5848li3.g(iJ + i14, j2), r50, C7872tH0.W), false, length, c1562Pa0, q50, -i18, i22 + i17, 0, z4 ? enumC1855Rv2 : enumC1855Rv1, i17, iV5);
                        dj0 = dj1;
                    } else {
                        int iRound = Math.round(f);
                        int i23 = iH - iRound;
                        if (iD == 0 && i23 < 0) {
                            iRound += i23;
                            i23 = 0;
                        }
                        C8791wi c8791wi = new C8791wi();
                        int i24 = -i18;
                        int i25 = i24 + (iV5 < 0 ? iV5 : 0);
                        int i26 = i23 + i25;
                        while (i26 < 0 && iD > 0) {
                            Q50 q51 = q50;
                            int i27 = iD - 1;
                            C6809pJ0 c6809pJ2 = c6809pJ1;
                            int i28 = i24;
                            C7880tJ0 c7880tJ0B = c6809pJ2.b(i27);
                            iD = i27;
                            c8791wi.add(0, c7880tJ0B);
                            i26 += c7880tJ0B.h;
                            i24 = i28;
                            c6809pJ1 = c6809pJ2;
                            q50 = q51;
                        }
                        C6809pJ0 c6809pJ3 = c6809pJ1;
                        int i29 = i24;
                        Q50 q52 = q50;
                        if (i26 < i25) {
                            iRound += i26;
                            i26 = i25;
                        }
                        int i30 = i26 - i25;
                        int i31 = i22 + i17;
                        if (i31 < 0) {
                            i3 = i31;
                            i2 = 0;
                        } else {
                            i2 = i31;
                            i3 = i2;
                        }
                        int i32 = -i30;
                        int i33 = i30;
                        int i34 = iD;
                        int i35 = 0;
                        boolean z6 = false;
                        while (i35 < c8791wi.Q) {
                            if (i32 >= i2) {
                                c8791wi.e(i35);
                                z6 = true;
                            } else {
                                i34++;
                                i32 += ((C7880tJ0) c8791wi.get(i35)).h;
                                i35++;
                            }
                        }
                        boolean z7 = z6;
                        int i36 = i34;
                        while (true) {
                            if (i36 >= i21) {
                                z = z7;
                            } else if (i32 < i2 || i32 <= 0 || c8791wi.isEmpty()) {
                                C7880tJ0 c7880tJ0B2 = c6809pJ3.b(i36);
                                int i37 = i2;
                                C7612sJ0[] c7612sJ0Arr2 = c7880tJ0B2.b;
                                z = z7;
                                if (c7612sJ0Arr2.length != 0) {
                                    int i38 = c7880tJ0B2.h;
                                    int i39 = i32 + i38;
                                    if (i39 > i25) {
                                        c8791wi.h(c7880tJ0B2);
                                        z7 = z;
                                    } else {
                                        if (c7612sJ0Arr2.length == 0) {
                                            throw new NoSuchElementException("Array is empty.");
                                        }
                                        if (c7612sJ0Arr2[c7612sJ0Arr2.length - 1].a != i21 - 1) {
                                            i33 -= i38;
                                            iD = i36 + 1;
                                            z7 = true;
                                        } else {
                                            c8791wi.h(c7880tJ0B2);
                                            z7 = z;
                                        }
                                    }
                                    i36++;
                                    i2 = i37;
                                    i32 = i39;
                                }
                            } else {
                                z = z7;
                            }
                        }
                        if (i32 < i22) {
                            int i40 = i22 - i32;
                            i32 += i40;
                            i5 = i33 - i40;
                            while (i5 < i18 && iD > 0) {
                                int i41 = iD - 1;
                                C7880tJ0 c7880tJ0B3 = c6809pJ3.b(i41);
                                iD = i41;
                                c8791wi.add(0, c7880tJ0B3);
                                i5 += c7880tJ0B3.h;
                            }
                            int i42 = iRound + i40;
                            if (i5 < 0) {
                                i32 += i5;
                                i4 = i42 + i5;
                                i5 = 0;
                            } else {
                                i4 = i42;
                            }
                        } else {
                            i4 = iRound;
                            i5 = i33;
                        }
                        int iRound2 = Math.round(f);
                        float f2 = ((iRound2 < 0 ? (byte) -1 : iRound2 > 0 ? (byte) 1 : (byte) 0) != (i4 < 0 ? (byte) -1 : i4 > 0 ? (byte) 1 : (byte) 0) || Math.abs(Math.round(f)) < Math.abs(i4)) ? f : i4;
                        if (i5 < 0) {
                            throw new IllegalArgumentException("negative initial offset".toString());
                        }
                        int i43 = -i5;
                        C7880tJ0 c7880tJ1 = (C7880tJ0) c8791wi.first();
                        C7612sJ0[] c7612sJ0Arr3 = c7880tJ1.b;
                        C7880tJ0 c7880tJ2 = c7880tJ1;
                        C7612sJ0 c7612sJ1 = c7612sJ0Arr3.length == 0 ? null : c7612sJ0Arr3[0];
                        int i44 = c7612sJ1 != null ? c7612sJ1.a : 0;
                        C7880tJ0 c7880tJ3 = (C7880tJ0) c8791wi.m();
                        int i45 = (c7880tJ3 == null || (c7612sJ0Arr = c7880tJ3.b) == null || (c7612sJ0 = (C7612sJ0) AbstractC0450Ei.H(c7612sJ0Arr)) == null) ? 0 : c7612sJ0.a;
                        int size = list.size();
                        float f3 = f2;
                        int i46 = 0;
                        ArrayList arrayList4 = null;
                        while (true) {
                            C9488zJ0 c9488zJ1 = (C9488zJ0) c6809pJ3.h;
                            if (i46 < size) {
                                int i47 = size;
                                int iIntValue = ((Number) list.get(i46)).intValue();
                                if (iIntValue >= 0 && iIntValue < i44) {
                                    int i48 = c9488zJ1.f;
                                    int iG2 = c9488zJ1.g(iIntValue);
                                    C7612sJ0 c7612sJ0A = c6541oJ0.a(iIntValue, 0, iG2, c6541oJ0.c, c6809pJ3.a(0, iG2));
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    arrayList5.add(c7612sJ0A);
                                    arrayList4 = arrayList5;
                                }
                                i46++;
                                size = i47;
                                i44 = i44;
                            } else {
                                int i49 = i44;
                                List list2 = arrayList4 == null ? q52 : arrayList4;
                                int size2 = list.size();
                                int i50 = 0;
                                ArrayList arrayList6 = null;
                                while (i50 < size2) {
                                    List list3 = list;
                                    int iIntValue2 = ((Number) list.get(i50)).intValue();
                                    int i51 = size2;
                                    if (i45 + 1 <= iIntValue2 && iIntValue2 < i21) {
                                        int i52 = c9488zJ1.f;
                                        int iG3 = c9488zJ1.g(iIntValue2);
                                        C7612sJ0 c7612sJ0A2 = c6541oJ0.a(iIntValue2, 0, iG3, c6541oJ0.c, c6809pJ3.a(0, iG3));
                                        if (arrayList6 == null) {
                                            arrayList6 = new ArrayList();
                                        }
                                        ArrayList arrayList7 = arrayList6;
                                        arrayList7.add(c7612sJ0A2);
                                        arrayList6 = arrayList7;
                                    }
                                    i50++;
                                    list = list3;
                                    size2 = i51;
                                    c9488zJ1 = c9488zJ1;
                                }
                                List list4 = arrayList6 == null ? q52 : arrayList6;
                                if (i18 > 0 || iV5 < 0) {
                                    int i53 = c8791wi.Q;
                                    int i54 = i5;
                                    int i55 = 0;
                                    while (i55 < i53) {
                                        int i56 = ((C7880tJ0) c8791wi.get(i55)).h;
                                        if (i54 == 0 || i56 > i54 || i55 == AbstractC6820pM.f(c8791wi)) {
                                            i6 = i54;
                                            c7880tJ0 = c7880tJ2;
                                        } else {
                                            i54 -= i56;
                                            i55++;
                                            c7880tJ2 = (C7880tJ0) c8791wi.get(i55);
                                        }
                                    }
                                    i6 = i54;
                                    c7880tJ0 = c7880tJ2;
                                } else {
                                    c7880tJ0 = c7880tJ2;
                                    i6 = i5;
                                }
                                if (z4) {
                                    iH2 = C5772lS.i(jO);
                                    j = jO;
                                } else {
                                    j = jO;
                                    iH2 = AbstractC5848li3.h(i32, j);
                                }
                                int iG4 = z4 ? AbstractC5848li3.g(i32, j) : C5772lS.h(j);
                                if (z4) {
                                    i8 = iG4;
                                    i7 = i8;
                                } else {
                                    i7 = iG4;
                                    i8 = iH2;
                                }
                                boolean z8 = i32 < Math.min(i8, i22);
                                if (z8 && i43 != 0) {
                                    throw new IllegalStateException("non-zero firstLineScrollOffset".toString());
                                }
                                int i57 = i45;
                                int i58 = iH2;
                                int i59 = 0;
                                int length2 = 0;
                                for (int iD3 = c8791wi.d(); i59 < iD3; iD3 = iD3) {
                                    length2 += ((C7880tJ0) c8791wi.get(i59)).b.length;
                                    i59++;
                                }
                                ArrayList arrayList8 = new ArrayList(length2);
                                if (!z8) {
                                    i32 = i32;
                                    i21 = i21;
                                    i22 = i22;
                                    j = j;
                                    c7880tJ0 = c7880tJ0;
                                    i7 = i7;
                                    i9 = i57;
                                    i58 = i58;
                                    i49 = i49;
                                    arrayList = arrayList8;
                                    int size3 = list2.size() - 1;
                                    if (size3 >= 0) {
                                        int i60 = i43;
                                        while (true) {
                                            int i61 = size3 - 1;
                                            C7612sJ0 c7612sJ2 = (C7612sJ0) list2.get(size3);
                                            i60 -= c7612sJ2.n;
                                            c7612sJ2.a(i60, 0, i58, i7);
                                            arrayList.add(c7612sJ2);
                                            if (i61 >= 0) {
                                                size3 = i61;
                                            }
                                        }
                                    }
                                    int iD4 = c8791wi.d();
                                    int i62 = i43;
                                    int i63 = 0;
                                    while (i63 < iD4) {
                                        C7880tJ0 c7880tJ4 = (C7880tJ0) c8791wi.get(i63);
                                        C7612sJ0[] c7612sJ0ArrA = c7880tJ4.a(i62, i58, i7);
                                        int length3 = c7612sJ0ArrA.length;
                                        int i64 = 0;
                                        while (i64 < length3) {
                                            arrayList.add(c7612sJ0ArrA[i64]);
                                            i64++;
                                            c8791wi = c8791wi;
                                        }
                                        i62 += c7880tJ4.h;
                                        i63++;
                                        c8791wi = c8791wi;
                                    }
                                    int size4 = list4.size();
                                    for (int i65 = 0; i65 < size4; i65++) {
                                        C7612sJ0 c7612sJ3 = (C7612sJ0) list4.get(i65);
                                        c7612sJ3.a(i62, 0, i58, i7);
                                        arrayList.add(c7612sJ3);
                                        i62 += c7612sJ3.n;
                                    }
                                } else {
                                    if (!list2.isEmpty() || !list4.isEmpty()) {
                                        throw new IllegalArgumentException("no items".toString());
                                    }
                                    int iD5 = c8791wi.d();
                                    int[] iArr2 = new int[iD5];
                                    int i66 = 0;
                                    while (i66 < iD5) {
                                        iArr2[i66] = ((C7880tJ0) c8791wi.get(!z5 ? i66 : (iD5 - i66) - 1)).g;
                                        i66++;
                                        arrayList8 = arrayList8;
                                    }
                                    arrayList = arrayList8;
                                    int[] iArr3 = new int[iD5];
                                    for (int i67 = 0; i67 < iD5; i67++) {
                                        iArr3[i67] = 0;
                                    }
                                    if (z4) {
                                        if (interfaceC7451ri == null) {
                                            throw new IllegalArgumentException("null verticalArrangement".toString());
                                        }
                                        interfaceC7451ri.o(uj0, i8, iArr2, iArr3);
                                        i9 = i57;
                                        iArr = iArr3;
                                    } else {
                                        if (interfaceC6916pi == null) {
                                            throw new IllegalArgumentException("null horizontalArrangement".toString());
                                        }
                                        iArr = iArr3;
                                        i9 = i57;
                                        interfaceC6916pi.j(uj0, i8, iArr2, EnumC8144uI0.O, iArr);
                                    }
                                    if (z5) {
                                        ZB0 zb1 = new ZB0(0, iD5 - 1, 1);
                                        zb0 = new XB0(zb1.P, 0, -zb1.Q);
                                    } else {
                                        zb0 = new ZB0(0, iD5 - 1, 1);
                                    }
                                    int i68 = zb0.O;
                                    int i69 = zb0.P;
                                    int i70 = zb0.Q;
                                    if ((i70 > 0 && i68 <= i69) || (i70 < 0 && i69 <= i68)) {
                                        while (true) {
                                            int i71 = iArr[i68];
                                            C7880tJ0 c7880tJ5 = (C7880tJ0) c8791wi.get(!z5 ? i68 : (iD5 - i68) - 1);
                                            if (z5) {
                                                i71 = (i8 - i71) - c7880tJ5.g;
                                            }
                                            C7612sJ0[] c7612sJ0ArrA2 = c7880tJ5.a(i71, i58, i7);
                                            int length4 = c7612sJ0ArrA2.length;
                                            int i72 = 0;
                                            while (i72 < length4) {
                                                arrayList.add(c7612sJ0ArrA2[i72]);
                                                i72++;
                                                i8 = i8;
                                            }
                                            int i73 = i8;
                                            if (i68 != i69) {
                                                i68 += i70;
                                                i8 = i73;
                                            }
                                        }
                                    }
                                }
                                aVar.c(i58, i7, arrayList, (C0991Jn0) c6541oJ0.a.c, c6541oJ0, false, length, false, i6, i32);
                                aVar.b();
                                if (C3568dC0.a(0L, 0L)) {
                                    i10 = i58;
                                    iG = i7;
                                } else {
                                    int i74 = z4 ? i7 : i58;
                                    int iMax = Math.max(i58, (int) 0);
                                    long j3 = j;
                                    int iH5 = AbstractC5848li3.h(iMax, j3);
                                    iG = AbstractC5848li3.g(Math.max(i7, (int) 0), j3);
                                    int i75 = z4 ? iG : iH5;
                                    if (i75 != i74) {
                                        int size5 = arrayList.size();
                                        for (int i76 = 0; i76 < size5; i76++) {
                                            ((C7612sJ0) arrayList.get(i76)).o = i75;
                                        }
                                    }
                                    i10 = iH5;
                                }
                                int i77 = i9;
                                boolean z9 = i77 != i21 + (-1) || i32 > i22;
                                dj0 = dj1;
                                InterfaceC2877ad1 interfaceC2877ad1Q = interfaceC4802ho2.q(AbstractC5848li3.h(i10 + i15, j2), AbstractC5848li3.g(iG + i14, j2), r50, new C7851tC(arrayList, dj0.p, 2));
                                if (list2.isEmpty() && list4.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    ArrayList arrayList9 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i78 = 0; i78 < size6; i78++) {
                                        Object obj9 = arrayList.get(i78);
                                        int i79 = ((C7612sJ0) obj9).a;
                                        if (i49 <= i79 && i79 <= i77) {
                                            arrayList9.add(obj9);
                                        }
                                    }
                                    arrayList2 = arrayList9;
                                }
                                if (z4) {
                                    enumC1855Rv1 = enumC1855Rv2;
                                }
                                c7344rJ0 = new C7344rJ0(c7880tJ0, i6, z9, f3, interfaceC2877ad1Q, z, length, c1562Pa0, arrayList2, i29, i3, i21, enumC1855Rv1, i17, iV5);
                            }
                        }
                    }
                    dj0.f(c7344rJ0, false);
                    return c7344rJ0;
                } catch (Throwable th) {
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                    throw th;
                }
            default:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String str3 = (String) obj8;
                    if (z4 && Nh3.d(str3)) {
                        c7639sQ.b0(-1530552366);
                        c7639sQ.r(false);
                    } else {
                        InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj4;
                        EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) obj3;
                        if (AbstractC6647oh3.g()) {
                            c7639sQ.b0(-202311317);
                            C2527Yh1 c2527Yh1 = C2527Yh1.b;
                            float f4 = 20;
                            InterfaceC3170bi1 interfaceC3170bi1P = a.p(AbstractC3172bi3.a(d.d(c2527Yh1, 1.0f), new C8466vV2(3, i13)), f4, 12, f4, 8);
                            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                            int i80 = c7639sQ.P;
                            AB1 ab1N2 = c7639sQ.n();
                            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
                            InterfaceC5228jQ.g.getClass();
                            C4643hD0 c4643hD0 = C4962iQ.b;
                            boolean z10 = c7639sQ.a instanceof InterfaceC5041ii;
                            if (!z10) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD0);
                            } else {
                                c7639sQ.o0();
                            }
                            MP mp3 = C4962iQ.f;
                            Ve3.g(c7639sQ, mp3, c3118bX1B);
                            MP mp4 = C4962iQ.e;
                            Ve3.g(c7639sQ, mp4, ab1N2);
                            MP mp5 = C4962iQ.g;
                            if (c7639sQ.O) {
                                mp = mp4;
                            } else {
                                mp = mp4;
                                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i80))) {
                                }
                                mp2 = C4962iQ.d;
                                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                                z2 = this.R;
                                if (z2) {
                                    c6986pz0H = AbstractC6726p03.V();
                                } else {
                                    c6986pz0H = AbstractC6726p03.h();
                                }
                                C6986pz0 c6986pz0 = c6986pz0H;
                                if (z2) {
                                    i11 = R.string.shell_common_menu;
                                } else {
                                    i11 = R.string.shell_common_back;
                                }
                                wu = (WU) obj7;
                                str = (String) obj8;
                                c3454cm1 = (C3454cm1) obj6;
                                c5398k30 = (C5398k30) obj5;
                                ZH.d(c6986pz0, AbstractC5952m63.i(i11, c7639sQ), 0.0f, new C0902Ir(wu, c5398k30, c3454cm1, str, z2), c7639sQ, 0);
                                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 14));
                                c7639sQ.b0(595002576);
                                if (str.equals("home")) {
                                    strI = AbstractC4743hb3.d(enumC4104fC1).e;
                                } else {
                                    strI = AbstractC5952m63.i(AbstractC8331v01.l(str), c7639sQ);
                                }
                                str2 = strI;
                                c7639sQ.r(false);
                                za2G = C8289uq0.G(27.0f, C1794Rg0.X, -0.3f);
                                jD = AbstractC8407vH.d();
                                if (1.0f > 0.0d) {
                                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                                }
                                DA2.b(str2, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), jD, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2G, c7639sQ, 0, 3120, 55288);
                                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                                i12 = c7639sQ.P;
                                ab1N = c7639sQ.n();
                                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                if (z10) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD0);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E);
                                Ve3.g(c7639sQ, mp, ab1N);
                                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp5);
                                }
                                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                                bVar = b.a;
                                C6986pz0 c6986pz0P = AbstractC6726p03.P();
                                if (((Number) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue()).intValue() > 0) {
                                    c7639sQ.b0(1301229557);
                                    strC = AbstractC5952m63.j(R.string.shell_app_notifications_unread, new Object[]{String.valueOf(((Number) interfaceC2232Vl2.getValue()).intValue())}, c7639sQ);
                                    c7639sQ.r(false);
                                } else {
                                    strC = PU1.c(c7639sQ, -2036229601, R.string.shell_common_notifications, c7639sQ, false);
                                }
                                ZH.d(c6986pz0P, strC, 0.0f, new C5533kZ0(wu, str, c3454cm1, c5398k30, 20), c7639sQ, 0);
                                c7639sQ.b0(-2036224411);
                                if (((Number) interfaceC2232Vl2.getValue()).intValue() > 0) {
                                    z3 = false;
                                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(bVar.b(c2527Yh1, C8289uq0.Q), 10), RW1.a), AbstractC8407vH.b(), AbstractC5416k63.a), c7639sQ, 0);
                                } else {
                                    z3 = false;
                                }
                                c7639sQ.r(z3);
                                c7639sQ.r(true);
                                c7639sQ.r(true);
                                c7639sQ.r(z3);
                            }
                            AbstractC6494o8.n(i80, c7639sQ, i80, mp5);
                            mp2 = C4962iQ.d;
                            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                            z2 = this.R;
                            if (z2) {
                                c6986pz0H = AbstractC6726p03.V();
                            } else {
                                c6986pz0H = AbstractC6726p03.h();
                            }
                            C6986pz0 c6986pz1 = c6986pz0H;
                            if (z2) {
                                i11 = R.string.shell_common_menu;
                            } else {
                                i11 = R.string.shell_common_back;
                            }
                            wu = (WU) obj7;
                            str = (String) obj8;
                            c3454cm1 = (C3454cm1) obj6;
                            c5398k30 = (C5398k30) obj5;
                            ZH.d(c6986pz1, AbstractC5952m63.i(i11, c7639sQ), 0.0f, new C0902Ir(wu, c5398k30, c3454cm1, str, z2), c7639sQ, 0);
                            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 14));
                            c7639sQ.b0(595002576);
                            if (str.equals("home")) {
                                strI = AbstractC4743hb3.d(enumC4104fC1).e;
                            } else {
                                strI = AbstractC5952m63.i(AbstractC8331v01.l(str), c7639sQ);
                            }
                            str2 = strI;
                            c7639sQ.r(false);
                            za2G = C8289uq0.G(27.0f, C1794Rg0.X, -0.3f);
                            jD = AbstractC8407vH.d();
                            if (1.0f > 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            DA2.b(str2, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), jD, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2G, c7639sQ, 0, 3120, 55288);
                            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                            i12 = c7639sQ.P;
                            ab1N = c7639sQ.n();
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            if (z10) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD0);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E);
                            Ve3.g(c7639sQ, mp, ab1N);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i12, c7639sQ, i12, mp5);
                            } else {
                                AbstractC6494o8.n(i12, c7639sQ, i12, mp5);
                            }
                            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                            bVar = b.a;
                            C6986pz0 c6986pz0P2 = AbstractC6726p03.P();
                            if (((Number) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue()).intValue() > 0) {
                                c7639sQ.b0(1301229557);
                                strC = AbstractC5952m63.j(R.string.shell_app_notifications_unread, new Object[]{String.valueOf(((Number) interfaceC2232Vl2.getValue()).intValue())}, c7639sQ);
                                c7639sQ.r(false);
                            } else {
                                strC = PU1.c(c7639sQ, -2036229601, R.string.shell_common_notifications, c7639sQ, false);
                            }
                            ZH.d(c6986pz0P2, strC, 0.0f, new C5533kZ0(wu, str, c3454cm1, c5398k30, 20), c7639sQ, 0);
                            c7639sQ.b0(-2036224411);
                            if (((Number) interfaceC2232Vl2.getValue()).intValue() > 0) {
                                z3 = false;
                                AbstractC1837Rr.a(androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.l(bVar.b(c2527Yh1, C8289uq0.Q), 10), RW1.a), AbstractC8407vH.b(), AbstractC5416k63.a), c7639sQ, 0);
                            } else {
                                z3 = false;
                            }
                            c7639sQ.r(z3);
                            c7639sQ.r(true);
                            c7639sQ.r(true);
                            c7639sQ.r(z3);
                        } else {
                            c7639sQ.b0(-199024201);
                            JN jnM = ZF2.m(1838737839, c7639sQ, new S8(22, str3, enumC4104fC1));
                            JN jnM2 = ZF2.m(-649797779, c7639sQ, new C0694Gr((WU) obj7, (C5398k30) obj5, (C3454cm1) obj6, (String) obj8, this.R));
                            JN jnM3 = ZF2.m(70836644, c7639sQ, new C3261c4((WU) obj7, (String) obj8, (C3454cm1) obj6, (C5398k30) obj5, (InterfaceC6123mk1) interfaceC2232Vl2));
                            float f5 = PC2.a;
                            long j4 = C8427vM.g;
                            long j5 = C8427vM.h;
                            AM am = (AM) c7639sQ.l(BM.a);
                            OC2 oc2 = am.P;
                            if (oc2 == null) {
                                int i81 = SC2.a;
                                oc2 = new OC2(BM.c(am, 35), BM.c(am, SC2.c), BM.c(am, SC2.b), BM.c(am, SC2.a), BM.c(am, SC2.d));
                                am.P = oc2;
                            }
                            if (j4 == 16) {
                                j4 = oc2.a;
                            }
                            long j6 = j4;
                            long j7 = j5 != 16 ? j5 : oc2.b;
                            long j8 = j5 != 16 ? j5 : oc2.c;
                            long j9 = j5 != 16 ? j5 : oc2.d;
                            if (j5 == 16) {
                                j5 = oc2.e;
                            }
                            Cif.a(jnM, null, jnM2, jnM3, 0.0f, null, new OC2(j6, j7, j8, j9, j5), c7639sQ, 3462);
                            c7639sQ.r(false);
                        }
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7077qJ0(boolean z, String str, boolean z2, EnumC4104fC1 enumC4104fC1, WU wu, C3454cm1 c3454cm1, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1) {
        super(2);
        this.P = 1;
        this.Q = z;
        this.S = str;
        this.R = z2;
        this.T = enumC4104fC1;
        this.U = wu;
        this.V = c3454cm1;
        this.W = c5398k30;
        this.X = interfaceC6123mk1;
    }
}
