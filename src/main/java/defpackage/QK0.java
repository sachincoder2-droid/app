package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QK0(C2801aL0 c2801aL0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((QK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new QK0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        synchronized (c2801aL0.b) {
            c2801aL0.e();
            list = (List) c2801aL0.g.getValue();
        }
        List list2 = AbstractC1271Mf1.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            C1168Lf1 c1168Lf1 = (C1168Lf1) obj2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!AbstractC2894ag3.b(((C1168Lf1) it.next()).b, c1168Lf1.b));
            }
            arrayList.add(obj2);
        }
        return AbstractC6552oM.c0(list, arrayList);
    }
}
