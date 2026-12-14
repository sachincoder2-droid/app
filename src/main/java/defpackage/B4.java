package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class B4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C3724dn T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B4(C3724dn c3724dn, InterfaceC4174fU interfaceC4174fU, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c3724dn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        B4 b4 = (B4) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        b4.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new B4(this.T, interfaceC4174fU, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C1590Ph0 c1590Ph0 = C1590Ph0.a;
        Context context = this.S;
        String str = this.T.a;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_free_character", 0);
            if (sharedPreferences.getInt("tries_".concat(str), 0) > 0) {
                sharedPreferences.edit().putString("result_".concat(str), "done").apply();
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
