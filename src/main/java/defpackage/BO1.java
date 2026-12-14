package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BO1 {
    public int a;
    public C8979xQ b;
    public C5695l9 c;
    public InterfaceC0555Fi0 d;
    public int e;
    public C2431Xj1 f;
    public C4249fk1 g;

    public BO1(C8979xQ c8979xQ) {
        this.b = c8979xQ;
    }

    public final boolean a() {
        if (this.b == null) {
            return false;
        }
        C5695l9 c5695l9 = this.c;
        return c5695l9 != null ? c5695l9.a() : false;
    }

    public final int b(Object obj) {
        int iQ;
        C8979xQ c8979xQ = this.b;
        if (c8979xQ == null || (iQ = c8979xQ.q(this, obj)) == 0) {
            return 1;
        }
        return iQ;
    }

    public final void c() {
        C8979xQ c8979xQ = this.b;
        if (c8979xQ != null) {
            c8979xQ.x();
        }
        this.b = null;
        this.f = null;
        this.g = null;
    }

    public final void d(boolean z) {
        if (z) {
            this.a |= 32;
        } else {
            this.a &= -33;
        }
    }

    public final void e(InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.d = interfaceC0555Fi0;
    }
}
