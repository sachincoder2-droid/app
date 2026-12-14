package defpackage;

/* JADX INFO: renamed from: xj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9065xj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ long U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9065xj0(boolean z, long j, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = j;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9065xj0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9065xj0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk1 = this.V;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            boolean z = this.T;
            interfaceC6123mk1.setValue(Boolean.valueOf(z));
            if (z && !zBooleanValue) {
                long j = this.U;
                if (j > 0) {
                    this.S = 1;
                    if (R03.b(j, this) == xu) {
                        return xu;
                    }
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C7190qj0.b(C7190qj0.a, EnumC8377v92.l0, 0.0f, 6);
        return UG2.a;
    }
}
