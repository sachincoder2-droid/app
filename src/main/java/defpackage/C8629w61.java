package defpackage;

import android.telephony.TelephonyCallback;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: w61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8629w61 extends TelephonyCallback implements TelephonyCallback.CallStateListener {
    public final /* synthetic */ MayaForegroundService a;

    public C8629w61(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    public final void onCallStateChanged(int i) {
        MayaForegroundService.g0(this.a, i);
    }
}
