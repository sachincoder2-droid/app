package defpackage;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class FH2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FH2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        FH2 fh2 = (FH2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        fh2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        FH2 fh2 = new FH2(this.T, interfaceC4174fU);
        fh2.S = obj;
        return fh2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            ((NotificationManager) this.T.getSystemService("notification")).cancel(7365);
        } catch (Throwable unused) {
        }
        BroadcastReceiver broadcastReceiver = Re3.b;
        if (broadcastReceiver != null) {
            try {
                this.T.unregisterReceiver(broadcastReceiver);
            } catch (Throwable unused2) {
            }
        }
        Re3.b = null;
        return UG2.a;
    }
}
