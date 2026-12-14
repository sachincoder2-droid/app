package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DZ1 extends AbstractC4621h80 {
    public final VU P;

    public DZ1(int i, int i2, long j, String str) {
        this.P = new VU(i, i2, j, str);
    }

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        VU.g(this.P, runnable, false, 6);
    }

    @Override // defpackage.QU
    public final void t0(PU pu, Runnable runnable) {
        VU.g(this.P, runnable, true, 2);
    }

    @Override // defpackage.AbstractC4621h80
    public final Executor v0() {
        return this.P;
    }
}
