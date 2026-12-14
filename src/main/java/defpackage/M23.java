package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class M23 implements InterfaceC7708sf3, InterfaceC3215bt1, InterfaceC2467Xs1, InterfaceC1004Jq1 {
    public final /* synthetic */ int O;
    public final Executor P;
    public final InterfaceC4442gU Q;
    public final C8795wi3 R;

    public /* synthetic */ M23(Executor executor, InterfaceC4442gU interfaceC4442gU, C8795wi3 c8795wi3, int i) {
        this.O = i;
        this.P = executor;
        this.Q = interfaceC4442gU;
        this.R = c8795wi3;
    }

    @Override // defpackage.InterfaceC7708sf3
    public final void a(C8795wi3 c8795wi3) {
        switch (this.O) {
            case 0:
                this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 19));
                break;
            default:
                this.P.execute(new RunnableC2218Vi0((Object) this, (Object) c8795wi3, false, 20));
                break;
        }
    }

    @Override // defpackage.InterfaceC3215bt1
    public void e(Object obj) {
        this.R.l(obj);
    }

    @Override // defpackage.InterfaceC1004Jq1
    public void g() {
        this.R.m();
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
        this.R.k(exc);
    }
}
