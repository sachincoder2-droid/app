package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: mY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6064mY implements InterfaceC7136qY {
    public final /* synthetic */ int O;
    public final /* synthetic */ ScheduledExecutorServiceC6868pY P;
    public final /* synthetic */ Runnable Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ TimeUnit T;

    public /* synthetic */ C6064mY(ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.O = i;
        this.P = scheduledExecutorServiceC6868pY;
        this.Q = runnable;
        this.R = j;
        this.S = j2;
        this.T = timeUnit;
    }

    @Override // defpackage.InterfaceC7136qY
    public final ScheduledFuture a(LW1 lw1) {
        switch (this.O) {
            case 0:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY = this.P;
                scheduledExecutorServiceC6868pY.getClass();
                return scheduledExecutorServiceC6868pY.P.scheduleAtFixedRate(new RunnableC6332nY(scheduledExecutorServiceC6868pY, this.Q, lw1, 0), this.R, this.S, this.T);
            default:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY2 = this.P;
                scheduledExecutorServiceC6868pY2.getClass();
                return scheduledExecutorServiceC6868pY2.P.scheduleWithFixedDelay(new RunnableC6332nY(scheduledExecutorServiceC6868pY2, this.Q, lw1, 2), this.R, this.S, this.T);
        }
    }
}
