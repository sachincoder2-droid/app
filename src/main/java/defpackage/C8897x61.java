package defpackage;

import android.telephony.PhoneStateListener;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: x61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8897x61 extends PhoneStateListener {
    public final /* synthetic */ MayaForegroundService a;

    public C8897x61(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        MayaForegroundService.g0(this.a, i);
    }
}
