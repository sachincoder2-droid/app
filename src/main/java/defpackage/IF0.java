package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class IF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IF0(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        IF0 if0 = (IF0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        if0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IF0(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        String str = (String) this.T.getValue();
        Context applicationContext = this.S.getApplicationContext();
        AbstractC7065qG0.c(applicationContext, AbstractC7065qG0.d(applicationContext) != 3 ? 2 : 3);
        C3639dU c3639dU2 = AbstractC1698Qi0.a;
        AbstractC1698Qi0.b(applicationContext, "KEYGUIDE claimed from=".concat(str));
        return UG2.a;
    }
}
