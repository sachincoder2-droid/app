package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1417Nq extends M {
    public final Thread R;
    public final J70 S;

    public C1417Nq(PU pu, Thread thread, J70 j70) {
        super(pu, true);
        this.R = thread;
        this.S = j70;
    }

    @Override // defpackage.C5181jE0
    public final void x(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.R;
        if (AbstractC2894ag3.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
