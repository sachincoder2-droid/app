package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.C0600Ft1;
import defpackage.C0704Gt1;
import defpackage.C5791lW2;
import defpackage.Ki3;
import defpackage.VV2;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        Ki3.U("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Ki3.w().getClass();
        try {
            C5791lW2 c5791lW2N = C5791lW2.n(context);
            List listSingletonList = Collections.singletonList((C0704Gt1) new C0600Ft1(DiagnosticsWorker.class).b());
            if (listSingletonList.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new VV2(c5791lW2N, null, 2, listSingletonList).g();
        } catch (IllegalStateException unused) {
            Ki3.w().getClass();
        }
    }
}
