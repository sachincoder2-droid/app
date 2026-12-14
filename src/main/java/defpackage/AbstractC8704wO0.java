package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: renamed from: wO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8704wO0 {
    public final Context O;
    public final WorkerParameters P;
    public volatile int Q = -256;
    public boolean R;

    public AbstractC8704wO0(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.O = context;
        this.P = workerParameters;
    }

    public InterfaceFutureC7364rO0 a() {
        C52 c52 = new C52();
        c52.k(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c52;
    }

    public void c() {
    }

    public abstract C52 d();

    public final void e(int i) {
        this.Q = i;
        c();
    }
}
