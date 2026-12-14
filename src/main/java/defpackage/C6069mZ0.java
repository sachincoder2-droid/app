package defpackage;

/* JADX INFO: renamed from: mZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6069mZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ S72 V;
    public final /* synthetic */ C8322uy1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6069mZ0(InterfaceC6123mk1 interfaceC6123mk1, S72 s72, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = s72;
        this.W = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6069mZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6069mZ0 c6069mZ0 = new C6069mZ0((InterfaceC6123mk1) this.U, this.V, this.W, interfaceC4174fU);
        c6069mZ0.T = obj;
        return c6069mZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8322uy1 c8322uy1;
        Throwable th;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (((C9401z0) this.U.getValue()).a != EnumC1798Rh0.O) {
                C8322uy1 c8322uy2 = this.W;
                S72 s72 = this.V;
                try {
                    this.T = c8322uy2;
                    this.S = 1;
                    Object objA = s72.A(this);
                    if (objA == xu) {
                        return xu;
                    }
                    c8322uy1 = c8322uy2;
                    obj = objA;
                } catch (Throwable th2) {
                    c8322uy1 = c8322uy2;
                    th = th2;
                    nu1 = new NU1(th);
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8322uy1 = (C8322uy1) this.T;
        try {
            Gg3.i(obj);
        } catch (Throwable th3) {
            th = th3;
            nu1 = new NU1(th);
        }
        nu1 = new Integer(((C4077f62) obj).a);
        Object num = new Integer(0);
        if (nu1 instanceof NU1) {
            nu1 = num;
        }
        c8322uy1.i(((Number) nu1).intValue());
        return UG2.a;
    }
}
