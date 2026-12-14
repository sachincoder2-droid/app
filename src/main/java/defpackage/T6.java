package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ H7 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T6(H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        T6 t6 = (T6) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        t6.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        T6 t6 = new T6(this.T, interfaceC4174fU);
        t6.S = obj;
        return t6;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            List list = C5443kC2.b((C5443kC2) ((C3937eb1) this.T.e.Q).b.j.getValue(), "warm up").a;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C4105fC2) it.next()).a);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
