package defpackage;

/* JADX INFO: renamed from: jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5377jz implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5645kz P;
    public final /* synthetic */ String Q;

    public /* synthetic */ RunnableC5377jz(C5645kz c5645kz, String str, int i) {
        this.O = i;
        this.P = c5645kz;
        this.Q = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.b.onCameraAvailable(this.Q);
                break;
            default:
                this.P.b.onCameraUnavailable(this.Q);
                break;
        }
    }
}
