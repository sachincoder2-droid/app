package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class WK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WK0(C2801aL0 c2801aL0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WK0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        long j = this.T;
        synchronized (obj2) {
            c2801aL0.e();
            Iterable iterable = (Iterable) c2801aL0.e.getValue();
            arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                if (((JK0) obj3).b == j) {
                    arrayList.add(obj3);
                }
            }
        }
        return arrayList;
    }
}
