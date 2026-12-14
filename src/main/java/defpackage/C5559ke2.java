package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ke2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5559ke2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C0853Ie2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5559ke2(ArrayList arrayList, long j, C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = arrayList;
        this.V = j;
        this.W = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5559ke2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5559ke2 c5559ke2 = new C5559ke2((ArrayList) this.U, this.V, this.W, interfaceC4174fU);
        c5559ke2.T = obj;
        return c5559ke2;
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
                arrayList.add(AbstractC5030if3.c(wu, null, new C5291je2((String) it.next(), this.V, this.W, null), 3));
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
        return obj;
    }
}
