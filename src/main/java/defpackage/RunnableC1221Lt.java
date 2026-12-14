package defpackage;

/* JADX INFO: renamed from: Lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1221Lt implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1429Nt P;

    public /* synthetic */ RunnableC1221Lt(C1429Nt c1429Nt, int i) {
        this.O = i;
        this.P = c1429Nt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C1429Nt c1429Nt = this.P;
                c1429Nt.k.set(false);
                c1429Nt.g.f();
                synchronized (c1429Nt.e) {
                    c1429Nt.f = null;
                    c1429Nt.c.clear();
                    break;
                }
                return;
            case 1:
                C1429Nt c1429Nt2 = this.P;
                c1429Nt2.getClass();
                try {
                    c1429Nt2.g.d();
                    if (c1429Nt2.k.getAndSet(true)) {
                        return;
                    }
                    c1429Nt2.b();
                    return;
                } catch (C0350Dj e) {
                    throw new RuntimeException(e);
                }
            case 2:
                this.P.b();
                return;
            default:
                C1429Nt c1429Nt3 = this.P;
                c1429Nt3.k.set(false);
                c1429Nt3.g.e();
                synchronized (c1429Nt3.e) {
                    c1429Nt3.f = null;
                    c1429Nt3.c.clear();
                    break;
                }
                return;
        }
    }
}
