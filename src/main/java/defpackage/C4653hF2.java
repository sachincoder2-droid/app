package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: hF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4653hF2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ C5991mF2 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4653hF2(List list, C5991mF2 c5991mF2, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = c5991mF2;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4653hF2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4653hF2(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        Gg3.i(obj);
        if (this.S.isEmpty()) {
            return Q50.O;
        }
        C5991mF2 c5991mF2 = this.T;
        Object obj2 = c5991mF2.b;
        List list = this.S;
        long j = this.U;
        synchronized (obj2) {
            try {
                C5991mF2.a(c5991mF2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c5991mF2.e.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    C4385gF2 c4385gF2 = (C4385gF2) obj3;
                    if (c4385gF2.b != j || ((list instanceof Collection) && list.isEmpty())) {
                        arrayList2.add(obj3);
                        break;
                    }
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList2.add(obj3);
                            break;
                            break;
                        }
                    } while (!AbstractC8011tn2.n(((C4385gF2) it.next()).c, c4385gF2.c));
                }
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new Long(((C4385gF2) it2.next()).a));
                }
                ArrayList arrayList4 = new ArrayList(arrayList3);
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(list, 10));
                for (Iterator it3 = list.iterator(); it3.hasNext(); it3 = it3) {
                    C4385gF2 c4385gF3 = (C4385gF2) it3.next();
                    Long l = (Long) AbstractC6552oM.T(arrayList4);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    long j2 = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
                    arrayList4.add(new Long(j2));
                    ArrayList arrayList6 = arrayList5;
                    arrayList6.add(C4385gF2.a(c4385gF3, j2, j, jCurrentTimeMillis, 124));
                    arrayList5 = arrayList6;
                    arrayList2 = arrayList2;
                    arrayList4 = arrayList4;
                }
                arrayList = arrayList5;
                c5991mF2.b(AbstractC6552oM.l0(AbstractC6552oM.c0(arrayList2, arrayList), 80));
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
