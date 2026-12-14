package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class MQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MQ2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MQ2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        MQ2 mq2 = new MQ2(this.T, interfaceC4174fU);
        mq2.S = obj;
        return mq2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            OQ2 oq2 = OQ2.a;
            nu1 = OQ2.a(this.T);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) == null) {
            return nu1;
        }
        OQ2 oq3 = OQ2.a;
        return OQ2.f();
    }
}
