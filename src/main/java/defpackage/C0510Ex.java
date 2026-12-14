package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0510Ex extends C1807Rj1 {
    public DX1 l = new DX1();
    public KO0 m;
    public final Object n;

    public C0510Ex(C9072xl c9072xl) {
        this.n = c9072xl;
    }

    @Override // defpackage.KO0
    public final Object c() {
        KO0 ko0 = this.m;
        return ko0 == null ? this.n : ko0.c();
    }

    @Override // defpackage.KO0
    public final void e() {
        Iterator it = this.l.iterator();
        while (true) {
            C9545zX1 c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                return;
            }
            C0536Fd1 c0536Fd1 = (C0536Fd1) ((Map.Entry) c9545zX1.next()).getValue();
            c0536Fd1.O.d(c0536Fd1);
        }
    }

    @Override // defpackage.KO0
    public final void f() {
        Iterator it = this.l.iterator();
        while (true) {
            C9545zX1 c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                return;
            }
            C0536Fd1 c0536Fd1 = (C0536Fd1) ((Map.Entry) c9545zX1.next()).getValue();
            c0536Fd1.O.g(c0536Fd1);
        }
    }
}
