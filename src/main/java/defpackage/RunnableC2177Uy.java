package defpackage;

/* JADX INFO: renamed from: Uy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2177Uy implements Runnable {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC4174fU P;
    public final /* synthetic */ InterfaceFutureC7364rO0 Q;

    public RunnableC2177Uy(RunnableC6784pD runnableC6784pD, C9277yX1 c9277yX1) {
        this.Q = runnableC6784pD;
        this.P = c9277yX1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6014mL1 c6014mL1;
        Object nu1;
        switch (this.O) {
            case 0:
                try {
                    c6014mL1 = (C6014mL1) this.Q.get();
                } catch (Throwable th) {
                    th.getMessage();
                    c6014mL1 = null;
                }
                this.P.l(c6014mL1);
                break;
            default:
                try {
                    nu1 = (C6014mL1) this.Q.get();
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                this.P.l(nu1);
                break;
        }
    }

    public RunnableC2177Uy(C9277yX1 c9277yX1, C9293yb0 c9293yb0, RunnableC6784pD runnableC6784pD) {
        this.P = c9277yX1;
        this.Q = runnableC6784pD;
    }
}
