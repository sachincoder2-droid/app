package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TE2 extends AbstractC0133Bg2 {
    public final AbstractC0133Bg2 e;
    public final boolean f;
    public final boolean g;
    public InterfaceC0139Bi0 h;
    public final long i;

    public TE2(AbstractC0133Bg2 abstractC0133Bg2, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        InterfaceC0139Bi0 interfaceC0139Bi0F;
        super(0, C0549Fg2.S);
        this.e = abstractC0133Bg2;
        this.f = false;
        this.g = z;
        this.h = AbstractC0757Hg2.l(interfaceC0139Bi0, (abstractC0133Bg2 == null || (interfaceC0139Bi0F = abstractC0133Bg2.f()) == null) ? ((C8273um0) AbstractC0757Hg2.i.get()).e : interfaceC0139Bi0F, false);
        this.i = AbstractC8373v83.f();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void c() {
        AbstractC0133Bg2 abstractC0133Bg2;
        this.c = true;
        if (!this.g || (abstractC0133Bg2 = this.e) == null) {
            return;
        }
        abstractC0133Bg2.c();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final int d() {
        return u().d();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final C0549Fg2 e() {
        return u().e();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final InterfaceC0139Bi0 f() {
        return this.h;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final boolean g() {
        return u().g();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final InterfaceC0139Bi0 i() {
        return null;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void k() {
        L63.c();
        throw null;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void l() {
        L63.c();
        throw null;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void m() {
        u().m();
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void n(InterfaceC4258fm2 interfaceC4258fm2) {
        u().n(interfaceC4258fm2);
    }

    @Override // defpackage.AbstractC0133Bg2
    public final AbstractC0133Bg2 t(InterfaceC0139Bi0 interfaceC0139Bi0) {
        InterfaceC0139Bi0 interfaceC0139Bi0L = AbstractC0757Hg2.l(interfaceC0139Bi0, this.h, true);
        return !this.f ? AbstractC0757Hg2.h(u().t(null), interfaceC0139Bi0L, true) : u().t(interfaceC0139Bi0L);
    }

    public final AbstractC0133Bg2 u() {
        AbstractC0133Bg2 abstractC0133Bg2 = this.e;
        return abstractC0133Bg2 == null ? (AbstractC0133Bg2) AbstractC0757Hg2.i.get() : abstractC0133Bg2;
    }
}
