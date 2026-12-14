package com.getmaya.android.ring;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC3806e6;
import defpackage.BV1;
import defpackage.NR1;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ring/RingActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class RingActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("call_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1030918144) {
                if (action.equals("com.getmaya.android.ring.DECLINE")) {
                    BV1.a.c(context, stringExtra);
                }
            } else if (iHashCode == 692564709 && action.equals("com.getmaya.android.ring.END")) {
                BV1.a.e(context);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("RING end tapped id=".concat(stringExtra));
                NR1.e0.j(context).D(stringExtra, "hangup");
            }
        }
    }
}
