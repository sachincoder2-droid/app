package defpackage;

/* JADX INFO: renamed from: ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6709ox implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8316ux P;

    public /* synthetic */ RunnableC6709ox(C8316ux c8316ux, int i) {
        this.O = i;
        this.P = c8316ux;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8316ux c8316ux = this.P;
                c8316ux.a(c8316ux.Z.h);
                break;
            default:
                this.P.q();
                break;
        }
    }
}
