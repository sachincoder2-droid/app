package defpackage;

/* JADX INFO: renamed from: qp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7216qp2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8555vp2 P;

    public /* synthetic */ RunnableC7216qp2(C8555vp2 c8555vp2, int i) {
        this.O = i;
        this.P = c8555vp2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8555vp2 c8555vp2 = this.P;
                c8555vp2.getClass();
                AbstractC3162bg3.g().execute(new RunnableC7216qp2(c8555vp2, 2));
                break;
            case 1:
                this.P.d();
                break;
            default:
                C8555vp2 c8555vp3 = this.P;
                if (!c8555vp3.o) {
                    c8555vp3.e();
                }
                break;
        }
    }
}
