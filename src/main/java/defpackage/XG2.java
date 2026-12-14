package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class XG2 extends QU {
    public static final XG2 P = new XG2();

    @Override // defpackage.QU
    public final void s0(PU pu, Runnable runnable) {
        AX ax = AX.Q;
        ax.P.d(runnable, AbstractC2960aw2.h, false);
    }

    @Override // defpackage.QU
    public final void t0(PU pu, Runnable runnable) {
        AX ax = AX.Q;
        ax.P.d(runnable, AbstractC2960aw2.h, true);
    }

    public final QU v0(int i) {
        Bh3.b(i);
        if (i >= AbstractC2960aw2.d) {
            return this;
        }
        Bh3.b(i);
        return new C8968xN0(this, i);
    }
}
