package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3038bD1 T;
    public final /* synthetic */ Set U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MC1(C3038bD1 c3038bD1, Set set, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3038bD1;
        this.U = set;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MC1 mc1 = new MC1(this.T, this.U, this.V, interfaceC4174fU);
        mc1.S = obj;
        return mc1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.content.pm.PackageManager] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        Object nu1;
        Gg3.i(obj);
        ?? packageManager = this.T.a.getPackageManager();
        Set<??> set = this.U;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(set, 10));
        for (?? r2 : set) {
            try {
                nu1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(r2, 0)).toString();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                r2 = nu1;
            }
            arrayList.add((String) r2);
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LQ1 lq1 = AbstractC8145uI1.a;
        } while (!AbstractC8145uI1.c((String) next, this.V));
        String str = (String) next;
        return str == null ? (String) AbstractC6552oM.I(arrayList) : str;
    }
}
