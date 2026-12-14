package defpackage;

/* JADX INFO: renamed from: cK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3334cK2 extends AbstractC5375jy1 {
    public final C9126xy1 e;
    public final C9126xy1 f;
    public final UJ2 g;
    public final C8322uy1 h;
    public float i;
    public C0482Eq j;
    public int k;

    public C3334cK2(C2922an0 c2922an0) {
        C2088Ub2 c2088Ub2 = new C2088Ub2(0L);
        H53 h53 = H53.Y;
        this.e = T03.h(c2088Ub2, h53);
        this.f = T03.h(Boolean.FALSE, h53);
        UJ2 uj2 = new UJ2(c2922an0);
        uj2.f = new C8918xA2(this, 6);
        this.g = uj2;
        this.h = R03.d(0);
        this.i = 1.0f;
        this.k = -1;
    }

    @Override // defpackage.AbstractC5375jy1
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.AbstractC5375jy1
    public final void b(C0482Eq c0482Eq) {
        this.j = c0482Eq;
    }

    @Override // defpackage.AbstractC5375jy1
    public final long d() {
        return ((C2088Ub2) this.e.getValue()).a;
    }

    @Override // defpackage.AbstractC5375jy1
    public final void e(InterfaceC2990b30 interfaceC2990b30) {
        C0482Eq c0482Eq = this.j;
        UJ2 uj2 = this.g;
        if (c0482Eq == null) {
            c0482Eq = (C0482Eq) uj2.g.getValue();
        }
        if (((Boolean) this.f.getValue()).booleanValue() && interfaceC2990b30.getLayoutDirection() == EnumC8144uI0.P) {
            long jB0 = interfaceC2990b30.b0();
            C7398rW2 c7398rW2H = interfaceC2990b30.H();
            long jC = c7398rW2H.C();
            c7398rW2H.t().o();
            try {
                ((LW1) c7398rW2H.P).J(-1.0f, 1.0f, jB0);
                uj2.e(interfaceC2990b30, this.i, c0482Eq);
                AbstractC3708dj.p(c7398rW2H, jC);
            } catch (Throwable th) {
                AbstractC3708dj.p(c7398rW2H, jC);
                throw th;
            }
        } else {
            uj2.e(interfaceC2990b30, this.i, c0482Eq);
        }
        this.k = this.h.h();
    }
}
