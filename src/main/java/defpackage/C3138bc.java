package defpackage;

import androidx.compose.ui.layout.a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3138bc implements InterfaceC2611Zc1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ C3138bc(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        AbstractC4380gE1 abstractC4380gE1B;
        AbstractC4380gE1 abstractC4380gE1B2;
        switch (this.a) {
            case 0:
                ((HJ1) this.b).setParentLayoutDirection((EnumC8144uI0) this.c);
                return interfaceC3145bd1.q(0, 0, R50.O, G1.s0);
            case 1:
                if (((InterfaceC0555Fi0) this.b) != null) {
                    int size = list.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i);
                        if (AbstractC2894ag3.b(a.a(interfaceC2299Wc1), "text")) {
                            abstractC4380gE1B = interfaceC2299Wc1.b(C5772lS.b(j, 0, 0, 0, 0, 11));
                        } else {
                            i++;
                        }
                    }
                } else {
                    abstractC4380gE1B = null;
                }
                if (((InterfaceC0555Fi0) this.c) != null) {
                    int size2 = list.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i2);
                        if (AbstractC2894ag3.b(a.a(interfaceC2299Wc2), "icon")) {
                            abstractC4380gE1B2 = interfaceC2299Wc2.b(j);
                        } else {
                            i2++;
                        }
                    }
                } else {
                    abstractC4380gE1B2 = null;
                }
                int iMax = Math.max(abstractC4380gE1B != null ? abstractC4380gE1B.O : 0, abstractC4380gE1B2 != null ? abstractC4380gE1B2.O : 0);
                int iMax2 = Math.max(interfaceC3145bd1.V((abstractC4380gE1B == null || abstractC4380gE1B2 == null) ? AbstractC0385Dr2.a : AbstractC0385Dr2.b), interfaceC3145bd1.K(AbstractC0385Dr2.f) + (abstractC4380gE1B2 != null ? abstractC4380gE1B2.P : 0) + (abstractC4380gE1B != null ? abstractC4380gE1B.P : 0));
                return interfaceC3145bd1.q(iMax, iMax2, R50.O, new C0177Br2(abstractC4380gE1B, abstractC4380gE1B2, interfaceC3145bd1, iMax, iMax2, abstractC4380gE1B != null ? Integer.valueOf(abstractC4380gE1B.c0(AbstractC2751a9.a)) : null, abstractC4380gE1B != null ? Integer.valueOf(abstractC4380gE1B.c0(AbstractC2751a9.b)) : null));
            default:
                ArrayList arrayList = new ArrayList(list.size());
                int size3 = list.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj = list.get(i3);
                    if (!(((InterfaceC2299Wc1) obj).i() instanceof TA2)) {
                        arrayList.add(obj);
                    }
                }
                List list2 = (List) ((InterfaceC0035Ai0) this.c).a();
                ArrayList arrayList2 = null;
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size4 = list2.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        C6298nP1 c6298nP1 = (C6298nP1) list2.get(i4);
                        C5911ly1 c5911ly1 = c6298nP1 != null ? new C5911ly1(((InterfaceC2299Wc1) arrayList.get(i4)).b(AbstractC5848li3.b((int) Math.floor(c6298nP1.g()), (int) Math.floor(c6298nP1.d()), 5)), new WB0(Kf3.a(Math.round(c6298nP1.a), Math.round(c6298nP1.b)))) : null;
                        if (c5911ly1 != null) {
                            arrayList3.add(c5911ly1);
                        }
                    }
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    Object obj2 = list.get(i5);
                    if (((InterfaceC2299Wc1) obj2).i() instanceof TA2) {
                        arrayList4.add(obj2);
                    }
                }
                return interfaceC3145bd1.q(C5772lS.i(j), C5772lS.h(j), R50.O, new C2080Tz2(4, arrayList2, Cc3.d(arrayList4, (InterfaceC0035Ai0) this.b)));
        }
    }
}
