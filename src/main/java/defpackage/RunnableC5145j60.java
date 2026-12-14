package defpackage;

/* JADX INFO: renamed from: j60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5145j60 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8360v60 P;

    public /* synthetic */ RunnableC5145j60(C8360v60 c8360v60, int i) {
        this.O = i;
        this.P = c8360v60;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8360v60 c8360v60 = this.P;
                Z03.a(c8360v60.a(), new C6666om0(c8360v60, 20), c8360v60.h);
                return;
            case 1:
                C8360v60 c8360v61 = this.P;
                c8360v61.h.execute(new RunnableC5145j60(c8360v61, 2));
                return;
            case 2:
                C8360v60 c8360v62 = this.P;
                if (c8360v62.u) {
                    c8360v62.v = null;
                    c8360v62.j();
                    c8360v62.u = false;
                    return;
                }
                return;
            case 3:
                C8360v60 c8360v63 = this.P;
                int iC = AbstractC0094Ax.C(c8360v63.C);
                if (iC == 1) {
                    c8360v63.g();
                    return;
                } else {
                    if (iC == 6 || iC == 8) {
                        throw new IllegalStateException("Encoder is released");
                    }
                    return;
                }
            case 4:
                C8360v60 c8360v64 = this.P;
                switch (AbstractC0094Ax.C(c8360v64.C)) {
                    case 0:
                    case 1:
                    case 2:
                    case 7:
                        c8360v64.f();
                        return;
                    case 3:
                    case 4:
                    case 5:
                        c8360v64.i(7);
                        return;
                    case 6:
                    case 8:
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v64.C)));
                }
            default:
                C8360v60 c8360v65 = this.P;
                c8360v65.z = true;
                if (c8360v65.y) {
                    c8360v65.e.stop();
                    c8360v65.h();
                    return;
                }
                return;
        }
    }
}
