package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: t21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7805t21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7805t21(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7805t21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7805t21 c7805t21 = new C7805t21(this.T, interfaceC4174fU);
        c7805t21.S = obj;
        return c7805t21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            Ki3 ki3 = Ki3.V;
            Context context = this.T;
            nu1 = ki3.t(context).e ? Ki3.K(context.getApplicationContext()) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
