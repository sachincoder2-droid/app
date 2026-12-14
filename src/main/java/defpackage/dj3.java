package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class dj3 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ dj3(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8795wi3 c8795wi3 = (C8795wi3) this.P;
                try {
                    c8795wi3.l(((Callable) this.Q).call());
                    return;
                } catch (Exception e) {
                    c8795wi3.k(e);
                    return;
                } catch (Throwable th) {
                    c8795wi3.k(new RuntimeException(th));
                    return;
                }
            default:
                C2881ae0 c2881ae0 = (C2881ae0) this.P;
                AtomicReference atomicReference = (AtomicReference) c2881ae0.d;
                AtomicReference atomicReference2 = (AtomicReference) c2881ae0.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    throw new IllegalStateException();
                }
                try {
                    ((Runnable) this.Q).run();
                    atomicReference2.set(null);
                    c2881ae0.n();
                    return;
                } catch (Throwable th2) {
                    try {
                        atomicReference2.set(null);
                        c2881ae0.n();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
        }
    }
}
