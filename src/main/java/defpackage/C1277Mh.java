package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: Mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1277Mh extends BroadcastReceiver {
    public final /* synthetic */ int a;

    public /* synthetic */ C1277Mh(int i) {
        this.a = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                if (AbstractC2894ag3.b(intent.getAction(), "android.intent.action.SCREEN_OFF")) {
                    C1381Nh.O.c("screen_off");
                    C0939Ja0.a.d();
                    break;
                }
                break;
            case 1:
                C0939Ja0.a.d();
                break;
            default:
                if (AbstractC2894ag3.b(intent != null ? intent.getAction() : null, "com.getmaya.android.UNLOCK_WAIT_CANCEL")) {
                    Re3.a = true;
                }
                break;
        }
    }
}
