package defpackage;

/* JADX INFO: renamed from: Ki2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1077Ki2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1908Si2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1077Ki2(C1908Si2 c1908Si2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1908Si2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1077Ki2 c1077Ki2 = (C1077Ki2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1077Ki2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1077Ki2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C1908Si2 c1908Si2 = this.S;
        C1908Si2.b(c1908Si2);
        C1908Si2.c(c1908Si2);
        return UG2.a;
    }
}
