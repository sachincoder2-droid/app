package defpackage;

import androidx.compose.ui.layout.a;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: pw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6975pw1 implements InterfaceC2611Zc1 {
    public final InterfaceC0139Bi0 a;
    public final boolean b;
    public final float c;
    public final InterfaceC1967Sx1 d;

    public C6975pw1(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, float f, InterfaceC1967Sx1 interfaceC1967Sx1) {
        this.a = interfaceC0139Bi0;
        this.b = z;
        this.c = f;
        this.d = interfaceC1967Sx1;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
        return c(jc0, list, i, C7884tK0.X);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        return d(jc0, list, i, C7884tK0.Y);
    }

    public final int c(JC0 jc0, List list, int i, InterfaceC0555Fi0 interfaceC0555Fi0) {
        Object obj;
        int iZ;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj), "Leading")) {
                break;
            }
            i3++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) obj;
        if (interfaceC2299Wc1 != null) {
            iZ = i == Integer.MAX_VALUE ? i : i - interfaceC2299Wc1.Z(Reader.READ_DONE);
            iIntValue = ((Number) interfaceC0555Fi0.j(interfaceC2299Wc1, Integer.valueOf(i))).intValue();
        } else {
            iZ = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) obj2;
        if (interfaceC2299Wc2 != null) {
            int iZ2 = interfaceC2299Wc2.Z(Reader.READ_DONE);
            if (iZ != Integer.MAX_VALUE) {
                iZ -= iZ2;
            }
            iIntValue2 = ((Number) interfaceC0555Fi0.j(interfaceC2299Wc2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj3), "Label")) {
                break;
            }
            i5++;
        }
        Object obj8 = (InterfaceC2299Wc1) obj3;
        int iIntValue4 = obj8 != null ? ((Number) interfaceC0555Fi0.j(obj8, Integer.valueOf(ZF2.k(this.c, iZ, i)))).intValue() : 0;
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj4), "Prefix")) {
                break;
            }
            i6++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) obj4;
        if (interfaceC2299Wc3 != null) {
            iIntValue3 = ((Number) interfaceC0555Fi0.j(interfaceC2299Wc3, Integer.valueOf(iZ))).intValue();
            int iZ3 = interfaceC2299Wc3.Z(Reader.READ_DONE);
            if (iZ != Integer.MAX_VALUE) {
                iZ -= iZ3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i7);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj5), "Suffix")) {
                break;
            }
            i7++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc4 = (InterfaceC2299Wc1) obj5;
        if (interfaceC2299Wc4 != null) {
            int iIntValue5 = ((Number) interfaceC0555Fi0.j(interfaceC2299Wc4, Integer.valueOf(iZ))).intValue();
            int iZ4 = interfaceC2299Wc4.Z(Reader.READ_DONE);
            if (iZ != Integer.MAX_VALUE) {
                iZ -= iZ4;
            }
            i2 = iIntValue5;
        } else {
            i2 = 0;
        }
        int size6 = list.size();
        for (int i8 = 0; i8 < size6; i8++) {
            Object obj9 = list.get(i8);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj9), "TextField")) {
                int iIntValue6 = ((Number) interfaceC0555Fi0.j(obj9, Integer.valueOf(iZ))).intValue();
                int size7 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i9);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj6), "Hint")) {
                        break;
                    }
                    i9++;
                }
                Object obj10 = (InterfaceC2299Wc1) obj6;
                int iIntValue7 = obj10 != null ? ((Number) interfaceC0555Fi0.j(obj10, Integer.valueOf(iZ))).intValue() : 0;
                int size8 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i10);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i10++;
                }
                Object obj12 = (InterfaceC2299Wc1) obj7;
                return AbstractC6439nw1.c(iIntValue, iIntValue2, iIntValue3, i2, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) interfaceC0555Fi0.j(obj12, Integer.valueOf(i))).intValue() : 0, this.c, AbstractC2184Uz2.a, jc0.a(), this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int d(JC0 jc0, List list, int i, InterfaceC0555Fi0 interfaceC0555Fi0) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj7), "TextField")) {
                int iIntValue = ((Number) interfaceC0555Fi0.j(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) obj2;
                int iIntValue2 = interfaceC2299Wc1 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc1, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) obj3;
                int iIntValue3 = interfaceC2299Wc2 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) obj4;
                int iIntValue4 = interfaceC2299Wc3 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                InterfaceC2299Wc1 interfaceC2299Wc4 = (InterfaceC2299Wc1) obj5;
                int iIntValue5 = interfaceC2299Wc4 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                InterfaceC2299Wc1 interfaceC2299Wc5 = (InterfaceC2299Wc1) obj6;
                int iIntValue6 = interfaceC2299Wc5 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (AbstractC2894ag3.b(AbstractC2184Uz2.d((InterfaceC2299Wc1) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                InterfaceC2299Wc1 interfaceC2299Wc6 = (InterfaceC2299Wc1) obj;
                return AbstractC6439nw1.d(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC2299Wc6 != null ? ((Number) interfaceC0555Fi0.j(interfaceC2299Wc6, Integer.valueOf(i))).intValue() : 0, this.c, AbstractC2184Uz2.a, jc0.a(), this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        AbstractC4380gE1 abstractC4380gE1;
        Object obj5;
        Object obj6;
        Object obj7;
        InterfaceC1967Sx1 interfaceC1967Sx1 = this.d;
        int iV = interfaceC3145bd1.V(interfaceC1967Sx1.c());
        long jB = C5772lS.b(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj), "Leading")) {
                break;
            }
            i++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) obj;
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1 != null ? interfaceC2299Wc1.b(jB) : null;
        int iF = AbstractC2184Uz2.f(abstractC4380gE1B);
        int iMax = Math.max(0, AbstractC2184Uz2.e(abstractC4380gE1B));
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i2);
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj2), "Trailing")) {
                break;
            }
            i2++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) obj2;
        AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc2 != null ? interfaceC2299Wc2.b(AbstractC5848li3.p(-iF, 0, 2, jB)) : null;
        int iF2 = AbstractC2184Uz2.f(abstractC4380gE1B2) + iF;
        int iMax2 = Math.max(iMax, AbstractC2184Uz2.e(abstractC4380gE1B2));
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i3);
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj3), "Prefix")) {
                break;
            }
            i3++;
        }
        InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) obj3;
        AbstractC4380gE1 abstractC4380gE1B3 = interfaceC2299Wc3 != null ? interfaceC2299Wc3.b(AbstractC5848li3.p(-iF2, 0, 2, jB)) : null;
        int iF3 = AbstractC2184Uz2.f(abstractC4380gE1B3) + iF2;
        int iMax3 = Math.max(iMax2, AbstractC2184Uz2.e(abstractC4380gE1B3));
        int size4 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i4);
            int i5 = size4;
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj4), "Suffix")) {
                break;
            }
            i4++;
            size4 = i5;
        }
        InterfaceC2299Wc1 interfaceC2299Wc4 = (InterfaceC2299Wc1) obj4;
        AbstractC4380gE1 abstractC4380gE1B4 = interfaceC2299Wc4 != null ? interfaceC2299Wc4.b(AbstractC5848li3.p(-iF3, 0, 2, jB)) : null;
        int iF4 = AbstractC2184Uz2.f(abstractC4380gE1B4) + iF3;
        int iMax4 = Math.max(iMax3, AbstractC2184Uz2.e(abstractC4380gE1B4));
        InterfaceC3145bd1 interfaceC3145bd2 = interfaceC3145bd1;
        int iV2 = interfaceC3145bd2.V(interfaceC1967Sx1.b(interfaceC3145bd1.getLayoutDirection())) + interfaceC3145bd2.V(interfaceC1967Sx1.a(interfaceC3145bd1.getLayoutDirection()));
        int i6 = -iF4;
        C6975pw1 c6975pw1 = this;
        int iK = ZF2.k(c6975pw1.c, i6 - iV2, -iV2);
        int i7 = -iV;
        AbstractC4380gE1 abstractC4380gE2 = abstractC4380gE1B4;
        long jO = AbstractC5848li3.o(jB, iK, i7);
        int size5 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size5) {
                abstractC4380gE1 = abstractC4380gE2;
                obj5 = null;
                break;
            }
            obj5 = list.get(i8);
            int i9 = size5;
            abstractC4380gE1 = abstractC4380gE2;
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj5), "Label")) {
                break;
            }
            i8++;
            abstractC4380gE2 = abstractC4380gE1;
            size5 = i9;
        }
        InterfaceC2299Wc1 interfaceC2299Wc5 = (InterfaceC2299Wc1) obj5;
        AbstractC4380gE1 abstractC4380gE1B5 = interfaceC2299Wc5 != null ? interfaceC2299Wc5.b(jO) : null;
        c6975pw1.a.k(new C2088Ub2(abstractC4380gE1B5 != null ? AbstractC4986iW.a(abstractC4380gE1B5.O, abstractC4380gE1B5.P) : 0L));
        int size6 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i10);
            int i11 = size6;
            if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj6), "Supporting")) {
                break;
            }
            i10++;
            size6 = i11;
        }
        InterfaceC2299Wc1 interfaceC2299Wc6 = (InterfaceC2299Wc1) obj6;
        int iA0 = interfaceC2299Wc6 != null ? interfaceC2299Wc6.a0(C5772lS.k(j)) : 0;
        int iMax5 = Math.max(AbstractC2184Uz2.e(abstractC4380gE1B5) / 2, interfaceC3145bd2.V(interfaceC1967Sx1.d()));
        long jB2 = C5772lS.b(AbstractC5848li3.o(j, i6, (i7 - iMax5) - iA0), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i12 = 0;
        while (i12 < size7) {
            int i13 = size7;
            InterfaceC2299Wc1 interfaceC2299Wc7 = (InterfaceC2299Wc1) list.get(i12);
            int i14 = i12;
            if (AbstractC2894ag3.b(a.a(interfaceC2299Wc7), "TextField")) {
                AbstractC4380gE1 abstractC4380gE1B6 = interfaceC2299Wc7.b(jB2);
                long jB3 = C5772lS.b(jB2, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i15);
                    int i16 = size8;
                    if (AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj7), "Hint")) {
                        break;
                    }
                    i15++;
                    size8 = i16;
                }
                InterfaceC2299Wc1 interfaceC2299Wc8 = (InterfaceC2299Wc1) obj7;
                AbstractC4380gE1 abstractC4380gE1B7 = interfaceC2299Wc8 != null ? interfaceC2299Wc8.b(jB3) : null;
                int iMax6 = Math.max(iMax4, Math.max(AbstractC2184Uz2.e(abstractC4380gE1B6), AbstractC2184Uz2.e(abstractC4380gE1B7)) + iMax5 + iV);
                int iD = AbstractC6439nw1.d(AbstractC2184Uz2.f(abstractC4380gE1B), AbstractC2184Uz2.f(abstractC4380gE1B2), AbstractC2184Uz2.f(abstractC4380gE1B3), AbstractC2184Uz2.f(abstractC4380gE1), abstractC4380gE1B6.O, AbstractC2184Uz2.f(abstractC4380gE1B5), AbstractC2184Uz2.f(abstractC4380gE1B7), c6975pw1.c, j, interfaceC3145bd1.a(), c6975pw1.d);
                AbstractC4380gE1 abstractC4380gE1B8 = interfaceC2299Wc6 != null ? interfaceC2299Wc6.b(C5772lS.b(AbstractC5848li3.p(0, -iMax6, 1, jB), 0, iD, 0, 0, 9)) : null;
                int iE = AbstractC2184Uz2.e(abstractC4380gE1B8);
                int iC = AbstractC6439nw1.c(AbstractC2184Uz2.e(abstractC4380gE1B), AbstractC2184Uz2.e(abstractC4380gE1B2), AbstractC2184Uz2.e(abstractC4380gE1B3), AbstractC2184Uz2.e(abstractC4380gE1), abstractC4380gE1B6.P, AbstractC2184Uz2.e(abstractC4380gE1B5), AbstractC2184Uz2.e(abstractC4380gE1B7), AbstractC2184Uz2.e(abstractC4380gE1B8), c6975pw1.c, j, interfaceC3145bd1.a(), c6975pw1.d);
                int i17 = iC - iE;
                int size9 = list.size();
                for (int i18 = 0; i18 < size9; i18++) {
                    InterfaceC2299Wc1 interfaceC2299Wc9 = (InterfaceC2299Wc1) list.get(i18);
                    if (AbstractC2894ag3.b(a.a(interfaceC2299Wc9), "Container")) {
                        return interfaceC3145bd1.q(iD, iC, R50.O, new C6707ow1(iC, iD, abstractC4380gE1B, abstractC4380gE1B2, abstractC4380gE1B3, abstractC4380gE1, abstractC4380gE1B6, abstractC4380gE1B5, abstractC4380gE1B7, interfaceC2299Wc9.b(AbstractC5848li3.a(iD != Integer.MAX_VALUE ? iD : 0, iD, i17 != Integer.MAX_VALUE ? i17 : 0, i17)), abstractC4380gE1B8, this, interfaceC3145bd1));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i12 = i14 + 1;
            size7 = i13;
            c6975pw1 = this;
            interfaceC3145bd2 = interfaceC3145bd2;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
        return c(jc0, list, i, C7884tK0.Z);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int i(JC0 jc0, List list, int i) {
        return d(jc0, list, i, C7884tK0.a0);
    }
}
