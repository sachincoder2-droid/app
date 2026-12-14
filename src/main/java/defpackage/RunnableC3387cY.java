package defpackage;

/* JADX INFO: renamed from: cY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3387cY implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3655dY P;

    public /* synthetic */ RunnableC3387cY(C3655dY c3655dY, int i) {
        this.O = i;
        this.P = c3655dY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C3655dY.a(this.P);
                break;
            default:
                C3655dY.c(this.P);
                break;
        }
    }
}
