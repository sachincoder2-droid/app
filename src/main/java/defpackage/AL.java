package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AL(ML ml, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        AL al = (AL) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        al.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AL(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.f.i(this.T, this.U);
        return UG2.a;
    }
}
