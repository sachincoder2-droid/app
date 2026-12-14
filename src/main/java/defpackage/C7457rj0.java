package defpackage;

/* JADX INFO: renamed from: rj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7457rj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ EnumC8377v92 V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7457rj0(Object obj, Object obj2, EnumC8377v92 enumC8377v92, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = obj;
        this.U = obj2;
        this.V = enumC8377v92;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7457rj0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7457rj0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        EnumC8377v92 enumC8377v92 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            Object obj2 = this.T;
            if (obj2 != null && !obj2.equals(this.U) && enumC8377v92 != null) {
                long j = this.W;
                if (j > 0) {
                    this.S = 1;
                    if (R03.b(j, this) == xu) {
                        return xu;
                    }
                }
            }
            return ug2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C7190qj0.b(C7190qj0.a, enumC8377v92, 0.0f, 6);
        return ug2;
    }
}
