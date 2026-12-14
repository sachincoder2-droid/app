package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: nG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6261nG0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6261nG0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6261nG0 c6261nG0 = (C6261nG0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6261nG0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6261nG0 c6261nG0 = new C6261nG0(this.T, interfaceC4174fU);
        c6261nG0.S = obj;
        return c6261nG0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C3639dU c3639dU = AbstractC7065qG0.a;
            this.T.getApplicationContext().getSharedPreferences("maya_key_standing", 0).edit().putLong("told_at", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
