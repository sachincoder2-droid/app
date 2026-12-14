package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: r92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7305r92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7305r92(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7305r92 c7305r92 = (C7305r92) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7305r92.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7305r92(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2544Yl2 c2544Yl2 = C9106xt1.a;
        try {
            this.S.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("welcome_setup_shown", true).apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
