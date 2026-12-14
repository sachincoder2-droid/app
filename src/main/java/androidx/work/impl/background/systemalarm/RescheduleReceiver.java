package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C5791lW2;
import defpackage.Ki3;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        Ki3.U("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Ki3 ki3W = Ki3.w();
        Objects.toString(intent);
        ki3W.getClass();
        try {
            C5791lW2 c5791lW2N = C5791lW2.n(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (C5791lW2.t) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = c5791lW2N.p;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    c5791lW2N.p = pendingResultGoAsync;
                    if (c5791lW2N.o) {
                        pendingResultGoAsync.finish();
                        c5791lW2N.p = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException unused) {
            Ki3.w().getClass();
        }
    }
}
