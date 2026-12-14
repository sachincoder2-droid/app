package com.getmaya.android.tapsend;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC6168mv2;
import defpackage.AbstractC8575vu2;
import defpackage.AbstractC9172y73;
import defpackage.C1228Lu2;
import defpackage.C1852Ru2;
import defpackage.C2060Tu2;
import defpackage.C3487cu2;
import defpackage.GD0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/tapsend/TapActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1421395707) {
                if (iHashCode == -988381654 && action.equals("com.getmaya.android.tapsend.REJECT") && (stringExtra = intent.getStringExtra("tapsend_offer_id")) != null) {
                    C3487cu2.m.q(context).f(stringExtra);
                    return;
                }
                return;
            }
            if (action.equals("com.getmaya.android.tapsend.CANCEL")) {
                AbstractC9172y73.d("cancel from_notification");
                GD0 gd0 = C3487cu2.m;
                C3487cu2 c3487cu2 = C3487cu2.o;
                if (c3487cu2 != null && ((AbstractC8575vu2) c3487cu2.c.O.getValue()).a()) {
                    c3487cu2.c();
                }
                C1852Ru2 c1852Ru2 = C1852Ru2.j;
                if (c1852Ru2 == null || !((AbstractC6168mv2) c1852Ru2.c.O.getValue()).a()) {
                    return;
                }
                C1228Lu2 c1228Lu2 = c1852Ru2.f;
                c1852Ru2.d(C2060Tu2.b);
                if (c1228Lu2 != null) {
                    C1852Ru2.j(c1228Lu2);
                }
            }
        }
    }
}
