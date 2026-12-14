package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EH0 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CH0(EH0 eh0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eh0;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CH0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CH0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object obj2;
        Gg3.i(obj);
        EH0 eh0 = this.S;
        Object obj3 = eh0.b;
        long j = this.T;
        synchronized (obj3) {
            eh0.b();
            obj2 = (Map) ((Map) eh0.g.getValue()).get(new Long(j));
            if (obj2 == null) {
                obj2 = R50.O;
            }
        }
        return obj2;
    }
}
