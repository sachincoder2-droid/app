package defpackage;

import android.os.Process;

/* JADX INFO: renamed from: qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7189qj implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Runnable P;

    public /* synthetic */ RunnableC7189qj(AO2 ao2, Runnable runnable) {
        this.O = 3;
        this.P = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.P;
        switch (this.O) {
            case 0:
                Process.setThreadPriority(-16);
                runnable.run();
                break;
            case 1:
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                try {
                    Process.setThreadPriority(-8);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                break;
            case 2:
                Process.setThreadPriority(10);
                runnable.run();
                break;
            default:
                try {
                    Process.setThreadPriority(-19);
                    break;
                } catch (Throwable unused2) {
                }
                runnable.run();
                break;
        }
    }

    public /* synthetic */ RunnableC7189qj(Runnable runnable, int i) {
        this.O = i;
        this.P = runnable;
    }
}
