package defpackage;

/* JADX INFO: renamed from: uf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8241uf0 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0035Ai0 b;
    public final C5319jk1 c;
    public final C5319jk1 d;
    public final C5319jk1 e;
    public final C5319jk1 f;

    public C8241uf0(C3663da c3663da, C3395ca c3395ca) {
        this.a = c3663da;
        this.b = c3395ca;
        int i = DY1.a;
        this.c = new C5319jk1();
        this.d = new C5319jk1();
        this.e = new C5319jk1();
        this.f = new C5319jk1();
    }

    public final boolean a() {
        return this.c.h() || this.e.h() || this.d.h();
    }

    public final void b(C5319jk1 c5319jk1, Object obj) {
        if (c5319jk1.a(obj) && this.c.d + this.d.d + this.e.d == 1) {
            this.a.k(new C3395ca(0, this, C8241uf0.class, "invalidateNodes", "invalidateNodes()V", 0, 3));
        }
    }
}
