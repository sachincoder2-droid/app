package defpackage;

/* JADX INFO: renamed from: gt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4554gt2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5624kt2 P;

    public /* synthetic */ RunnableC4554gt2(C5624kt2 c5624kt2, int i) {
        this.O = i;
        this.P = c5624kt2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C5624kt2 c5624kt2 = this.P;
                c5624kt2.c.clear();
                c5624kt2.a();
                break;
            default:
                C5624kt2 c5624kt3 = this.P;
                if (c5624kt3.c.isEmpty()) {
                    c5624kt3.a();
                }
                break;
        }
    }
}
