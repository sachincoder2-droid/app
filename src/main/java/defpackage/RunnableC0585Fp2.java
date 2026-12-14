package defpackage;

/* JADX INFO: renamed from: Fp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0585Fp2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1001Jp2 P;
    public final /* synthetic */ C0258Cm Q;

    public /* synthetic */ RunnableC0585Fp2(InterfaceC1001Jp2 interfaceC1001Jp2, C0258Cm c0258Cm, int i) {
        this.O = i;
        this.P = interfaceC1001Jp2;
        this.Q = c0258Cm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.c(this.Q);
                break;
            default:
                this.P.c(this.Q);
                break;
        }
    }
}
