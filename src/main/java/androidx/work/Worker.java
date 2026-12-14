package androidx.work;

import android.content.Context;
import defpackage.AbstractC8704wO0;
import defpackage.C52;
import defpackage.C8168uO0;
import defpackage.InterfaceFutureC7364rO0;
import defpackage.RunnableC2218Vi0;
import defpackage.RunnableC5804la;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends AbstractC8704wO0 {
    public C52 S;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // defpackage.AbstractC8704wO0
    public final InterfaceFutureC7364rO0 a() {
        C52 c52 = new C52();
        this.P.c.execute(new RunnableC2218Vi0((Object) this, (Object) c52, false, 14));
        return c52;
    }

    @Override // defpackage.AbstractC8704wO0
    public final C52 d() {
        this.S = new C52();
        this.P.c.execute(new RunnableC5804la(this, 14));
        return this.S;
    }

    public abstract C8168uO0 f();
}
