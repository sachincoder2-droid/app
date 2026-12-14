package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ InterfaceC8620w42 V;
    public final /* synthetic */ C3644dV0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WU0(List list, C9424z42 c9424z42, C3644dV0 c3644dV0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
        this.V = c9424z42;
        this.W = c3644dV0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        WU0 wu0 = new WU0(this.U, (C9424z42) this.V, this.W, interfaceC4174fU);
        wu0.T = obj;
        return wu0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            List listC = AbstractC6552oM.C(this.U);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listC, 10));
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5030if3.c(wu, null, new VU0((C9424z42) this.V, this.W, (String) it.next(), null), 3));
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
        ArrayList arrayListG = AbstractC6552oM.G((Iterable) obj);
        int iF = PU0.f(AbstractC7088qM.r(arrayListG, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Object obj2 : arrayListG) {
            linkedHashMap.put(((C0029Ag2) obj2).a, obj2);
        }
        return linkedHashMap;
    }
}
