package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: xN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8968xN0 extends QU implements InterfaceC2852aY {
    public static final /* synthetic */ AtomicIntegerFieldUpdater U = AtomicIntegerFieldUpdater.newUpdater(C8968xN0.class, "runningWorkers$volatile");
    public final QU P;
    public final int Q;
    public final /* synthetic */ InterfaceC2852aY R;
    public final SQ0 S;
    public final Object T;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C8968xN0(QU qu, int i) {
        this.P = qu;
        this.Q = i;
        InterfaceC2852aY interfaceC2852aY = qu instanceof InterfaceC2852aY ? (InterfaceC2852aY) qu : null;
        this.R = interfaceC2852aY == null ? AbstractC5524kX.a : interfaceC2852aY;
        this.S = new SQ0();
        this.T = new Object();
    }

    @Override // defpackage.InterfaceC2852aY
    public final InterfaceC8062u00 c0(long j, Runnable runnable, PU pu) {
        return this.R.c0(j, runnable, pu);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        Runnable runnableV0;
        this.S.a(runnable);
        if (U.get(this) >= this.Q || !w0() || (runnableV0 = v0()) == null) {
            return;
        }
        this.P.s0(this, new RunnableC2218Vi0((Object) this, (Object) runnableV0, false, 6));
    }

    @Override // defpackage.QU
    public final void t0(PU pu, Runnable runnable) {
        Runnable runnableV0;
        this.S.a(runnable);
        if (U.get(this) >= this.Q || !w0() || (runnableV0 = v0()) == null) {
            return;
        }
        this.P.t0(this, new RunnableC2218Vi0((Object) this, (Object) runnableV0, false, 6));
    }

    public final Runnable v0() {
        while (true) {
            Runnable runnable = (Runnable) this.S.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.T) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = U;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.S.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.InterfaceC2852aY
    public final void w(long j, C2181Uz c2181Uz) {
        this.R.w(j, c2181Uz);
    }

    public final boolean w0() {
        synchronized (this.T) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = U;
            if (atomicIntegerFieldUpdater.get(this) >= this.Q) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
