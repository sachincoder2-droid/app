package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: xx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9120xx implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0406Dx P;
    public final /* synthetic */ List Q;

    public /* synthetic */ RunnableC9120xx(C0406Dx c0406Dx, ArrayList arrayList, int i) {
        this.O = i;
        this.P = c0406Dx;
        this.Q = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                List list = this.Q;
                C0406Dx c0406Dx = this.P;
                C8316ux c8316ux = c0406Dx.T;
                try {
                    c0406Dx.F((ArrayList) list);
                    return;
                } finally {
                    c8316ux.c();
                }
            default:
                C0406Dx c0406Dx2 = this.P;
                List<C8804wl> list2 = this.Q;
                c0406Dx2.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z = false;
                for (C8804wl c8804wl : list2) {
                    if (c0406Dx2.O.e(c8804wl.a)) {
                        c0406Dx2.O.a.remove(c8804wl.a);
                        arrayList.add(c8804wl.a);
                        if (c8804wl.b == HK1.class) {
                            z = true;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                TextUtils.join(", ", arrayList);
                c0406Dx2.toString();
                if (z) {
                    c0406Dx2.T.U.getClass();
                }
                c0406Dx2.o();
                if (c0406Dx2.O.d().isEmpty()) {
                    c0406Dx2.T.Y.c = false;
                } else {
                    c0406Dx2.J();
                }
                if (!c0406Dx2.O.c().isEmpty()) {
                    c0406Dx2.I();
                    c0406Dx2.B();
                    if (c0406Dx2.n0 == 4) {
                        c0406Dx2.y();
                        return;
                    }
                    return;
                }
                c0406Dx2.T.c();
                c0406Dx2.B();
                c0406Dx2.T.o(false);
                c0406Dx2.Y = c0406Dx2.w();
                c0406Dx2.toString();
                int iC = AbstractC0094Ax.C(c0406Dx2.n0);
                if (iC == 1) {
                    Re3.f(null, c0406Dx2.W == null);
                    c0406Dx2.C(1);
                    return;
                }
                if (iC != 2) {
                    if (iC == 3 || iC == 4) {
                        c0406Dx2.C(6);
                        c0406Dx2.p();
                        return;
                    } else if (iC != 6) {
                        c0406Dx2.toString();
                        return;
                    }
                }
                boolean zA = c0406Dx2.U.a();
                c0406Dx2.C(6);
                if (zA) {
                    Re3.f(null, c0406Dx2.v());
                    c0406Dx2.r();
                    return;
                }
                return;
        }
    }
}
