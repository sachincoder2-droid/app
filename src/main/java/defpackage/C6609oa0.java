package defpackage;

/* JADX INFO: renamed from: oa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6609oa0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC0523Fa0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6609oa0(EnumC0523Fa0 enumC0523Fa0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = enumC0523Fa0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6609oa0 c6609oa0 = (C6609oa0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6609oa0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6609oa0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EnumC0523Fa0 enumC0523Fa0 = this.S;
        if (enumC0523Fa0 != null) {
            C0939Ja0.a.a(enumC0523Fa0.O);
        }
        return UG2.a;
    }
}
