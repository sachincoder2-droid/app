package defpackage;

/* JADX INFO: renamed from: Gh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0656Gh1 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public /* synthetic */ float S;
    public final /* synthetic */ InterfaceC0139Bi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0656Gh1(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.T = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        C0656Gh1 c0656Gh1 = new C0656Gh1(this.T, (InterfaceC4174fU) obj3);
        c0656Gh1.S = fFloatValue;
        UG2 ug2 = UG2.a;
        c0656Gh1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.T.k(new Float(this.S));
        return UG2.a;
    }
}
