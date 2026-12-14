package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Mh3 {
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1463178302);
        if (((i | 6) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C1733Qr(interfaceC3170bi1, i, 7);
                return;
            }
            return;
        }
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C1733Qr(c2527Yh1, i, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [Q50] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean b(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = Q50.O;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iF = AbstractC6820pM.f(arrayList);
            int i = 0;
            while (i < iF) {
                i++;
                Object obj2 = arrayList.get(i);
                C6477o42 c6477o42 = (C6477o42) obj2;
                C6477o42 c6477o43 = (C6477o42) obj;
                arrayList2.add(new C1935Sp1(R73.a(Math.abs(C1935Sp1.e(c6477o43.e().c()) - C1935Sp1.e(c6477o42.e().c())), Math.abs(C1935Sp1.f(c6477o43.e().c()) - C1935Sp1.f(c6477o42.e().c())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            j = ((C1935Sp1) AbstractC6552oM.I(arrayList2)).a;
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objI = AbstractC6552oM.I(arrayList2);
            int iF2 = AbstractC6820pM.f(arrayList2);
            if (1 <= iF2) {
                int i2 = 1;
                while (true) {
                    objI = new C1935Sp1(C1935Sp1.i(((C1935Sp1) objI).a, ((C1935Sp1) arrayList2.get(i2)).a));
                    if (i2 == iF2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((C1935Sp1) objI).a;
        }
        return C1935Sp1.f(j) < C1935Sp1.e(j);
    }

    public static final Object c(C5137j42 c5137j42, C8352v42 c8352v42) {
        Object obj = c5137j42.O.get(c8352v42);
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
