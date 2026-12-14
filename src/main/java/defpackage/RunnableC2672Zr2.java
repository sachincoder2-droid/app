package defpackage;

/* JADX INFO: renamed from: Zr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2672Zr2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2944as2 P;

    public /* synthetic */ RunnableC2672Zr2(C2944as2 c2944as2, int i) {
        this.O = i;
        this.P = c2944as2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C2944as2 c2944as2 = this.P;
                c2944as2.R = null;
                c2944as2.b();
                break;
            default:
                this.P.b();
                break;
        }
    }
}
