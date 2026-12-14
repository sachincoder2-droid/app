package defpackage;

/* JADX INFO: renamed from: i11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4855i11 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public /* synthetic */ EnumC5004ia1 T;
    public /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4855i11(int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(i, interfaceC4174fU);
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i = this.S;
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj3;
        switch (i) {
            case 0:
                C4855i11 c4855i11 = new C4855i11(3, 0, interfaceC4174fU);
                c4855i11.T = enumC5004ia1;
                c4855i11.U = zBooleanValue;
                return c4855i11.u(UG2.a);
            default:
                C4855i11 c4855i12 = new C4855i11(3, 1, interfaceC4174fU);
                c4855i12.T = enumC5004ia1;
                c4855i12.U = zBooleanValue;
                return c4855i12.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                EnumC5004ia1 enumC5004ia1 = this.T;
                return (this.U && enumC5004ia1 == EnumC5004ia1.Q) ? EnumC5004ia1.R : enumC5004ia1;
            default:
                Gg3.i(obj);
                EnumC5004ia1 enumC5004ia2 = this.T;
                if (this.U) {
                    return (enumC5004ia2 == EnumC5004ia1.O || enumC5004ia2 == EnumC5004ia1.P) ? EnumC5004ia1.Q : enumC5004ia2;
                }
                return enumC5004ia2;
        }
    }
}
