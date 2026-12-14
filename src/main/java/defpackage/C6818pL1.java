package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: pL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6818pL1 extends M50 {
    final /* synthetic */ C7086qL1 this$0;

    public C6818pL1(C7086qL1 c7086qL1) {
        this.this$0 = c7086qL1;
    }

    @Override // defpackage.M50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i = FragmentC8457vT1.P;
            ((FragmentC8457vT1) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).O = this.this$0.V;
        }
    }

    @Override // defpackage.M50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C7086qL1 c7086qL1 = this.this$0;
        int i = c7086qL1.P - 1;
        c7086qL1.P = i;
        if (i == 0) {
            c7086qL1.S.postDelayed(c7086qL1.U, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC6282nL1.a(activity, new C6550oL1(this.this$0));
    }

    @Override // defpackage.M50, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C7086qL1 c7086qL1 = this.this$0;
        int i = c7086qL1.O - 1;
        c7086qL1.O = i;
        if (i == 0 && c7086qL1.Q) {
            c7086qL1.T.d(EnumC3077bN0.ON_STOP);
            c7086qL1.R = true;
        }
    }
}
