package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9293yb0 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T51(C9293yb0 c9293yb0, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9293yb0;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((T51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new T51(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(C9293yb0.j(this.S, "front", this.T, "Maya · hello", 24));
    }
}
