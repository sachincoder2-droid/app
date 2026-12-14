package defpackage;

/* JADX INFO: renamed from: Vt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2263Vt1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2575Yt1 P;

    public /* synthetic */ RunnableC2263Vt1(C2575Yt1 c2575Yt1, int i) {
        this.O = i;
        this.P = c2575Yt1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.g(2, "the key is empty or has whitespace in it");
                break;
            case 1:
                C2575Yt1 c2575Yt1 = this.P;
                if (!c2575Yt1.q) {
                    c2575Yt1.e.a();
                }
                break;
            default:
                C2575Yt1 c2575Yt2 = this.P;
                if (!c2575Yt2.q && !c2575Yt2.r) {
                    c2575Yt2.e.d("");
                    break;
                }
                break;
        }
    }
}
