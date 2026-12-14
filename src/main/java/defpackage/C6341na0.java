package defpackage;

/* JADX INFO: renamed from: na0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6341na0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC0523Fa0[] S;
    public final /* synthetic */ EnumC0523Fa0 T;
    public final /* synthetic */ C0835Ia0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6341na0(EnumC0523Fa0[] enumC0523Fa0Arr, EnumC0523Fa0 enumC0523Fa0, C0835Ia0 c0835Ia0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = enumC0523Fa0Arr;
        this.T = enumC0523Fa0;
        this.U = c0835Ia0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6341na0 c6341na0 = (C6341na0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6341na0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6341na0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EnumC0523Fa0[] enumC0523Fa0Arr = this.S;
        EnumC0523Fa0 enumC0523Fa0 = enumC0523Fa0Arr[0];
        EnumC0523Fa0 enumC0523Fa1 = this.T;
        if (enumC0523Fa0 != null && enumC0523Fa0 != enumC0523Fa1) {
            C0939Ja0.a.c(enumC0523Fa0.O, this.U.b());
        }
        enumC0523Fa0Arr[0] = enumC0523Fa1;
        if (enumC0523Fa1 != null) {
            C0939Ja0.a.a(enumC0523Fa1.O);
        }
        return UG2.a;
    }
}
