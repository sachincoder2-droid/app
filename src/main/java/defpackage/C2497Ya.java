package defpackage;

import androidx.compose.ui.layout.a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2497Ya implements InterfaceC2611Zc1 {
    public static final C2497Ya b = new C2497Ya(0);
    public static final C2497Ya c = new C2497Ya(1);
    public static final C2497Ya d = new C2497Ya(2);
    public static final C2497Ya e = new C2497Ya(3);
    public static final C2497Ya f = new C2497Ya(4);
    public static final C2497Ya g = new C2497Ya(5);
    public static final C2497Ya h = new C2497Ya(6);
    public static final C2497Ya i = new C2497Ya(7);
    public static final C2497Ya j = new C2497Ya(8);
    public final /* synthetic */ int a;

    public /* synthetic */ C2497Ya(int i2) {
        this.a = i2;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j2) {
        Object obj;
        int iMax;
        AbstractC4380gE1 abstractC4380gE1B;
        Object obj2;
        Object obj3;
        int i2;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(((InterfaceC2299Wc1) list.get(i3)).b(j2));
                }
                int i4 = 1;
                Object obj4 = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i5 = ((AbstractC4380gE1) obj).O;
                    int iF = AbstractC6820pM.f(arrayList);
                    if (1 <= iF) {
                        int i6 = 1;
                        while (true) {
                            Object obj5 = arrayList.get(i6);
                            int i7 = ((AbstractC4380gE1) obj5).O;
                            if (i5 < i7) {
                                obj = obj5;
                                i5 = i7;
                            }
                            if (i6 != iF) {
                                i6++;
                            }
                        }
                    }
                }
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) obj;
                int iK = abstractC4380gE1 != null ? abstractC4380gE1.O : C5772lS.k(j2);
                if (!arrayList.isEmpty()) {
                    Object obj6 = arrayList.get(0);
                    int i8 = ((AbstractC4380gE1) obj6).P;
                    int iF2 = AbstractC6820pM.f(arrayList);
                    if (1 <= iF2) {
                        while (true) {
                            Object obj7 = arrayList.get(i4);
                            int i9 = ((AbstractC4380gE1) obj7).P;
                            if (i8 < i9) {
                                obj6 = obj7;
                                i8 = i9;
                            }
                            if (i4 != iF2) {
                                i4++;
                            }
                        }
                    }
                    obj4 = obj6;
                }
                AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) obj4;
                return interfaceC3145bd1.q(iK, abstractC4380gE2 != null ? abstractC4380gE2.P : C5772lS.j(j2), R50.O, new C2393Xa(0, arrayList));
            case 1:
                int size2 = list.size();
                R50 r50 = R50.O;
                int i10 = 0;
                if (size2 == 0) {
                    return interfaceC3145bd1.q(0, 0, r50, C3673dc.Q);
                }
                if (size2 == 1) {
                    AbstractC4380gE1 abstractC4380gE1B2 = ((InterfaceC2299Wc1) list.get(0)).b(j2);
                    return interfaceC3145bd1.q(abstractC4380gE1B2.O, abstractC4380gE1B2.P, r50, new C3940ec(abstractC4380gE1B2, 0));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    arrayList2.add(((InterfaceC2299Wc1) list.get(i11)).b(j2));
                }
                int iF3 = AbstractC6820pM.f(arrayList2);
                if (iF3 >= 0) {
                    int iMax2 = 0;
                    iMax = 0;
                    while (true) {
                        AbstractC4380gE1 abstractC4380gE3 = (AbstractC4380gE1) arrayList2.get(i10);
                        iMax2 = Math.max(iMax2, abstractC4380gE3.O);
                        iMax = Math.max(iMax, abstractC4380gE3.P);
                        if (i10 != iF3) {
                            i10++;
                        } else {
                            i10 = iMax2;
                        }
                    }
                } else {
                    iMax = 0;
                }
                return interfaceC3145bd1.q(i10, iMax, r50, new C2393Xa(1, arrayList2));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i12 = 0; i12 < size4; i12++) {
                    arrayList3.add(((InterfaceC2299Wc1) list.get(i12)).b(j2));
                }
                return interfaceC3145bd1.q(C5772lS.i(j2), C5772lS.h(j2), R50.O, new C2393Xa(3, arrayList3));
            case 3:
                return interfaceC3145bd1.q(C5772lS.k(j2), C5772lS.j(j2), R50.O, C9616zn.V);
            case 4:
                int size5 = list.size();
                int i13 = 0;
                while (true) {
                    abstractC4380gE1B = null;
                    if (i13 < size5) {
                        obj2 = list.get(i13);
                        if (!AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj2), "leadingIcon")) {
                            i13++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) obj2;
                AbstractC4380gE1 abstractC4380gE1B3 = interfaceC2299Wc1 != null ? interfaceC2299Wc1.b(C5772lS.b(j2, 0, 0, 0, 0, 10)) : null;
                int iF4 = AbstractC2184Uz2.f(abstractC4380gE1B3);
                int iE = AbstractC2184Uz2.e(abstractC4380gE1B3);
                int size6 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size6) {
                        obj3 = list.get(i14);
                        if (!AbstractC2894ag3.b(a.a((InterfaceC2299Wc1) obj3), "trailingIcon")) {
                            i14++;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) obj3;
                if (interfaceC2299Wc2 != null) {
                    abstractC4380gE1B = interfaceC2299Wc2.b(C5772lS.b(j2, 0, 0, 0, 0, 10));
                    i2 = iE;
                } else {
                    i2 = iE;
                }
                int iF5 = AbstractC2184Uz2.f(abstractC4380gE1B);
                int iE2 = AbstractC2184Uz2.e(abstractC4380gE1B);
                int size7 = list.size();
                for (int i15 = 0; i15 < size7; i15++) {
                    InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) list.get(i15);
                    if (AbstractC2894ag3.b(a.a(interfaceC2299Wc3), "label")) {
                        AbstractC4380gE1 abstractC4380gE1B4 = interfaceC2299Wc3.b(AbstractC5848li3.p(-(iF4 + iF5), 0, 2, j2));
                        int i16 = abstractC4380gE1B4.O + iF4 + iF5;
                        int iMax3 = Math.max(i2, Math.max(abstractC4380gE1B4.P, iE2));
                        return interfaceC3145bd1.q(i16, iMax3, R50.O, new C2784aH(abstractC4380gE1B3, i2, iMax3, abstractC4380gE1B4, iF4, abstractC4380gE1B, iE2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 5:
                return interfaceC3145bd1.q(C5772lS.i(j2), C5772lS.h(j2), R50.O, C5120j10.a0);
            case 6:
                return interfaceC3145bd1.q(C5772lS.k(j2), C5772lS.j(j2), R50.O, C0283Cs0.a0);
            case 7:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size8 = list.size();
                Integer numValueOf = 0;
                for (int i17 = 0; i17 < size8; i17++) {
                    arrayList4.add(((InterfaceC2299Wc1) list.get(i17)).b(j2));
                }
                int size9 = arrayList4.size();
                Integer numValueOf2 = numValueOf;
                for (int i18 = 0; i18 < size9; i18++) {
                    numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((AbstractC4380gE1) arrayList4.get(i18)).O));
                }
                int iIntValue = numValueOf2.intValue();
                int size10 = arrayList4.size();
                for (int i19 = 0; i19 < size10; i19++) {
                    numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((AbstractC4380gE1) arrayList4.get(i19)).P));
                }
                return interfaceC3145bd1.q(iIntValue, numValueOf.intValue(), R50.O, new ZW0(27, arrayList4));
            default:
                return interfaceC3145bd1.q(C5772lS.g(j2) ? C5772lS.i(j2) : 0, C5772lS.f(j2) ? C5772lS.h(j2) : 0, R50.O, C0653Gg2.c0);
        }
    }
}
