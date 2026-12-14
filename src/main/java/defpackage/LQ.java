package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface LQ {
    static void t(C2911ak1 c2911ak1, LQ lq, LQ lq2, C0358Dl c0358Dl) {
        if (!Objects.equals(c0358Dl, InterfaceC0199Bx0.u)) {
            c2911ak1.n(c0358Dl, lq2.b(c0358Dl), lq2.h(c0358Dl));
            return;
        }
        C4980iU1 c4980iU1 = (C4980iU1) lq2.d(c0358Dl, null);
        C4980iU1 c4980iU2 = (C4980iU1) lq.d(c0358Dl, null);
        KQ kqB = lq2.b(c0358Dl);
        if (c4980iU1 == null) {
            c4980iU1 = c4980iU2;
        } else if (c4980iU2 != null) {
            Rg3 rg3 = c4980iU1.a;
            if (rg3 == null) {
                rg3 = c4980iU2.a;
            }
            C5246jU1 c5246jU1 = c4980iU1.b;
            if (c5246jU1 == null) {
                c5246jU1 = c4980iU2.b;
            }
            int i = c4980iU1.c;
            if (i == 0) {
                i = c4980iU2.c;
            }
            c4980iU2 = new C4980iU1(rg3, c5246jU1, i);
            c4980iU1 = c4980iU2;
        }
        c2911ak1.n(c0358Dl, kqB, c4980iU1);
    }

    static C7239qv1 x(LQ lq, LQ lq2) {
        if (lq == null && lq2 == null) {
            return C7239qv1.Q;
        }
        C2911ak1 c2911ak1I = lq2 != null ? C2911ak1.i(lq2) : C2911ak1.g();
        if (lq != null) {
            Iterator it = lq.f().iterator();
            while (it.hasNext()) {
                t(c2911ak1I, lq2, lq, (C0358Dl) it.next());
            }
        }
        return C7239qv1.e(c2911ak1I);
    }

    boolean a(C0358Dl c0358Dl);

    KQ b(C0358Dl c0358Dl);

    Object d(C0358Dl c0358Dl, Object obj);

    Set f();

    Object h(C0358Dl c0358Dl);

    Set j(C0358Dl c0358Dl);

    Object k(C0358Dl c0358Dl, KQ kq);

    void l(C1445Nx c1445Nx);
}
