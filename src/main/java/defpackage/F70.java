package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class F70 extends G70 {
    public final Runnable Q;

    public F70(long j, Runnable runnable) {
        super(j);
        this.Q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Q.run();
    }

    @Override // defpackage.G70
    public final String toString() {
        return super.toString() + this.Q;
    }
}
