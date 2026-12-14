package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import defpackage.AbstractC4970iS;
import defpackage.AbstractC6844pS;
import defpackage.AbstractC8704wO0;
import defpackage.C52;
import defpackage.C6576oS;
import defpackage.C9006xW2;
import defpackage.InterfaceC1212Lq1;
import defpackage.Ki3;
import defpackage.Z9;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "LwO0;", "LLq1;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
public final class ConstraintTrackingWorker extends AbstractC8704wO0 implements InterfaceC1212Lq1 {
    public final WorkerParameters S;
    public final Object T;
    public volatile boolean U;
    public final C52 V;
    public AbstractC8704wO0 W;

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.S = workerParameters;
        this.T = new Object();
        this.V = new C52();
    }

    @Override // defpackage.InterfaceC1212Lq1
    public final void b(C9006xW2 c9006xW2, AbstractC6844pS abstractC6844pS) {
        Ki3 ki3W = Ki3.w();
        int i = AbstractC4970iS.a;
        c9006xW2.toString();
        ki3W.getClass();
        if (abstractC6844pS instanceof C6576oS) {
            synchronized (this.T) {
                this.U = true;
            }
        }
    }

    @Override // defpackage.AbstractC8704wO0
    public final void c() {
        AbstractC8704wO0 abstractC8704wO0 = this.W;
        if (abstractC8704wO0 == null || abstractC8704wO0.Q != -256) {
            return;
        }
        abstractC8704wO0.e(Build.VERSION.SDK_INT >= 31 ? this.Q : 0);
    }

    @Override // defpackage.AbstractC8704wO0
    public final C52 d() {
        this.P.c.execute(new Z9(this, 16));
        return this.V;
    }
}
