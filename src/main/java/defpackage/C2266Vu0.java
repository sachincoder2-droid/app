package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Vu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2266Vu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2266Vu0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2266Vu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2266Vu0 c2266Vu0 = new C2266Vu0(this.T, interfaceC4174fU);
        c2266Vu0.S = obj;
        return c2266Vu0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C4545gr1 c4545gr1 = C4545gr1.a;
        Context context = this.T;
        C4545gr1.h(context);
        try {
            C2363Ws1 c2363Ws1 = C2363Ws1.a;
            nu1 = C2363Ws1.h(context);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Q50.O : nu1;
    }
}
