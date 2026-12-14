package defpackage;

/* JADX INFO: renamed from: cE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3308cE0 extends AbstractC2773aE0 {
    public final C5181jE0 S;
    public final C3576dE0 T;
    public final YG U;
    public final Object V;

    public C3308cE0(C5181jE0 c5181jE0, C3576dE0 c3576dE0, YG yg, Object obj) {
        this.S = c5181jE0;
        this.T = c3576dE0;
        this.U = yg;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        C5181jE0 c5181jE0 = this.S;
        c5181jE0.getClass();
        YG ygN0 = C5181jE0.n0(this.U);
        C3576dE0 c3576dE0 = this.T;
        Object obj = this.V;
        if (ygN0 != null) {
            while (AbstractC7981tg3.k(ygN0.S, false, new C3308cE0(c5181jE0, c3576dE0, ygN0, obj), 1) == C1407Nn1.O) {
                ygN0 = C5181jE0.n0(ygN0);
                if (ygN0 == null) {
                }
            }
            return;
        }
        c5181jE0.x(c5181jE0.P(c3576dE0, obj));
    }
}
