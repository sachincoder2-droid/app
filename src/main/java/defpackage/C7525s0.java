package defpackage;

/* JADX INFO: renamed from: s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7525s0 extends W73 {
    @Override // defpackage.W73
    public final boolean a(AbstractC8061u0 abstractC8061u0, C6990q0 c6990q0, C6990q0 c6990q1) {
        synchronized (abstractC8061u0) {
            try {
                if (abstractC8061u0.P != c6990q0) {
                    return false;
                }
                abstractC8061u0.P = c6990q1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.W73
    public final boolean b(AbstractC8061u0 abstractC8061u0, Object obj, Object obj2) {
        synchronized (abstractC8061u0) {
            try {
                if (abstractC8061u0.O != obj) {
                    return false;
                }
                abstractC8061u0.O = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.W73
    public final boolean c(AbstractC8061u0 abstractC8061u0, C7793t0 c7793t0, C7793t0 c7793t1) {
        synchronized (abstractC8061u0) {
            try {
                if (abstractC8061u0.Q != c7793t0) {
                    return false;
                }
                abstractC8061u0.Q = c7793t1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.W73
    public final void f(C7793t0 c7793t0, C7793t0 c7793t1) {
        c7793t0.b = c7793t1;
    }

    @Override // defpackage.W73
    public final void g(C7793t0 c7793t0, Thread thread) {
        c7793t0.a = thread;
    }
}
