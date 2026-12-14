package defpackage;

/* JADX INFO: renamed from: q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7035q9 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public /* synthetic */ WU S;
    public /* synthetic */ float T;
    public final /* synthetic */ C9274yW2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7035q9(C9274yW2 c9274yW2, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.U = c9274yW2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        C7035q9 c7035q9 = new C7035q9(this.U, (InterfaceC4174fU) obj3);
        c7035q9.S = (WU) obj;
        c7035q9.T = fFloatValue;
        UG2 ug2 = UG2.a;
        c7035q9.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AbstractC5030if3.f(this.S, null, 0, new C6767p9(this.U, this.T, null), 3);
        return UG2.a;
    }
}
