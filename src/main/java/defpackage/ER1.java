package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ER1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ KV1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER1(NR1 nr1, Object obj, String str, KV1 kv1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = obj;
        this.U = str;
        this.V = kv1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ER1 er1 = (ER1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        er1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ER1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.d(new C5365jw(this.T, this.U, this.V));
        return UG2.a;
    }
}
