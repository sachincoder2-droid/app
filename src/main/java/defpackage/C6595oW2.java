package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: oW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6595oW2 {
    public final ExecutorC4072f52 a;
    public final QU b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final KD0 d = new KD0(this);

    public C6595oW2(ExecutorService executorService) {
        ExecutorC4072f52 executorC4072f52 = new ExecutorC4072f52(executorService);
        this.a = executorC4072f52;
        this.b = AbstractC5421k73.b(executorC4072f52);
    }

    public final void a(Runnable runnable) {
        this.a.execute(runnable);
    }
}
