package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Pd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1574Pd0 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public C1574Pd0(Context context) {
        this.a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (C1678Qd0.j) {
            try {
                Iterator it = ((C0138Bi) C1678Qd0.k.values()).iterator();
                while (it.hasNext()) {
                    ((C1678Qd0) it.next()).d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.unregisterReceiver(this);
    }
}
