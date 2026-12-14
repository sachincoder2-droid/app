package defpackage;

import android.os.Process;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public final class EX1 implements Runnable {
    public final /* synthetic */ int O;
    public final Runnable P;

    public /* synthetic */ EX1(Runnable runnable, int i) {
        this.O = i;
        this.P = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                try {
                    this.P.run();
                } catch (Exception unused) {
                    AbstractC5312ji3.s("Executor");
                    return;
                }
                break;
            case 1:
                this.P.run();
                break;
            case 2:
                this.P.run();
                break;
            case 3:
                Process.setThreadPriority(0);
                this.P.run();
                break;
            case 4:
                Deque deque = (Deque) C5305jh1.P.get();
                Je3.h(deque);
                Runnable runnable = this.P;
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                C5305jh1.P.set(new ArrayDeque());
                this.P.run();
                break;
        }
    }

    public String toString() {
        switch (this.O) {
            case 1:
                return this.P.toString();
            default:
                return super.toString();
        }
    }
}
