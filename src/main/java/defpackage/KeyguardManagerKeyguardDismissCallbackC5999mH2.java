package defpackage;

import android.app.KeyguardManager;
import com.getmaya.android.ui.UnlockActivity;

/* JADX INFO: renamed from: mH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardManagerKeyguardDismissCallbackC5999mH2 extends KeyguardManager.KeyguardDismissCallback {
    public final /* synthetic */ UnlockActivity a;

    public KeyguardManagerKeyguardDismissCallbackC5999mH2(UnlockActivity unlockActivity) {
        this.a = unlockActivity;
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissCancelled() {
        C5731lH2 c5731lH2 = UnlockActivity.P;
        this.a.a("user cancelled");
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissError() {
        C5731lH2 c5731lH2 = UnlockActivity.P;
        this.a.a("dismiss error");
    }

    @Override // android.app.KeyguardManager.KeyguardDismissCallback
    public final void onDismissSucceeded() {
        C5731lH2 c5731lH2 = UnlockActivity.P;
        this.a.a("dismiss succeeded");
    }
}
