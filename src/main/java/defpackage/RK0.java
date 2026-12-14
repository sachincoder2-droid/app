package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RK0(C2801aL0 c2801aL0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RK0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Boolean boolValueOf;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                c2801aL0.e();
                Iterable iterable = (Iterable) c2801aL0.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((JK0) obj3).a != j) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == ((List) c2801aL0.e.getValue()).size()) {
                    z = false;
                } else {
                    c2801aL0.f(arrayList, (List) c2801aL0.g.getValue());
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }
}
