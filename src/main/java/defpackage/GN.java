package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GN implements LM1 {
    public final /* synthetic */ int a;

    @Override // defpackage.LM1
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.emptySet();
            case 1:
                C3061bJ0 c3061bJ0 = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                builderDetectNetwork.detectUnbufferedIo();
                return new ScheduledExecutorServiceC6868pY(Executors.newFixedThreadPool(4, new YV("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 2:
                C3061bJ0 c3061bJ1 = ExecutorsRegistrar.a;
                return new ScheduledExecutorServiceC6868pY(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new YV("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                C3061bJ0 c3061bJ2 = ExecutorsRegistrar.a;
                return new ScheduledExecutorServiceC6868pY(Executors.newCachedThreadPool(new YV("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                C3061bJ0 c3061bJ3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new YV("Firebase Scheduler", 0, null));
            case 5:
                C8097u70 c8097u70 = FirebaseMessaging.k;
                return null;
            default:
                return null;
        }
    }
}
