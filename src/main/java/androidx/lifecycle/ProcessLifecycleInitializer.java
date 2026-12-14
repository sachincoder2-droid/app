package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.AbstractC5217jN0;
import defpackage.C4951iN0;
import defpackage.C6818pL1;
import defpackage.C7086qL1;
import defpackage.C7398rW2;
import defpackage.EA0;
import defpackage.EnumC3077bN0;
import defpackage.Q50;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "LEA0;", "LnN0;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0})
public final class ProcessLifecycleInitializer implements EA0 {
    @Override // defpackage.EA0
    public final List a() {
        return Q50.O;
    }

    @Override // defpackage.EA0
    public final Object b(Context context) {
        if (!((HashSet) C7398rW2.y(context).Q).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC5217jN0.a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C4951iN0());
        }
        C7086qL1 c7086qL1 = C7086qL1.W;
        c7086qL1.getClass();
        c7086qL1.S = new Handler();
        c7086qL1.T.d(EnumC3077bN0.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C6818pL1(c7086qL1));
        return c7086qL1;
    }
}
