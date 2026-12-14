package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Z81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ long V;
    public final /* synthetic */ ZoneId W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z81(Context context, MayaForegroundService mayaForegroundService, long j, ZoneId zoneId, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = mayaForegroundService;
        this.V = j;
        this.W = zoneId;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Z81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Z81 z81 = new Z81(this.T, this.U, this.V, this.W, interfaceC4174fU);
        z81.S = obj;
        return z81;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v7, types: [NU1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ?? nu1;
        Gg3.i(obj);
        C0715Gw0 c0715Gw0 = MH1.h;
        Context context = this.T;
        List listH = c0715Gw0.i(context).h();
        ArrayList<C8453vS1> arrayList = new ArrayList();
        for (Object obj2 : listH) {
            if (((C8453vS1) obj2).c > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (C8453vS1 c8453vS1 : arrayList) {
            arrayList2.add(new C9518zQ2(c8453vS1.c, c8453vS1.b));
        }
        List listA = MayaForegroundService.N(this.U).a();
        ArrayList<C7409rZ1> arrayList3 = new ArrayList();
        for (Object obj3 : listA) {
            if (((C7409rZ1) obj3).b == EnumC7142qZ1.TASK) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        for (C7409rZ1 c7409rZ1 : arrayList3) {
            arrayList4.add(new C9518zQ2(c7409rZ1.d, c7409rZ1.c));
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList4, arrayList2);
        try {
            ArrayList arrayListF = C2772aE.k.i(context).f();
            nu1 = new ArrayList();
            Iterator it = arrayListF.iterator();
            while (it.hasNext()) {
                List<C3040bE> list = ((C5244jU) it.next()).c;
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(list, 10));
                for (C3040bE c3040bE : list) {
                    arrayList5.add(new AQ2(c3040bE.c, c3040bE.b, !c3040bE.a));
                }
                AbstractC8159uM.u(arrayList5, nu1);
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Q50 q50 = Q50.O;
        boolean z = nu1 instanceof NU1;
        ?? r1 = nu1;
        if (z) {
            r1 = q50;
        }
        List list2 = BQ2.a;
        return BQ2.b(arrayListC0, (List) r1, this.V, this.W);
    }
}
