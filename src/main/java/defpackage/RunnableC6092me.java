package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6092me implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC6092me(Object obj, int i, int i2) {
        this.O = i2;
        this.Q = obj;
        this.P = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        ScheduledFuture scheduledFuture;
        C8360v60 c8360v60;
        switch (this.O) {
            case 0:
                ((IntConsumer) this.Q).accept(this.P);
                return;
            case 1:
                C1429Nt c1429Nt = (C1429Nt) this.Q;
                int i = c1429Nt.l;
                int i2 = this.P;
                if (i == i2) {
                    return;
                }
                int i3 = c1429Nt.h;
                c1429Nt.l = (i2 / i3) * i3;
                return;
            case 2:
                C7824t60 c7824t60 = (C7824t60) this.Q;
                boolean z = c7824t60.i;
                C8360v60 c8360v61 = c7824t60.j;
                if (z) {
                    String str = c8360v61.a;
                    return;
                }
                switch (AbstractC0094Ax.C(c8360v61.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        c8360v61.k.offer(Integer.valueOf(this.P));
                        c8360v61.c();
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v61.C)));
                }
            case 3:
                VO1 vo1 = (VO1) this.Q;
                int i4 = vo1.a0;
                int i5 = this.P;
                vo1.a0 = i5;
                if (i4 != i5) {
                    if (i5 != 3) {
                        if (i5 != 2 || (scheduledFuture = vo1.T) == null || !scheduledFuture.cancel(false) || (c8360v60 = vo1.B) == null) {
                            return;
                        }
                        VO1.q(c8360v60);
                        return;
                    }
                    if (vo1.x == null) {
                        vo1.t(false);
                        return;
                    }
                    vo1.U = true;
                    C6397nm c6397nm = vo1.n;
                    if (c6397nm == null || c6397nm.Y) {
                        return;
                    }
                    vo1.r(c6397nm, 4, null);
                    return;
                }
                return;
            default:
                ((Cg3) this.Q).e(this.P);
                return;
        }
    }
}
