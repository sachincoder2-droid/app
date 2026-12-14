package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: Rq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1836Rq2 extends BroadcastReceiver {
    public final /* synthetic */ int a = 0;
    public Context b;
    public Object c;

    public /* synthetic */ C1836Rq2() {
    }

    public void a() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        RunnableC1940Sq2 runnableC1940Sq2 = (RunnableC1940Sq2) this.c;
        if (runnableC1940Sq2 != null) {
            Context context = runnableC1940Sq2.Q.b;
            this.b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                RunnableC1940Sq2 runnableC1940Sq2 = (RunnableC1940Sq2) this.c;
                if (runnableC1940Sq2 != null && runnableC1940Sq2.a()) {
                    RunnableC1940Sq2 runnableC1940Sq3 = (RunnableC1940Sq2) this.c;
                    runnableC1940Sq3.Q.getClass();
                    FirebaseMessaging.b(0L, runnableC1940Sq3);
                    Context context2 = this.b;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.c = null;
                    return;
                }
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    ((RunnableC5804la) ((C7131qW2) this.c).Q).getClass();
                    throw null;
                }
                return;
        }
    }

    public C1836Rq2(C7131qW2 c7131qW2) {
        this.c = c7131qW2;
    }
}
