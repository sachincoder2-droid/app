package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: renamed from: er2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4010er2 implements Runnable {
    public final /* synthetic */ int O;
    public final C4546gr2 P;

    public /* synthetic */ RunnableC4010er2(C4546gr2 c4546gr2, int i) {
        this.O = i;
        this.P = c4546gr2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:6:0x0019, B:8:0x001d, B:10:0x0039, B:13:0x003f, B:14:0x0046, B:15:0x0047, B:16:0x004f, B:20:0x005a, B:22:0x0062, B:23:0x0064, B:27:0x0071, B:29:0x007c, B:37:0x0090, B:33:0x0084, B:34:0x0085, B:36:0x008d, B:41:0x0094, B:24:0x0065, B:25:0x006e, B:17:0x0050, B:18:0x0057), top: B:72:0x0019, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:6:0x0019, B:8:0x001d, B:10:0x0039, B:13:0x003f, B:14:0x0046, B:15:0x0047, B:16:0x004f, B:20:0x005a, B:22:0x0062, B:23:0x0064, B:27:0x0071, B:29:0x007c, B:37:0x0090, B:33:0x0084, B:34:0x0085, B:36:0x008d, B:41:0x0094, B:24:0x0065, B:25:0x006e, B:17:0x0050, B:18:0x0057), top: B:72:0x0019, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        KD0 kd0;
        RunnableC4010er2 runnableC4010er2;
        boolean z;
        boolean z2;
        int i = 1;
        switch (this.O) {
            case 0:
                synchronized (this.P.U) {
                    C4546gr2 c4546gr2 = this.P;
                    c4546gr2.V = (Intent) c4546gr2.U.get(0);
                    break;
                }
                Intent intent = this.P.V;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.P.V.getIntExtra("KEY_START_ID", 0);
                    Ki3 ki3W = Ki3.w();
                    int i2 = C4546gr2.Y;
                    Objects.toString(this.P.V);
                    ki3W.getClass();
                    PowerManager.WakeLock wakeLockA = AbstractC6839pQ2.a(this.P.O, action + " (" + intExtra + ")");
                    try {
                        try {
                            Ki3 ki3W2 = Ki3.w();
                            wakeLockA.toString();
                            ki3W2.getClass();
                            wakeLockA.acquire();
                            C4546gr2 c4546gr3 = this.P;
                            c4546gr3.T.a(c4546gr3.V, intExtra, c4546gr3);
                            Ki3 ki3W3 = Ki3.w();
                            wakeLockA.toString();
                            ki3W3.getClass();
                            wakeLockA.release();
                            C4546gr2 c4546gr4 = this.P;
                            kd0 = c4546gr4.P.d;
                            runnableC4010er2 = new RunnableC4010er2(c4546gr4, i);
                        } catch (Throwable th) {
                            Ki3 ki3W4 = Ki3.w();
                            int i3 = C4546gr2.Y;
                            wakeLockA.toString();
                            ki3W4.getClass();
                            wakeLockA.release();
                            C4546gr2 c4546gr5 = this.P;
                            c4546gr5.P.d.execute(new RunnableC4010er2(c4546gr5, i));
                            throw th;
                        }
                    } catch (Throwable unused) {
                        Ki3 ki3W5 = Ki3.w();
                        int i4 = C4546gr2.Y;
                        ki3W5.getClass();
                        Ki3 ki3W6 = Ki3.w();
                        wakeLockA.toString();
                        ki3W6.getClass();
                        wakeLockA.release();
                        C4546gr2 c4546gr6 = this.P;
                        kd0 = c4546gr6.P.d;
                        runnableC4010er2 = new RunnableC4010er2(c4546gr6, i);
                    }
                    kd0.execute(runnableC4010er2);
                    return;
                }
                return;
            default:
                C4546gr2 c4546gr7 = this.P;
                c4546gr7.getClass();
                Ki3.w().getClass();
                C4546gr2.b();
                synchronized (c4546gr7.U) {
                    try {
                        if (c4546gr7.V != null) {
                            Ki3 ki3W7 = Ki3.w();
                            Objects.toString(c4546gr7.V);
                            ki3W7.getClass();
                            if (!((Intent) c4546gr7.U.remove(0)).equals(c4546gr7.V)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            c4546gr7.V = null;
                        }
                        ExecutorC4072f52 executorC4072f52 = c4546gr7.P.a;
                        WM wm = c4546gr7.T;
                        synchronized (wm.Q) {
                            z = !wm.P.isEmpty();
                            break;
                        }
                        if (!z && c4546gr7.U.isEmpty()) {
                            synchronized (executorC4072f52.S) {
                                z2 = !((ArrayDeque) executorC4072f52.Q).isEmpty();
                                break;
                            }
                            if (!z2) {
                                Ki3.w().getClass();
                                InterfaceC4278fr2 interfaceC4278fr2 = c4546gr7.W;
                                if (interfaceC4278fr2 != null) {
                                    ((SystemAlarmService) interfaceC4278fr2).c();
                                }
                            } else if (!c4546gr7.U.isEmpty()) {
                                c4546gr7.c();
                            }
                        } else if (!c4546gr7.U.isEmpty()) {
                            c4546gr7.c();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
