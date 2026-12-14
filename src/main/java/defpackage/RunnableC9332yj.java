package defpackage;

/* JADX INFO: renamed from: yj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9332yj implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0142Bj P;
    public final /* synthetic */ boolean Q;

    public /* synthetic */ RunnableC9332yj(C0142Bj c0142Bj, boolean z, int i) {
        this.O = i;
        this.P = c0142Bj;
        this.Q = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C0142Bj c0142Bj = this.P;
                int iC = AbstractC0094Ax.C(c0142Bj.g);
                if (iC != 0) {
                    if (iC == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                c0142Bj.b.set(null);
                c0142Bj.c.set(false);
                c0142Bj.g = 2;
                c0142Bj.a.execute(new RunnableC9332yj(c0142Bj, this.Q, 1));
                c0142Bj.d();
                return;
            default:
                C0142Bj c0142Bj2 = this.P;
                int iC2 = AbstractC0094Ax.C(c0142Bj2.g);
                if (iC2 != 0 && iC2 != 1) {
                    if (iC2 == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                boolean z = c0142Bj2.r;
                boolean z2 = this.Q;
                if (z == z2) {
                    return;
                }
                c0142Bj2.r = z2;
                if (c0142Bj2.g == 2) {
                    c0142Bj2.a();
                    return;
                }
                return;
        }
    }
}
