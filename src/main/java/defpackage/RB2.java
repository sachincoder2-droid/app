package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class RB2 extends KZ1 implements Runnable {
    public final long S;

    public RB2(long j, SB2 sb2) {
        super(sb2, sb2.P);
        this.S = j;
    }

    @Override // defpackage.C5181jE0
    public final String m0() {
        return super.m0() + "(timeMillis=" + this.S + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        R03.c(this.Q);
        B(new QB2("Timed out waiting for " + this.S + " ms", this));
    }
}
