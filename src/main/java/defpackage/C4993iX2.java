package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: iX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4993iX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3952ee1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4993iX2(Context context, C3952ee1 c3952ee1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c3952ee1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4993iX2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4993iX2 c4993iX2 = new C4993iX2(this.T, this.U, interfaceC4174fU);
        c4993iX2.S = obj;
        return c4993iX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        try {
            C6630oe1.r.f(context).t(this.U.a);
            C2203Ve1.o.e(context).f();
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
