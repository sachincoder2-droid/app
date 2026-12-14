package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: f82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4087f82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4087f82(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4087f82 c4087f82 = (C4087f82) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4087f82.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4087f82(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            this.S.getApplicationContext().getSharedPreferences("maya_settings_search", 0).edit().remove("recent").apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
