package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2009Ti extends Thread {
    public final /* synthetic */ int O = 0;

    public /* synthetic */ C2009Ti(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = C2321Wi.h;
                reentrantLock.lock();
                try {
                    C2321Wi c2321WiG = AbstractC9564zb3.g();
                    if (c2321WiG == C2321Wi.l) {
                        C2321Wi.l = null;
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (c2321WiG != null) {
                            c2321WiG.l();
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ C2009Ti(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
