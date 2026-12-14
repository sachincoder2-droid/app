package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface WN1 extends LQ {
    @Override // defpackage.LQ
    default boolean a(C0358Dl c0358Dl) {
        return c().a(c0358Dl);
    }

    @Override // defpackage.LQ
    default KQ b(C0358Dl c0358Dl) {
        return c().b(c0358Dl);
    }

    LQ c();

    @Override // defpackage.LQ
    default Object d(C0358Dl c0358Dl, Object obj) {
        return c().d(c0358Dl, obj);
    }

    @Override // defpackage.LQ
    default Set f() {
        return c().f();
    }

    @Override // defpackage.LQ
    default Object h(C0358Dl c0358Dl) {
        return c().h(c0358Dl);
    }

    @Override // defpackage.LQ
    default Set j(C0358Dl c0358Dl) {
        return c().j(c0358Dl);
    }

    @Override // defpackage.LQ
    default Object k(C0358Dl c0358Dl, KQ kq) {
        return c().k(c0358Dl, kq);
    }

    @Override // defpackage.LQ
    default void l(C1445Nx c1445Nx) {
        c().l(c1445Nx);
    }
}
