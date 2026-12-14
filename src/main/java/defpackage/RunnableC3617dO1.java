package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: dO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3617dO1 implements Runnable {
    public final InterfaceC2585Yw O;
    public volatile AtomicInteger P = new AtomicInteger(0);
    public final /* synthetic */ C4420gO1 Q;

    public RunnableC3617dO1(C4420gO1 c4420gO1, InterfaceC2585Yw interfaceC2585Yw) {
        this.Q = c4420gO1;
        this.O = interfaceC2585Yw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0734Hb c0734Hb;
        String str = "OkHttp " + this.Q.P.a.f();
        C4420gO1 c4420gO1 = this.Q;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            c4420gO1.T.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.O.i(c4420gO1.h());
                        c0734Hb = c4420gO1.O.O;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            ZE1 ze1 = ZE1.a;
                            ZE1 ze2 = ZE1.a;
                            String str2 = "Callback failure for " + C4420gO1.a(c4420gO1);
                            ze2.getClass();
                            ZE1.i(4, str2, e);
                        } else {
                            this.O.f(e);
                        }
                        c0734Hb = c4420gO1.O.O;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        c4420gO1.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            AbstractC4887i73.a(iOException, th);
                            this.O.f(iOException);
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
                c0734Hb.b(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th3) {
                c4420gO1.O.O.b(this);
                throw th3;
            }
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
