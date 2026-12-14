package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IX implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1105Kp2 P;

    public /* synthetic */ IX(C1105Kp2 c1105Kp2, int i) {
        this.O = i;
        this.P = c1105Kp2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.d();
                break;
            default:
                this.P.f.cancel(true);
                break;
        }
    }
}
