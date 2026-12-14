package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class M33 implements Cloneable, InterfaceC3003b53 {
    public final W33 O;
    public W33 P;

    public M33(W33 w33) {
        this.O = w33;
        if (w33.k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.P = (W33) w33.m(4, null);
    }

    @Override // defpackage.InterfaceC3003b53
    public final boolean a() {
        return W33.j(this.P, false);
    }

    public final void b(W33 w33) {
        if (this.O.equals(w33)) {
            return;
        }
        if (!this.P.k()) {
            g();
        }
        W33 w34 = this.P;
        C7554s53.c.a(w34.getClass()).d(w34, w33);
    }

    public final W33 c() {
        W33 w33D = d();
        if (W33.j(w33D, true)) {
            return w33D;
        }
        throw new C8631w63();
    }

    public final Object clone() {
        M33 m33 = (M33) this.O.m(5, null);
        m33.P = d();
        return m33;
    }

    public W33 d() {
        if (!this.P.k()) {
            return this.P;
        }
        W33 w33 = this.P;
        w33.getClass();
        C7554s53.c.a(w33.getClass()).a(w33);
        w33.g();
        return this.P;
    }

    public /* bridge */ AbstractC7539s23 e() {
        return d();
    }

    public final void f() {
        if (this.P.k()) {
            return;
        }
        g();
    }

    public void g() {
        W33 w33 = (W33) this.O.m(4, null);
        C7554s53.c.a(w33.getClass()).d(w33, this.P);
        this.P = w33;
    }
}
