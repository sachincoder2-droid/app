package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class YC2 extends BroadcastReceiver {
    public ZC2 a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        ZC2 zc2 = this.a;
        if (zc2 == null) {
            return;
        }
        if (zc2.c()) {
            ZC2 zc3 = this.a;
            zc3.R.f.schedule(zc3, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.a = null;
        }
    }
}
