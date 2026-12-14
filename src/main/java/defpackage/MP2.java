package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class MP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ ArrayList U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MP2(ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MP2 mp2 = new MP2(this.U, interfaceC4174fU);
        mp2.T = obj;
        return mp2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(45000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        ArrayList arrayList = this.U;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C4420gO1) it.next()).d();
            }
        }
        return UG2.a;
    }
}
