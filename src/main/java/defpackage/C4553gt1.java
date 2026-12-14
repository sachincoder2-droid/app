package defpackage;

/* JADX INFO: renamed from: gt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4553gt1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4553gt1(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4553gt1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4553gt1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            this.U.setValue(Boolean.TRUE);
            return ug2;
        }
        Gg3.i(obj);
        if (!this.T) {
            return ug2;
        }
        C0880Il1 c0880Il1 = C0880Il1.l0;
        this.S = 1;
        if (X53.a(h()).k0(c0880Il1, this) == xu) {
            return xu;
        }
        C0880Il1 c0880Il2 = C0880Il1.m0;
        this.S = 2;
        if (X53.a(h()).k0(c0880Il2, this) == xu) {
            return xu;
        }
        this.U.setValue(Boolean.TRUE);
        return ug2;
    }
}
