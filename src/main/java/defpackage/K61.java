package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class K61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K61(MayaForegroundService mayaForegroundService, int i, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = i;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((K61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        K61 k61 = new K61(this.T, this.U, this.V, interfaceC4174fU);
        k61.S = obj;
        return k61;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = MayaForegroundService.N(this.T).a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) nu1) {
            Map map = AbstractC5534kZ1.a;
            if (AbstractC5534kZ1.f(this.U, this.V, (C7409rZ1) obj3)) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }
}
