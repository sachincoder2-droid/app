package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: renamed from: Xq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2460Xq2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2668Zq2 P;
    public final /* synthetic */ C2668Zq2 Q;

    public /* synthetic */ RunnableC2460Xq2(C2668Zq2 c2668Zq2, C2668Zq2 c2668Zq3, int i) {
        this.O = i;
        this.P = c2668Zq2;
        this.Q = c2668Zq3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C2668Zq2 c2668Zq2 = this.P;
                C2668Zq2 c2668Zq3 = this.Q;
                C4561gv1 c4561gv1 = c2668Zq2.b;
                synchronized (c4561gv1.b) {
                    ((LinkedHashSet) c4561gv1.c).remove(c2668Zq2);
                    ((LinkedHashSet) c4561gv1.d).remove(c2668Zq2);
                    break;
                }
                c2668Zq2.g(c2668Zq3);
                Objects.requireNonNull(c2668Zq2.f);
                c2668Zq2.f.c(c2668Zq3);
                return;
            default:
                C2668Zq2 c2668Zq4 = this.P;
                Objects.requireNonNull(c2668Zq4.f);
                c2668Zq4.f.g(this.Q);
                return;
        }
    }
}
