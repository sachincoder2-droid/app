package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8991xT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ FT T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8991xT(ArrayList arrayList, FT ft, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = arrayList;
        this.T = ft;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8991xT) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8991xT((ArrayList) this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        Gg3.i(obj);
        if (this.S.isEmpty()) {
            return Q50.O;
        }
        FT ft = this.T;
        Object obj2 = ft.b;
        List<XS> list = this.S;
        synchronized (obj2) {
            try {
                ft.c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) ft.f.getValue();
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((XS) it.next()).a));
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                for (XS xs : list) {
                    Long l = (Long) AbstractC6552oM.T(arrayList3);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    long j = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
                    arrayList3.add(new Long(j));
                    arrayList = arrayList;
                    arrayList.add(XS.a(xs, j, null, null, null, null, null, null, null, null, null, 0L, jCurrentTimeMillis, jCurrentTimeMillis, 0L, 0L, null, 950270));
                    arrayList3 = arrayList3;
                }
                ft.d(FT.a(ft, AbstractC6552oM.c0(arrayList, (Collection) ft.f.getValue())));
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }
}
