package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: eE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3845eE2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ C5183jE2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3845eE2(ArrayList arrayList, C5183jE2 c5183jE2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = arrayList;
        this.V = c5183jE2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3845eE2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3845eE2 c3845eE2 = new C3845eE2((ArrayList) this.U, this.V, interfaceC4174fU);
        c3845eE2.T = obj;
        return c3845eE2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            C9424z42 c9424z42A = A42.a(3);
            List list = this.U;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5030if3.c(wu, null, new C3578dE2(c9424z42A, (String) it.next(), this.V, null), 3));
            }
            this.S = 1;
            obj = AbstractC6622oc3.d(arrayList, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return AbstractC6552oM.G((Iterable) obj);
    }
}
