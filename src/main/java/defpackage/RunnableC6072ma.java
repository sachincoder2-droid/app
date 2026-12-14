package defpackage;

/* JADX INFO: renamed from: ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6072ma implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0035Ai0 P;

    public /* synthetic */ RunnableC6072ma(int i, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = i;
        this.P = interfaceC0035Ai0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.a();
                break;
            case 1:
                this.P.a();
                break;
            case 2:
                this.P.a();
                break;
            case 3:
                try {
                    this.P.a();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 4:
                this.P.a();
                break;
            case 5:
                this.P.a();
                break;
            default:
                this.P.a();
                break;
        }
    }
}
