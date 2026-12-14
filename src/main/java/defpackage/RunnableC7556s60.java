package defpackage;

/* JADX INFO: renamed from: s60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7556s60 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC4075f60 P;

    public /* synthetic */ RunnableC7556s60(InterfaceC4075f60 interfaceC4075f60, int i) {
        this.O = i;
        this.P = interfaceC4075f60;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.getClass();
                break;
            default:
                this.P.f();
                break;
        }
    }
}
