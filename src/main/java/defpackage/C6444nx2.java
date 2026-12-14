package defpackage;

/* JADX INFO: renamed from: nx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6444nx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6444nx2(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6444nx2 c6444nx2 = (C6444nx2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6444nx2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6444nx2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EnumC4305fy1 enumC4305fy1 = EnumC4305fy1.P;
        C6172mw2 c6172mw2 = AbstractC8051tx2.a;
        this.S.setValue(enumC4305fy1);
        return UG2.a;
    }
}
