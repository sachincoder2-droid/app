package defpackage;

/* JADX INFO: renamed from: jL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5210jL1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5746lL1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5210jL1(C5746lL1 c5746lL1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5746lL1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5210jL1 c5210jL1 = (C5210jL1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5210jL1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5210jL1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5746lL1.a(this.S);
        return UG2.a;
    }
}
