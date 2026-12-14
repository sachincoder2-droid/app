package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class MF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ S72 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MF0(S72 s72, String str, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = s72;
        this.T = str;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        MF0 mf0 = (MF0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        mf0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MF0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        this.S.G(this.T);
        C3639dU c3639dU = AbstractC7065qG0.a;
        Context applicationContext = this.U.getApplicationContext();
        AbstractC7065qG0.e = null;
        if (AbstractC7065qG0.d(applicationContext) == 4) {
            AbstractC7065qG0.c(applicationContext, 1);
        }
        return UG2.a;
    }
}
