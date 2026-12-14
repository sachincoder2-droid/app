package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class V41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        V41 v41 = (V41) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        v41.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        V41 v41 = new V41(this.T, interfaceC4174fU);
        v41.S = obj;
        return v41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            Context applicationContext = this.T.getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("maya_ops_backfill", 0);
            if (!sharedPreferences.getBoolean("backfilled", false) && C8097u70.d.q(applicationContext).a()) {
                sharedPreferences.edit().putBoolean("backfilled", true).apply();
                try {
                    N83.l(applicationContext, 0L, 500);
                } catch (Throwable unused) {
                }
                N83.k(applicationContext);
            }
        } catch (Throwable unused2) {
        }
        if (!this.T.P0) {
            try {
                N83.n(this.T.getApplicationContext());
            } catch (Throwable unused3) {
            }
        }
        return UG2.a;
    }
}
