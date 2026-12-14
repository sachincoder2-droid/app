package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class V91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3937eb1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V91(C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        V91 v91 = (V91) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        v91.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        V91 v91 = new V91(this.T, interfaceC4174fU);
        v91.S = obj;
        return v91;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C8770wd3.T.f0(this.T.a).r(System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
