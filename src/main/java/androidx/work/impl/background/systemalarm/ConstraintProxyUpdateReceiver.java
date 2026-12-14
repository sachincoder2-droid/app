package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C5791lW2;
import defpackage.Ki3;
import defpackage.RunnableC4166fS;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("ConstrntProxyUpdtRecvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(intent != null ? intent.getAction() : null)) {
            Ki3.w().getClass();
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        C5791lW2.n(context).k.a(new RunnableC4166fS(intent, context, pendingResultGoAsync, 0));
    }
}
