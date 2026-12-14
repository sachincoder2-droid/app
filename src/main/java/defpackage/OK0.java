package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ JK0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OK0(C2801aL0 c2801aL0, JK0 jk0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = jk0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new OK0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        JK0 jk0A;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        JK0 jk0 = this.T;
        synchronized (obj2) {
            jk0A = C2801aL0.a(c2801aL0, jk0);
        }
        return jk0A;
    }
}
