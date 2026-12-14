package defpackage;

import androidx.compose.animation.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5665l3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665l3(int i, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, C8534vk1 c8534vk1, InterfaceC0555Fi0 interfaceC0555Fi3) {
        super(2);
        this.P = 10;
        this.R = i;
        this.S = interfaceC0555Fi0;
        this.T = jn;
        this.U = interfaceC0555Fi1;
        this.Q = interfaceC0555Fi2;
        this.V = c8534vk1;
        this.W = interfaceC0555Fi3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        ArrayList arrayList;
        ArrayList arrayList2;
        C6405no c6405no;
        Object obj6;
        Integer numValueOf;
        int iIntValue;
        int iV;
        int iA;
        Object obj7;
        Object obj8;
        int iV2;
        int iV3;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(1801434193);
                    boolean zG = c7639sQ.g((String) this.S) | c7639sQ.g((String) this.T) | c7639sQ.g((String) this.U);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.Q;
                    boolean zG2 = zG | c7639sQ.g(interfaceC0139Bi0);
                    Object objQ = c7639sQ.Q();
                    if (zG2 || objQ == C6300nQ.a) {
                        objQ = new C5397k3(this.R, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, (C8878x22) interfaceC0139Bi0, (String) this.S, (String) this.T, (String) this.U);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, MN.f, c7639sQ, 805306368, 510);
                }
                return UG2.a;
            case 1:
                ((Number) obj2).intValue();
                Ca3.a((OE2) this.S, (InterfaceC3170bi1) this.T, (InterfaceC0139Bi0) this.Q, (X8) this.U, (InterfaceC0139Bi0) this.V, (JN) ((InterfaceC0763Hi0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 2:
                ((Number) obj2).intValue();
                a.d((OE2) this.S, (InterfaceC0139Bi0) this.Q, (InterfaceC3170bi1) this.T, (C4616h70) this.U, (B80) this.V, (JN) ((InterfaceC0659Gi0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 3:
                ((Number) obj2).intValue();
                AbstractC7713sg3.a((InterfaceC3170bi1) this.S, (E92) this.T, (DA) this.U, (EA) this.Q, (C6685or) this.V, (JN) ((InterfaceC0659Gi0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 4:
                ((Number) obj2).intValue();
                AbstractC5307jh3.u((NM) this.U, (PE) this.Q, (String) this.S, (String) this.T, (InterfaceC0035Ai0) this.V, (InterfaceC0035Ai0) this.W, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 5:
                ((Number) obj2).intValue();
                ((JN) this.S).h((String) this.T, (String) this.U, (Integer) this.Q, (Boolean) this.V, (Boolean) this.W, (C7639sQ) obj, Gf3.e(this.R) | 1);
                return UG2.a;
            case 6:
                ((Number) obj2).intValue();
                V93.f((ED0) this.S, (C2397Xb) ((InterfaceC0035Ai0) this.T), (C7720si0) ((InterfaceC0035Ai0) this.U), (C7720si0) ((InterfaceC0035Ai0) this.Q), (C7988ti0) ((InterfaceC0035Ai0) this.V), (TZ0) ((InterfaceC0035Ai0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 7:
                ((Number) obj2).intValue();
                AbstractC8492vb3.f((String) this.S, (String) this.T, (String) this.U, (InterfaceC0035Ai0) this.Q, (InterfaceC0035Ai0) this.V, (InterfaceC3170bi1) this.W, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 8:
                ((Number) obj2).intValue();
                Xa3.e((KA1) this.S, (C5434kA1) this.T, (OA1) ((InterfaceC0035Ai0) this.U), (OA1) ((InterfaceC0035Ai0) this.Q), (OA1) ((InterfaceC0035Ai0) this.V), (OA1) ((InterfaceC0035Ai0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 9:
                ((Number) obj2).intValue();
                AbstractC3672db3.b((C3724dn) this.S, (Set) this.T, (InterfaceC6123mk1) ((InterfaceC2232Vl2) this.U), (InterfaceC3170bi1) this.Q, (InterfaceC0035Ai0) this.V, (TW0) ((InterfaceC0035Ai0) this.W), (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
            case 10:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC4996iY1.b(this.R, (InterfaceC0555Fi0) this.S, (JN) ((InterfaceC0659Gi0) this.T), (InterfaceC0555Fi0) this.U, (InterfaceC0555Fi0) this.Q, (C8534vk1) this.V, (InterfaceC0555Fi0) this.W, c7639sQ2, 0);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    UU2 uu2 = (UU2) this.S;
                    InterfaceC4802ho2 interfaceC4802ho2 = (InterfaceC4802ho2) this.T;
                    C3296cB0 c3296cB0 = new C3296cB0(uu2, interfaceC4802ho2);
                    ((InterfaceC0659Gi0) this.W).i(new C2175Ux1(androidx.compose.foundation.layout.a.g(c3296cB0, interfaceC4802ho2.getLayoutDirection()), ((List) this.U).isEmpty() ? c3296cB0.d() : interfaceC4802ho2.z0(this.R), androidx.compose.foundation.layout.a.f(c3296cB0, interfaceC4802ho2.getLayoutDirection()), (((List) this.Q).isEmpty() || (num = (Integer) this.V) == null) ? c3296cB0.c() : interfaceC4802ho2.z0(num.intValue())), c7639sQ3, 0);
                }
                return UG2.a;
            case 12:
                InterfaceC4802ho2 interfaceC4802ho3 = (InterfaceC4802ho2) obj;
                long j = ((C5772lS) obj2).a;
                int i = C5772lS.i(j);
                int iH = C5772lS.h(j);
                long jB = C5772lS.b(j, 0, 0, 0, 0, 10);
                List listF0 = interfaceC4802ho3.f0(EnumC5262jY1.O, (InterfaceC0555Fi0) this.S);
                ArrayList arrayList3 = new ArrayList(listF0.size());
                int size = listF0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList3.add(((InterfaceC2299Wc1) listF0.get(i2)).b(jB));
                }
                if (arrayList3.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList3.get(0);
                    int i3 = ((AbstractC4380gE1) obj3).P;
                    int iF = AbstractC6820pM.f(arrayList3);
                    if (1 <= iF) {
                        int i4 = 1;
                        while (true) {
                            Object obj9 = arrayList3.get(i4);
                            int i5 = ((AbstractC4380gE1) obj9).P;
                            if (i3 < i5) {
                                obj3 = obj9;
                                i3 = i5;
                            }
                            if (i4 != iF) {
                                i4++;
                            }
                        }
                    }
                }
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) obj3;
                int i6 = abstractC4380gE1 != null ? abstractC4380gE1.P : 0;
                List listF1 = interfaceC4802ho3.f0(EnumC5262jY1.Q, (InterfaceC0555Fi0) this.T);
                ArrayList arrayList4 = new ArrayList(listF1.size());
                int size2 = listF1.size();
                int i7 = 0;
                while (true) {
                    UU2 uu3 = (UU2) this.Q;
                    if (i7 >= size2) {
                        if (arrayList4.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList4.get(0);
                            int i8 = ((AbstractC4380gE1) obj4).P;
                            int iF2 = AbstractC6820pM.f(arrayList4);
                            if (1 <= iF2) {
                                Object obj10 = obj4;
                                int i9 = i8;
                                int i10 = 1;
                                while (true) {
                                    Object obj11 = arrayList4.get(i10);
                                    int i11 = ((AbstractC4380gE1) obj11).P;
                                    if (i9 < i11) {
                                        obj10 = obj11;
                                        i9 = i11;
                                    }
                                    if (i10 != iF2) {
                                        i10++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) obj4;
                        int i12 = abstractC4380gE2 != null ? abstractC4380gE2.P : 0;
                        if (arrayList4.isEmpty()) {
                            arrayList = arrayList4;
                            obj5 = null;
                        } else {
                            obj5 = arrayList4.get(0);
                            int i13 = ((AbstractC4380gE1) obj5).O;
                            int iF3 = AbstractC6820pM.f(arrayList4);
                            if (1 <= iF3) {
                                Object obj12 = obj5;
                                int i14 = i13;
                                int i15 = 1;
                                while (true) {
                                    Object obj13 = arrayList4.get(i15);
                                    arrayList = arrayList4;
                                    int i16 = ((AbstractC4380gE1) obj13).O;
                                    if (i14 < i16) {
                                        i14 = i16;
                                        obj12 = obj13;
                                    }
                                    if (i15 != iF3) {
                                        i15++;
                                        arrayList4 = arrayList;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                        }
                        AbstractC4380gE1 abstractC4380gE3 = (AbstractC4380gE1) obj5;
                        int i17 = abstractC4380gE3 != null ? abstractC4380gE3.O : 0;
                        List listF2 = interfaceC4802ho3.f0(EnumC5262jY1.R, (InterfaceC0555Fi0) this.U);
                        ArrayList arrayList5 = new ArrayList(listF2.size());
                        int size3 = listF2.size();
                        int i18 = 0;
                        while (i18 < size3) {
                            List list = listF2;
                            int i19 = size3;
                            AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) listF2.get(i18)).b(AbstractC5848li3.o(jB, (-uu3.d(interfaceC4802ho3, interfaceC4802ho3.getLayoutDirection())) - uu3.c(interfaceC4802ho3, interfaceC4802ho3.getLayoutDirection()), -uu3.a(interfaceC4802ho3)));
                            if (abstractC4380gE1B.P == 0 || abstractC4380gE1B.O == 0) {
                                abstractC4380gE1B = null;
                            }
                            if (abstractC4380gE1B != null) {
                                arrayList5.add(abstractC4380gE1B);
                            }
                            i18++;
                            listF2 = list;
                            size3 = i19;
                        }
                        boolean z = !arrayList5.isEmpty();
                        int i20 = this.R;
                        if (z) {
                            if (arrayList5.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList5.get(0);
                                int i21 = ((AbstractC4380gE1) obj7).O;
                                int iF4 = AbstractC6820pM.f(arrayList5);
                                if (1 <= iF4) {
                                    int i22 = i21;
                                    int i23 = 1;
                                    while (true) {
                                        Object obj14 = arrayList5.get(i23);
                                        Object obj15 = obj7;
                                        int i24 = ((AbstractC4380gE1) obj14).O;
                                        if (i22 < i24) {
                                            i22 = i24;
                                            obj7 = obj14;
                                        } else {
                                            obj7 = obj15;
                                        }
                                        if (i23 != iF4) {
                                            i23++;
                                        }
                                    }
                                }
                            }
                            int i25 = ((AbstractC4380gE1) obj7).O;
                            if (arrayList5.isEmpty()) {
                                arrayList2 = arrayList5;
                                obj8 = null;
                            } else {
                                obj8 = arrayList5.get(0);
                                int i26 = ((AbstractC4380gE1) obj8).P;
                                int iF5 = AbstractC6820pM.f(arrayList5);
                                if (1 <= iF5) {
                                    int i27 = 1;
                                    Object obj16 = obj8;
                                    int i28 = i26;
                                    while (true) {
                                        Object obj17 = arrayList5.get(i27);
                                        arrayList2 = arrayList5;
                                        int i29 = ((AbstractC4380gE1) obj17).P;
                                        if (i28 < i29) {
                                            i28 = i29;
                                            obj16 = obj17;
                                        }
                                        if (i27 != iF5) {
                                            i27++;
                                            arrayList5 = arrayList2;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    arrayList2 = arrayList5;
                                }
                            }
                            int i30 = ((AbstractC4380gE1) obj8).P;
                            boolean z2 = i20 == 0;
                            EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
                            if (z2) {
                                if (interfaceC4802ho3.getLayoutDirection() == enumC8144uI0) {
                                    iV2 = interfaceC4802ho3.V(AbstractC4996iY1.a);
                                } else {
                                    iV3 = interfaceC4802ho3.V(AbstractC4996iY1.a);
                                    iV2 = (i - iV3) - i25;
                                }
                            } else if (i20 != 2 && i20 != 3) {
                                iV2 = (i - i25) / 2;
                            } else if (interfaceC4802ho3.getLayoutDirection() == enumC8144uI0) {
                                iV3 = interfaceC4802ho3.V(AbstractC4996iY1.a);
                                iV2 = (i - iV3) - i25;
                            } else {
                                iV2 = interfaceC4802ho3.V(AbstractC4996iY1.a);
                            }
                            c6405no = new C6405no(iV2, i30);
                        } else {
                            arrayList2 = arrayList5;
                            c6405no = null;
                        }
                        List listF3 = interfaceC4802ho3.f0(EnumC5262jY1.S, new JN(new I8((InterfaceC0555Fi0) this.V, 12), true, -2146438447));
                        ArrayList arrayList6 = new ArrayList(listF3.size());
                        int size4 = listF3.size();
                        for (int i31 = 0; i31 < size4; i31++) {
                            arrayList6.add(((InterfaceC2299Wc1) listF3.get(i31)).b(jB));
                        }
                        if (arrayList6.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList6.get(0);
                            int i32 = ((AbstractC4380gE1) obj6).P;
                            int iF6 = AbstractC6820pM.f(arrayList6);
                            int i33 = 1;
                            if (1 <= iF6) {
                                while (true) {
                                    Object obj18 = arrayList6.get(i33);
                                    Object obj19 = obj6;
                                    int i34 = ((AbstractC4380gE1) obj18).P;
                                    if (i32 < i34) {
                                        i32 = i34;
                                        obj6 = obj18;
                                    } else {
                                        obj6 = obj19;
                                    }
                                    if (i33 != iF6) {
                                        i33++;
                                    }
                                }
                            }
                        }
                        AbstractC4380gE1 abstractC4380gE4 = (AbstractC4380gE1) obj6;
                        Integer numValueOf2 = abstractC4380gE4 != null ? Integer.valueOf(abstractC4380gE4.P) : null;
                        if (c6405no != null) {
                            int i35 = c6405no.b;
                            if (numValueOf2 == null || i20 == 3) {
                                iV = interfaceC4802ho3.V(AbstractC4996iY1.a) + i35;
                                iA = uu3.a(interfaceC4802ho3);
                            } else {
                                iV = numValueOf2.intValue() + i35;
                                iA = interfaceC4802ho3.V(AbstractC4996iY1.a);
                            }
                            numValueOf = Integer.valueOf(iA + iV);
                        } else {
                            numValueOf = null;
                        }
                        if (i12 != 0) {
                            iIntValue = i12 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : uu3.a(interfaceC4802ho3));
                        } else {
                            iIntValue = 0;
                        }
                        C6405no c6405no2 = c6405no;
                        List listF4 = interfaceC4802ho3.f0(EnumC5262jY1.P, new JN(new C5665l3((UU2) this.Q, interfaceC4802ho3, arrayList3, i6, arrayList6, numValueOf2, (JN) ((InterfaceC0659Gi0) this.W), 11), true, -1213360416));
                        ArrayList arrayList7 = new ArrayList(listF4.size());
                        int size5 = listF4.size();
                        for (int i36 = 0; i36 < size5; i36++) {
                            arrayList7.add(((InterfaceC2299Wc1) listF4.get(i36)).b(jB));
                        }
                        return interfaceC4802ho3.q(i, iH, R50.O, new C4728hY1(arrayList7, arrayList3, arrayList, arrayList6, c6405no2, i, i17, (UU2) this.Q, interfaceC4802ho3, iH, iIntValue, numValueOf2, arrayList2, numValueOf));
                    }
                    arrayList4.add(((InterfaceC2299Wc1) listF1.get(i7)).b(AbstractC5848li3.o(jB, (-uu3.d(interfaceC4802ho3, interfaceC4802ho3.getLayoutDirection())) - uu3.c(interfaceC4802ho3, interfaceC4802ho3.getLayoutDirection()), -uu3.a(interfaceC4802ho3))));
                    i7++;
                }
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC1984Tb2.d((C3671db2) this.S, (C0633Gb2) ((InterfaceC0035Ai0) this.T), (C0633Gb2) ((InterfaceC0035Ai0) this.U), (C7038q92) ((InterfaceC0035Ai0) this.Q), (InterfaceC0035Ai0) this.V, (InterfaceC0035Ai0) this.W, (C7639sQ) obj, Gf3.e(this.R | 1));
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665l3(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8878x22 c8878x22, String str, String str2, String str3) {
        super(2);
        this.P = 0;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.Q = c8878x22;
        this.R = i;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665l3(NM nm, PE pe, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, int i) {
        super(2);
        this.P = 4;
        this.U = nm;
        this.Q = pe;
        this.S = str;
        this.T = str2;
        this.V = interfaceC0035Ai0;
        this.W = interfaceC0035Ai1;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665l3(OE2 oe2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, JN jn, int i) {
        super(2);
        this.P = 2;
        this.S = oe2;
        this.Q = interfaceC0139Bi0;
        this.T = interfaceC3170bi1;
        this.U = c4616h70;
        this.V = b80;
        this.W = jn;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665l3(OE2 oe2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, X8 x8, InterfaceC0139Bi0 interfaceC0139Bi1, JN jn, int i) {
        super(2);
        this.P = 1;
        this.S = oe2;
        this.T = interfaceC3170bi1;
        this.Q = interfaceC0139Bi0;
        this.U = x8;
        this.V = interfaceC0139Bi1;
        this.W = jn;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5665l3(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, JN jn, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.R = i;
        this.Q = obj4;
        this.V = obj5;
        this.W = jn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5665l3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.Q = obj4;
        this.V = obj5;
        this.W = obj6;
        this.R = i;
    }
}
