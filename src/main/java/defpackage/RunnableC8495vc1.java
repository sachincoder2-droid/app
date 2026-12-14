package defpackage;

/* JADX INFO: renamed from: vc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8495vc1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8763wc1 P;

    public /* synthetic */ RunnableC8495vc1(C8763wc1 c8763wc1, int i) {
        this.O = i;
        this.P = c8763wc1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.c(null);
                break;
            default:
                this.P.hide();
                break;
        }
    }
}
