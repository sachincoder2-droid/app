package androidx.work;

import android.content.Context;
import defpackage.AX;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC7981tg3;
import defpackage.AbstractC8704wO0;
import defpackage.AbstractC8746wY2;
import defpackage.C2840aV;
import defpackage.C3639dU;
import defpackage.C52;
import defpackage.InterfaceC4174fU;
import defpackage.InterfaceFutureC7364rO0;
import defpackage.XD0;
import defpackage.Z9;
import defpackage.ZD0;
import defpackage.ZU;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "LwO0;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
public abstract class CoroutineWorker extends AbstractC8704wO0 {
    public final XD0 S;
    public final C52 T;
    public final AX U;

    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.S = AbstractC7981tg3.a();
        C52 c52 = new C52();
        this.T = c52;
        c52.a(new Z9(this, 18), workerParameters.d.a);
        this.U = AbstractC5651l00.a;
    }

    @Override // defpackage.AbstractC8704wO0
    public final InterfaceFutureC7364rO0 a() {
        XD0 xd0A = AbstractC7981tg3.a();
        AX ax = this.U;
        ax.getClass();
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(ax, xd0A));
        ZD0 zd0 = new ZD0(xd0A);
        AbstractC5030if3.f(c3639dUD, null, 0, new ZU(zd0, this, null), 3);
        return zd0;
    }

    @Override // defpackage.AbstractC8704wO0
    public final void c() {
        this.T.cancel(false);
    }

    @Override // defpackage.AbstractC8704wO0
    public final C52 d() {
        XD0 xd0 = this.S;
        AX ax = this.U;
        ax.getClass();
        AbstractC5030if3.f(AbstractC8746wY2.d(AbstractC1743Qt1.b(ax, xd0)), null, 0, new C2840aV(this, null), 3);
        return this.T;
    }

    public abstract Object f(InterfaceC4174fU interfaceC4174fU);
}
