package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7768su extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9644zu S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7768su(C9644zu c9644zu, InterfaceC4174fU interfaceC4174fU, String str) {
        super(2, interfaceC4174fU);
        this.S = c9644zu;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7768su) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7768su(this.S, interfaceC4174fU, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        Object c6429nu;
        Gg3.i(obj);
        C9644zu c9644zu = this.S;
        Object obj2 = c9644zu.b;
        String str = this.T;
        synchronized (obj2) {
            try {
                c9644zu.d();
                String strP0 = AbstractC5868ln2.p0(300, AbstractC6369nf3.f(str));
                Iterator it = ((Iterable) c9644zu.e.getValue()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC8011tn2.n(((C5625ku) next).b, strP0));
                C5625ku c5625ku = (C5625ku) next;
                if (c5625ku != null) {
                    if (((Number) c9644zu.g.getValue()).longValue() != c5625ku.a) {
                        c9644zu.e((List) c9644zu.e.getValue(), c5625ku.a);
                    }
                    c6429nu = new C5893lu(c5625ku);
                } else if (((List) c9644zu.e.getValue()).size() >= 25) {
                    c6429nu = C6161mu.a;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterable iterable = (Iterable) c9644zu.e.getValue();
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Long(((C5625ku) it2.next()).a));
                    }
                    Long l = (Long) AbstractC6552oM.T(arrayList);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    long j = jCurrentTimeMillis > jLongValue ? jCurrentTimeMillis : jLongValue + 1;
                    Q50 q50 = Q50.O;
                    C5625ku c5625ku2 = new C5625ku(j, strP0, "", "", "", q50, q50, "", q50, q50, "", q50, q50, "", "", "", jCurrentTimeMillis);
                    c9644zu.e(AbstractC6552oM.d0(c5625ku2, (Collection) c9644zu.e.getValue()), j);
                    c6429nu = new C6429nu(c5625ku2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6429nu;
    }
}
