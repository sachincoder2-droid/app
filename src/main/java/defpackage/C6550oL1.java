package defpackage;

import android.app.Activity;

/* JADX INFO: renamed from: oL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6550oL1 extends M50 {
    final /* synthetic */ C7086qL1 this$0;

    public C6550oL1(C7086qL1 c7086qL1) {
        this.this$0 = c7086qL1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.this$0.c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        C7086qL1 c7086qL1 = this.this$0;
        int i = c7086qL1.O + 1;
        c7086qL1.O = i;
        if (i == 1 && c7086qL1.R) {
            c7086qL1.T.d(EnumC3077bN0.ON_START);
            c7086qL1.R = false;
        }
    }
}
