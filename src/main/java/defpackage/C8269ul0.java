package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ul0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8269ul0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8269ul0(int i, C2392Wz2 c2392Wz2, C4696hQ1 c4696hQ1) {
        super(1);
        this.P = 4;
        this.Q = i;
        this.R = c2392Wz2;
        this.S = c4696hQ1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:276:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:315:0x0640  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        int i;
        String str;
        InterfaceC7907tQ interfaceC7907tQ;
        long[] jArr;
        int i2;
        InterfaceC7907tQ interfaceC7907tQ2;
        long[] jArr2;
        int i3;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        GA2 ga2;
        GA2 ga3;
        HA2 ha2;
        HA2 ha3;
        GA2 ga4;
        GA2 ga5;
        HA2 ha4;
        HA2 ha5;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        RA0 ra0;
        int i4 = 2;
        int i5 = 19;
        C6775pA2 c6775pA2 = null;
        UG2 ug2 = UG2.a;
        Object obj2 = this.S;
        Object obj3 = this.R;
        int i6 = this.Q;
        boolean z2 = false;
        int i7 = 1;
        switch (this.P) {
            case 0:
                String str2 = (String) obj;
                C5230jQ1 c5230jQ1 = (C5230jQ1) obj3;
                int i8 = c5230jQ1.O;
                c5230jQ1.O = i8 + 1;
                if (i8 < 40000) {
                    C8791wi c8791wi = (C8791wi) obj2;
                    if (c8791wi.d() == i6) {
                        c8791wi.o();
                    }
                    c8791wi.h(str2);
                }
                return ug2;
            case 1:
                Set set = (Set) ((InterfaceC0139Bi0) obj3).k(Long.valueOf(((Number) obj).longValue()));
                if (set != null) {
                    List<RG0> list = (List) obj2;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                        for (RG0 rg0 : list) {
                            String str3 = rg0.b;
                            if ((str3 != null && set.contains(str3)) || ((str = rg0.c) != null && set.contains(str))) {
                                i++;
                                if (i < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                    }
                    if (i >= i6) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                InterfaceC7907tQ interfaceC7907tQ3 = (InterfaceC7907tQ) obj;
                BO1 bo1 = (BO1) obj3;
                if (bo1.e == i6) {
                    C2431Xj1 c2431Xj1 = (C2431Xj1) obj2;
                    if (AbstractC2894ag3.b(c2431Xj1, bo1.f) && (interfaceC7907tQ3 instanceof C8979xQ)) {
                        long[] jArr3 = c2431Xj1.a;
                        int length = jArr3.length - 2;
                        if (length >= 0) {
                            int i9 = 0;
                            while (true) {
                                long j = jArr3[i9];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i10 = 8;
                                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                                    for (?? r15 = z2; r15 < i11; r15++) {
                                        if ((j & 255) < 128) {
                                            ?? r8 = (i9 << 3) + r15;
                                            Object obj4 = c2431Xj1.b[r8];
                                            boolean z3 = c2431Xj1.c[r8] != i6;
                                            if (z3) {
                                                C8979xQ c8979xQ = (C8979xQ) interfaceC7907tQ3;
                                                interfaceC7907tQ2 = interfaceC7907tQ3;
                                                c8979xQ.U.F(obj4, bo1);
                                                if (obj4 instanceof RY) {
                                                    RY ry = (RY) obj4;
                                                    jArr2 = jArr3;
                                                    if (!((C4249fk1) c8979xQ.U.P).b(ry)) {
                                                        c8979xQ.X.G(ry);
                                                    }
                                                    C4249fk1 c4249fk1 = bo1.g;
                                                    if (c4249fk1 != null) {
                                                        c4249fk1.g(obj4);
                                                    }
                                                }
                                                if (z3) {
                                                    c2431Xj1.e(r8);
                                                }
                                                i3 = 8;
                                            } else {
                                                interfaceC7907tQ2 = interfaceC7907tQ3;
                                            }
                                            jArr2 = jArr3;
                                            if (z3) {
                                                c2431Xj1.e(r8);
                                            }
                                            i3 = 8;
                                        } else {
                                            interfaceC7907tQ2 = interfaceC7907tQ3;
                                            jArr2 = jArr3;
                                            i3 = i10;
                                        }
                                        j >>= i3;
                                        i10 = i3;
                                        i7 = 1;
                                        interfaceC7907tQ3 = interfaceC7907tQ2;
                                        jArr3 = jArr2;
                                    }
                                    interfaceC7907tQ = interfaceC7907tQ3;
                                    jArr = jArr3;
                                    i2 = i7;
                                    if (i11 == i10) {
                                    }
                                } else {
                                    interfaceC7907tQ = interfaceC7907tQ3;
                                    jArr = jArr3;
                                    i2 = i7;
                                }
                                if (i9 != length) {
                                    i9 += i2;
                                    i7 = i2;
                                    interfaceC7907tQ3 = interfaceC7907tQ;
                                    jArr3 = jArr;
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
                return ug2;
            case 3:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                C7265r12 c7265r12 = (C7265r12) obj3;
                int i12 = AbstractC9316yf3.i(c7265r12.b0.g(), 0, i6);
                int i13 = c7265r12.c0 ? i12 - i6 : -i12;
                boolean z4 = c7265r12.d0;
                int i14 = z4 ? 0 : i13;
                if (!z4) {
                    i13 = 0;
                }
                C2761aB0 c2761aB0 = new C2761aB0((AbstractC4380gE1) obj2, i14, i13, i4);
                abstractC4112fE1.a = true;
                c2761aB0.k(abstractC4112fE1);
                abstractC4112fE1.a = false;
                return ug2;
            default:
                C2600Yz2 c2600Yz2 = (C2600Yz2) obj;
                C2392Wz2 c2392Wz2 = (C2392Wz2) obj3;
                switch (AbstractC0094Ax.C(i6)) {
                    case 0:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (SA2.b(c2600Yz2.f)) {
                                c2600Yz2.i();
                            } else if (c2600Yz2.f()) {
                                int iE = SA2.e(c2600Yz2.f);
                                c2600Yz2.p(iE, iE);
                            } else {
                                int iD = SA2.d(c2600Yz2.f);
                                c2600Yz2.p(iD, iD);
                            }
                        }
                        return ug2;
                    case 1:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (SA2.b(c2600Yz2.f)) {
                                c2600Yz2.l();
                            } else if (c2600Yz2.f()) {
                                int iD2 = SA2.d(c2600Yz2.f);
                                c2600Yz2.p(iD2, iD2);
                            } else {
                                int iE2 = SA2.e(c2600Yz2.f);
                                c2600Yz2.p(iE2, iE2);
                            }
                        }
                        return ug2;
                    case 2:
                        RA2 ra2 = c2600Yz2.e;
                        ra2.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                ra2.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numD = c2600Yz2.d()) != null) {
                                    int iIntValue = numD.intValue();
                                    c2600Yz2.p(iIntValue, iIntValue);
                                }
                            } else {
                                ra2.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numE = c2600Yz2.e()) != null) {
                                    int iIntValue2 = numE.intValue();
                                    c2600Yz2.p(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        return ug2;
                    case 3:
                        RA2 ra3 = c2600Yz2.e;
                        ra3.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                ra3.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numE2 = c2600Yz2.e()) != null) {
                                    int iIntValue3 = numE2.intValue();
                                    c2600Yz2.p(iIntValue3, iIntValue3);
                                }
                            } else {
                                ra3.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numD2 = c2600Yz2.d()) != null) {
                                    int iIntValue4 = numD2.intValue();
                                    c2600Yz2.p(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        return ug2;
                    case 4:
                        c2600Yz2.j();
                        return ug2;
                    case 5:
                        c2600Yz2.k();
                        return ug2;
                    case 6:
                        c2600Yz2.n();
                        return ug2;
                    case 7:
                        c2600Yz2.m();
                        return ug2;
                    case 8:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                c2600Yz2.n();
                            } else {
                                c2600Yz2.m();
                            }
                        }
                        return ug2;
                    case 9:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                c2600Yz2.m();
                            } else {
                                c2600Yz2.n();
                            }
                        }
                        return ug2;
                    case 10:
                        if (c2600Yz2.g.O.length() > 0 && (ga2 = c2600Yz2.c) != null) {
                            int iG = c2600Yz2.g(ga2, -1);
                            c2600Yz2.p(iG, iG);
                        }
                        return ug2;
                    case 11:
                        if (c2600Yz2.g.O.length() > 0 && (ga3 = c2600Yz2.c) != null) {
                            int iG2 = c2600Yz2.g(ga3, 1);
                            c2600Yz2.p(iG2, iG2);
                        }
                        return ug2;
                    case 12:
                        if (c2600Yz2.g.O.length() > 0 && (ha2 = c2600Yz2.i) != null) {
                            int iH = c2600Yz2.h(ha2, -1);
                            c2600Yz2.p(iH, iH);
                        }
                        return ug2;
                    case TYPE_UINT32_VALUE:
                        if (c2600Yz2.g.O.length() > 0 && (ha3 = c2600Yz2.i) != null) {
                            int iH2 = c2600Yz2.h(ha3, 1);
                            c2600Yz2.p(iH2, iH2);
                        }
                        return ug2;
                    case TYPE_ENUM_VALUE:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            c2600Yz2.p(0, 0);
                        }
                        return ug2;
                    case TYPE_SFIXED32_VALUE:
                        c2600Yz2.e.a = null;
                        C0950Jd c0950Jd = c2600Yz2.g;
                        if (c0950Jd.O.length() > 0) {
                            int length2 = c0950Jd.O.length();
                            c2600Yz2.p(length2, length2);
                        }
                        return ug2;
                    case 16:
                        c2392Wz2.b.d(false);
                        return ug2;
                    case TYPE_SINT32_VALUE:
                        c2392Wz2.b.n();
                        return ug2;
                    case TYPE_SINT64_VALUE:
                        c2392Wz2.b.f();
                        return ug2;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        List listA = c2600Yz2.a(C2248Vp2.q0);
                        if (listA != null) {
                            c2392Wz2.a(listA);
                        }
                        return ug2;
                    case 20:
                        List listA2 = c2600Yz2.a(C2248Vp2.r0);
                        if (listA2 != null) {
                            c2392Wz2.a(listA2);
                        }
                        return ug2;
                    case 21:
                        List listA3 = c2600Yz2.a(C2248Vp2.s0);
                        if (listA3 != null) {
                            c2392Wz2.a(listA3);
                        }
                        return ug2;
                    case 22:
                        List listA4 = c2600Yz2.a(C2248Vp2.t0);
                        if (listA4 != null) {
                            c2392Wz2.a(listA4);
                        }
                        return ug2;
                    case 23:
                        List listA5 = c2600Yz2.a(C2288Vz2.Q);
                        if (listA5 != null) {
                            c2392Wz2.a(listA5);
                        }
                        return ug2;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        List listA6 = c2600Yz2.a(C2288Vz2.R);
                        if (listA6 != null) {
                            c2392Wz2.a(listA6);
                        }
                        return ug2;
                    case 25:
                        c2600Yz2.e.a = null;
                        C0950Jd c0950Jd2 = c2600Yz2.g;
                        if (c0950Jd2.O.length() > 0) {
                            c2600Yz2.p(0, c0950Jd2.O.length());
                        }
                        return ug2;
                    case 26:
                        c2600Yz2.i();
                        c2600Yz2.o();
                        return ug2;
                    case 27:
                        c2600Yz2.l();
                        c2600Yz2.o();
                        return ug2;
                    case 28:
                        if (c2600Yz2.g.O.length() > 0 && (ga4 = c2600Yz2.c) != null) {
                            int iG3 = c2600Yz2.g(ga4, -1);
                            c2600Yz2.p(iG3, iG3);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 29:
                        if (c2600Yz2.g.O.length() > 0 && (ga5 = c2600Yz2.c) != null) {
                            int iG4 = c2600Yz2.g(ga5, 1);
                            c2600Yz2.p(iG4, iG4);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 30:
                        if (c2600Yz2.g.O.length() > 0 && (ha4 = c2600Yz2.i) != null) {
                            int iH3 = c2600Yz2.h(ha4, -1);
                            c2600Yz2.p(iH3, iH3);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 31:
                        if (c2600Yz2.g.O.length() > 0 && (ha5 = c2600Yz2.i) != null) {
                            int iH4 = c2600Yz2.h(ha5, 1);
                            c2600Yz2.p(iH4, iH4);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 32:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            c2600Yz2.p(0, 0);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 33:
                        c2600Yz2.e.a = null;
                        C0950Jd c0950Jd3 = c2600Yz2.g;
                        if (c0950Jd3.O.length() > 0) {
                            int length3 = c0950Jd3.O.length();
                            c2600Yz2.p(length3, length3);
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 34:
                        RA2 ra4 = c2600Yz2.e;
                        ra4.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                ra4.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numE3 = c2600Yz2.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    c2600Yz2.p(iIntValue5, iIntValue5);
                                }
                            } else {
                                ra4.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numD3 = c2600Yz2.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    c2600Yz2.p(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 35:
                        RA2 ra5 = c2600Yz2.e;
                        ra5.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                ra5.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numD4 = c2600Yz2.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    c2600Yz2.p(iIntValue7, iIntValue7);
                                }
                            } else {
                                ra5.a = null;
                                if (c2600Yz2.g.O.length() > 0 && (numE4 = c2600Yz2.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    c2600Yz2.p(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 36:
                        c2600Yz2.j();
                        c2600Yz2.o();
                        return ug2;
                    case 37:
                        c2600Yz2.k();
                        c2600Yz2.o();
                        return ug2;
                    case 38:
                        c2600Yz2.n();
                        c2600Yz2.o();
                        return ug2;
                    case 39:
                        c2600Yz2.m();
                        c2600Yz2.o();
                        return ug2;
                    case 40:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                c2600Yz2.n();
                            } else {
                                c2600Yz2.m();
                            }
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 41:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            if (c2600Yz2.f()) {
                                c2600Yz2.m();
                            } else {
                                c2600Yz2.n();
                            }
                        }
                        c2600Yz2.o();
                        return ug2;
                    case 42:
                        c2600Yz2.e.a = null;
                        if (c2600Yz2.g.O.length() > 0) {
                            long j2 = c2600Yz2.f;
                            int i15 = SA2.c;
                            int i16 = (int) (j2 & 4294967295L);
                            c2600Yz2.p(i16, i16);
                        }
                        return ug2;
                    case 43:
                        if (c2392Wz2.e) {
                            c2392Wz2.a.u.k(new C8325uz0(c2392Wz2.l));
                        } else {
                            c2392Wz2.a(Collections.singletonList(new XM("\n", 1)));
                        }
                        return ug2;
                    case 44:
                        if (c2392Wz2.e) {
                            ((C4696hQ1) obj2).O = false;
                        } else {
                            c2392Wz2.a(Collections.singletonList(new XM("\t", 1)));
                        }
                        return ug2;
                    case 45:
                        PG2 pg2 = c2392Wz2.h;
                        if (pg2 != null) {
                            pg2.a(C6775pA2.a(c2600Yz2.h, c2600Yz2.g, c2600Yz2.f, 4));
                        }
                        PG2 pg3 = c2392Wz2.h;
                        if (pg3 != null) {
                            RA0 ra1 = pg3.b;
                            if (ra1 != null && (ra0 = (RA0) ra1.P) != null) {
                                pg3.b = ra0;
                                pg3.d -= ((C6775pA2) ra1.Q).a.O.length();
                                pg3.c = new RA0(pg3.c, (C6775pA2) ra1.Q, z2, i5);
                                c6775pA2 = (C6775pA2) ra0.Q;
                            }
                            if (c6775pA2 != null) {
                                c2392Wz2.k.k(c6775pA2);
                            }
                        }
                        return ug2;
                    case 46:
                        PG2 pg4 = c2392Wz2.h;
                        if (pg4 != null) {
                            RA0 ra6 = pg4.c;
                            if (ra6 != null) {
                                pg4.c = (RA0) ra6.P;
                                C6775pA2 c6775pA3 = (C6775pA2) ra6.Q;
                                pg4.b = new RA0(pg4.b, c6775pA3, z2, i5);
                                pg4.d = c6775pA3.a.O.length() + pg4.d;
                                c6775pA2 = (C6775pA2) ra6.Q;
                            }
                            if (c6775pA2 != null) {
                                c2392Wz2.k.k(c6775pA2);
                            }
                        }
                        return ug2;
                    default:
                        return ug2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8269ul0(Serializable serializable, AbstractList abstractList, int i, int i2) {
        super(1);
        this.P = i2;
        this.R = serializable;
        this.S = abstractList;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8269ul0(Object obj, int i, Object obj2, int i2) {
        super(1);
        this.P = i2;
        this.R = obj;
        this.Q = i;
        this.S = obj2;
    }
}
