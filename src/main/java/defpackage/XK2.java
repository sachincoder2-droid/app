package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class XK2 implements Runnable {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ XK2(C3338cL2 c3338cL2, C8555vp2 c8555vp2, InterfaceC1657Py interfaceC1657Py, C3606dL2 c3606dL2, int i) {
        this.Q = c3338cL2;
        this.R = c8555vp2;
        this.S = interfaceC1657Py;
        this.T = c3606dL2;
        this.P = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        RunnableC6072ma runnableC6072ma;
        switch (this.O) {
            case 0:
                C3338cL2 c3338cL2 = (C3338cL2) this.Q;
                InterfaceC1657Py interfaceC1657PyC = c3338cL2.c();
                InterfaceC1657Py interfaceC1657Py = (InterfaceC1657Py) this.S;
                if (interfaceC1657Py == interfaceC1657PyC) {
                    c3338cL2.r = ((C8555vp2) this.R).c(interfaceC1657Py);
                    ((InterfaceC6283nL2) ((C3606dL2) this.T).h(C3606dL2.P)).c(c3338cL2.r, this.P);
                    c3338cL2.J();
                    return;
                }
                return;
            default:
                C4961iP2 c4961iP2 = (C4961iP2) this.Q;
                String str = (String) this.R;
                C6547oK2 c6547oK2 = (C6547oK2) this.S;
                int i = this.P;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.T;
                try {
                    try {
                        c4961iP2.a(str, c6547oK2, i);
                        if (i == c4961iP2.f) {
                            c4961iP2.b();
                            handler = c4961iP2.e;
                            runnableC6072ma = new RunnableC6072ma(6, (C5372jx2) interfaceC0035Ai0);
                            handler.post(runnableC6072ma);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e.getMessage();
                        if (i != c4961iP2.f) {
                            return;
                        }
                        c4961iP2.b();
                        handler = c4961iP2.e;
                        runnableC6072ma = new RunnableC6072ma(6, (C5372jx2) interfaceC0035Ai0);
                    }
                } catch (Throwable th) {
                    if (i == c4961iP2.f) {
                        c4961iP2.b();
                        c4961iP2.e.post(new RunnableC6072ma(6, (C5372jx2) interfaceC0035Ai0));
                    }
                    throw th;
                }
                break;
        }
    }

    public /* synthetic */ XK2(C4961iP2 c4961iP2, String str, C6547oK2 c6547oK2, int i, C5372jx2 c5372jx2) {
        this.Q = c4961iP2;
        this.R = str;
        this.S = c6547oK2;
        this.P = i;
        this.T = c5372jx2;
    }
}
