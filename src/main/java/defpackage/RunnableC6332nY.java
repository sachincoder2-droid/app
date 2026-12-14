package defpackage;

/* JADX INFO: renamed from: nY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6332nY implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ ScheduledExecutorServiceC6868pY P;
    public final /* synthetic */ Runnable Q;
    public final /* synthetic */ LW1 R;

    public /* synthetic */ RunnableC6332nY(ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY, Runnable runnable, LW1 lw1, int i) {
        this.O = i;
        this.P = scheduledExecutorServiceC6868pY;
        this.Q = runnable;
        this.R = lw1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY = this.P;
                scheduledExecutorServiceC6868pY.getClass();
                final Runnable runnable = this.Q;
                final LW1 lw1 = this.R;
                final int i = 0;
                scheduledExecutorServiceC6868pY.O.execute(new Runnable() { // from class: lY
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e) {
                                    ((ScheduledFutureC7403rY) lw1.P).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ScheduledFutureC7403rY) lw1.P).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                LW1 lw2 = lw1;
                                try {
                                    runnable2.run();
                                    ((ScheduledFutureC7403rY) lw2.P).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ScheduledFutureC7403rY) lw2.P).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY2 = this.P;
                scheduledExecutorServiceC6868pY2.getClass();
                final Runnable runnable2 = this.Q;
                final LW1 lw2 = this.R;
                final int i2 = 2;
                scheduledExecutorServiceC6868pY2.O.execute(new Runnable() { // from class: lY
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ScheduledFutureC7403rY) lw2.P).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ScheduledFutureC7403rY) lw2.P).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable3 = runnable2;
                                LW1 lw3 = lw2;
                                try {
                                    runnable3.run();
                                    ((ScheduledFutureC7403rY) lw3.P).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ScheduledFutureC7403rY) lw3.P).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY3 = this.P;
                scheduledExecutorServiceC6868pY3.getClass();
                final Runnable runnable3 = this.Q;
                final LW1 lw3 = this.R;
                final int i3 = 1;
                scheduledExecutorServiceC6868pY3.O.execute(new Runnable() { // from class: lY
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i3) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e) {
                                    ((ScheduledFutureC7403rY) lw3.P).j(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ScheduledFutureC7403rY) lw3.P).j(e2);
                                    return;
                                }
                            default:
                                Runnable runnable4 = runnable3;
                                LW1 lw4 = lw3;
                                try {
                                    runnable4.run();
                                    ((ScheduledFutureC7403rY) lw4.P).i(null);
                                    return;
                                } catch (Exception e3) {
                                    ((ScheduledFutureC7403rY) lw4.P).j(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
