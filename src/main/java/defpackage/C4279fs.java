package defpackage;

/* JADX INFO: renamed from: fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4279fs extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ VX U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4279fs(VX vx, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = vx;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4279fs) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4279fs c4279fs = new C4279fs(this.U, interfaceC4174fU);
        c4279fs.T = obj;
        return c4279fs;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                VX vx = this.U;
                this.S = 1;
                obj = vx.W(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (C2422Xh0) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
