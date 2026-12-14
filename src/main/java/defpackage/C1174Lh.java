package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Set;

/* JADX INFO: renamed from: Lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1174Lh implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C1381Nh.P.contains(activity.getClass().getName())) {
            synchronized (C1381Nh.O) {
                C6107mh c6107mh = C1381Nh.R;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c6107mh.c++;
                Set set = AbstractC0731Ha0.a;
                c6107mh.a = (c6107mh.a > jElapsedRealtime ? 1 : (c6107mh.a == jElapsedRealtime ? 0 : -1)) > 0 ? Long.MAX_VALUE : 0L;
            }
            C2544Yl2 c2544Yl2 = C1381Nh.T;
            c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Context context;
        if (C1381Nh.P.contains(activity.getClass().getName()) && (context = C1381Nh.Q) != null) {
            synchronized (C1381Nh.O) {
                C6107mh c6107mh = C1381Nh.R;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                EnumC0627Ga0 enumC0627Ga0A = C5303jh.b.m(context).a();
                boolean zIsChangingConfigurations = activity.isChangingConfigurations();
                boolean z = true;
                int i = c6107mh.c - 1;
                if (i < 0) {
                    i = 0;
                }
                c6107mh.c = i;
                if (i <= 0 && !zIsChangingConfigurations) {
                    Set set = AbstractC0731Ha0.a;
                    long j = c6107mh.a;
                    if (j <= jElapsedRealtime) {
                        z = false;
                    }
                    if (z) {
                        c6107mh.b = jElapsedRealtime;
                    }
                    c6107mh.a = AbstractC0731Ha0.b(j, jElapsedRealtime, enumC0627Ga0A);
                }
            }
        }
    }
}
