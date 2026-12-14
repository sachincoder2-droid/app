package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X extends R73 {
    @Override // defpackage.R73
    public final boolean b(Z z, U u, U u2) {
        synchronized (z) {
            try {
                if (z.P != u) {
                    return false;
                }
                z.P = u2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.R73
    public final boolean c(Z z, Object obj, Object obj2) {
        synchronized (z) {
            try {
                if (z.O != obj) {
                    return false;
                }
                z.O = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.R73
    public final boolean d(Z z, Y y, Y y2) {
        synchronized (z) {
            try {
                if (z.Q != y) {
                    return false;
                }
                z.Q = y2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.R73
    public final void j(Y y, Y y2) {
        y.b = y2;
    }

    @Override // defpackage.R73
    public final void k(Y y, Thread thread) {
        y.a = thread;
    }
}
