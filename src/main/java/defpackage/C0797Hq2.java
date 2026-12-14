package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Hq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0797Hq2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ R82 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0797Hq2(Context context, R82 r82, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = r82;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0797Hq2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0797Hq2 c0797Hq2 = new C0797Hq2(this.T, this.U, interfaceC4174fU);
        c0797Hq2.S = obj;
        return c0797Hq2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = Rg3.n(this.T.getApplicationContext(), this.U);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? EnumC0277Cq2.Q : nu1;
    }
}
