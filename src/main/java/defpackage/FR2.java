package defpackage;

import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class FR2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WatchmanActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FR2(WatchmanActivity watchmanActivity, int i) {
        super(0);
        this.P = i;
        this.Q = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.finish();
                break;
            default:
                WatchmanActivity watchmanActivity = WatchmanActivity.q0;
                WatchmanActivity watchmanActivity2 = this.Q;
                Window window = watchmanActivity2.getWindow();
                WindowManager.LayoutParams attributes = watchmanActivity2.getWindow().getAttributes();
                attributes.screenBrightness = -1.0f;
                window.setAttributes(attributes);
                watchmanActivity2.n0 = SystemClock.elapsedRealtime() + 8000;
                break;
        }
        return UG2.a;
    }
}
