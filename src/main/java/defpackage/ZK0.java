package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ZK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ JK0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZK0(C2801aL0 c2801aL0, JK0 jk0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = jk0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZK0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        ArrayList arrayList;
        Boolean boolValueOf;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        JK0 jk0 = this.T;
        synchronized (obj2) {
            try {
                c2801aL0.e();
                Iterable iterable = (Iterable) c2801aL0.e.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((JK0) it.next()).a == jk0.a) {
                                Iterable<JK0> iterable2 = (Iterable) c2801aL0.e.getValue();
                                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable2, 10));
                                for (JK0 jk0A : iterable2) {
                                    if (jk0A.a == jk0.a) {
                                        jk0A = JK0.a(jk0, 0L, 0L, null, null, null, null, null, null, null, null, null, null, 0L, System.currentTimeMillis(), 0L, 0L, 0, 122879);
                                        arrayList = arrayList2;
                                    } else {
                                        arrayList = arrayList2;
                                    }
                                    arrayList.add(jk0A);
                                    arrayList2 = arrayList;
                                    jk0 = jk0;
                                }
                                c2801aL0.f(arrayList2, (List) c2801aL0.g.getValue());
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }
}
