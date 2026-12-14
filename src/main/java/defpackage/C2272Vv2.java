package defpackage;

/* JADX INFO: renamed from: Vv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2272Vv2 {
    public final C8795wi3 a = new C8795wi3();

    public C2272Vv2() {
    }

    public final void a(Exception exc) {
        this.a.k(exc);
    }

    public final void b(Object obj) {
        this.a.l(obj);
    }

    public final boolean c(Exception exc) {
        C8795wi3 c8795wi3 = this.a;
        c8795wi3.getClass();
        Je3.i(exc, "Exception must not be null");
        synchronized (c8795wi3.a) {
            try {
                if (c8795wi3.c) {
                    return false;
                }
                c8795wi3.c = true;
                c8795wi3.f = exc;
                c8795wi3.b.B(c8795wi3);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.a.n(obj);
    }

    public C2272Vv2(C1563Pa1 c1563Pa1) {
        RF0 rf0 = new RF0(this, 25);
        c1563Pa1.getClass();
        C1563Pa1 c1563Pa2 = new C1563Pa1(rf0, 21);
        ((C8795wi3) c1563Pa1.P).c(AbstractC2376Wv2.a, c1563Pa2);
    }
}
