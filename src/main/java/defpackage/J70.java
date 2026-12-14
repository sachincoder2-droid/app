package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J70 extends QU {
    public static final /* synthetic */ int S = 0;
    public long P;
    public boolean Q;
    public C8791wi R;

    public abstract long A0();

    public final boolean B0() {
        C8791wi c8791wi = this.R;
        if (c8791wi == null) {
            return false;
        }
        AbstractC4849i00 abstractC4849i00 = (AbstractC4849i00) (c8791wi.isEmpty() ? null : c8791wi.o());
        if (abstractC4849i00 == null) {
            return false;
        }
        abstractC4849i00.run();
        return true;
    }

    public void C0(long j, G70 g70) {
        RunnableC5256jX.W.G0(j, g70);
    }

    public abstract void shutdown();

    public final void v0(boolean z) {
        long j = this.P - (z ? 4294967296L : 1L);
        this.P = j;
        if (j <= 0 && this.Q) {
            shutdown();
        }
    }

    public final void w0(AbstractC4849i00 abstractC4849i00) {
        C8791wi c8791wi = this.R;
        if (c8791wi == null) {
            c8791wi = new C8791wi();
            this.R = c8791wi;
        }
        c8791wi.h(abstractC4849i00);
    }

    public abstract Thread x0();

    public final void y0(boolean z) {
        this.P = (z ? 4294967296L : 1L) + this.P;
        if (z) {
            return;
        }
        this.Q = true;
    }

    public final boolean z0() {
        return this.P >= 4294967296L;
    }
}
