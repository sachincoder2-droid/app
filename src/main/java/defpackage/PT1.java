package defpackage;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class PT1 extends Thread {
    public final int O;

    public PT1(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.O = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.O);
        super.run();
    }
}
