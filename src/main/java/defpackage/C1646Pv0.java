package defpackage;

/* JADX INFO: renamed from: Pv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1646Pv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C1750Qv0 T;
    public int U;
    public final /* synthetic */ C1750Qv0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1646Pv0(C1750Qv0 c1750Qv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1646Pv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1646Pv0(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        C1750Qv0 c1750Qv0;
        XU xu = XU.O;
        int i = this.U;
        C1750Qv0 c1750Qv1 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            c0772Hk1 = c1750Qv1.j;
            this.S = c0772Hk1;
            this.T = c1750Qv1;
            this.U = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            c1750Qv0 = c1750Qv1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1750Qv0 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            C1750Qv0.b(c1750Qv0);
            c1750Qv0.h(true);
            c0772Hk1.f(null);
            c1750Qv1.l();
            UG2 ug2 = UG2.a;
            c1750Qv1.B.s(ug2);
            return ug2;
        } catch (Throwable th) {
            c0772Hk1.f(null);
            throw th;
        }
    }
}
