package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ge1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0644Ge1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C2203Ve1 S;
    public Iterator T;
    public int U;
    public final /* synthetic */ C2203Ve1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0644Ge1(C2203Ve1 c2203Ve1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c2203Ve1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0644Ge1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0644Ge1(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayListC0;
        Iterator it;
        C2203Ve1 c2203Ve1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C2203Ve1 c2203Ve2 = this.V;
            synchronized (c2203Ve2.e) {
                try {
                    LJ2 lj2H = c2203Ve2.h();
                    List list = lj2H.c;
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Long(((IJ2) it2.next()).a));
                    }
                    List<KJ2> list2 = lj2H.d;
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
                    for (KJ2 kj2 : list2) {
                        LQ1 lq1 = G00.a;
                        arrayList2.add(new Long(-kj2.a));
                    }
                    arrayListC0 = AbstractC6552oM.c0(arrayList2, arrayList);
                    c2203Ve2.j(new LJ2());
                } catch (Throwable th) {
                    throw th;
                }
            }
            File[] fileArrListFiles = this.V.c.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            C2203Ve1 c2203Ve3 = this.V;
            it = arrayListC0.iterator();
            c2203Ve1 = c2203Ve3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.T;
            c2203Ve1 = this.S;
            Gg3.i(obj);
        }
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            C1750Qv0 c1750Qv0 = c2203Ve1.k;
            this.S = c2203Ve1;
            this.T = it;
            this.U = 1;
            if (c1750Qv0.k(jLongValue, this) == xu) {
                return xu;
            }
        }
        this.V.k();
        return UG2.a;
    }
}
