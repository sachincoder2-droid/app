package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: i92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4896i92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4896i92(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4896i92 c4896i92 = (C4896i92) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4896i92.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4896i92(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        Context applicationContext = this.S.getApplicationContext();
        AbstractC7065qG0.c(applicationContext, AbstractC7065qG0.d(applicationContext) != 3 ? 2 : 3);
        C3639dU c3639dU2 = AbstractC1698Qi0.a;
        AbstractC1698Qi0.b(applicationContext, "KEYGUIDE claimed from=".concat("wizard"));
        return UG2.a;
    }
}
