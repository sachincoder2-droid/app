package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YN1 extends AbstractC0133Bg2 {
    public final InterfaceC0139Bi0 e;
    public int f;

    public YN1(int i, C0549Fg2 c0549Fg2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(i, c0549Fg2);
        this.e = interfaceC0139Bi0;
        this.f = 1;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (AbstractC0757Hg2.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC0757Hg2.u(i);
                this.d = -1;
            }
        }
    }

    @Override // defpackage.AbstractC0133Bg2
    public final InterfaceC0139Bi0 f() {
        return this.e;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final boolean g() {
        return true;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final InterfaceC0139Bi0 i() {
        return null;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void k() {
        this.f++;
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void m() {
    }

    @Override // defpackage.AbstractC0133Bg2
    public final void n(InterfaceC4258fm2 interfaceC4258fm2) {
        C2231Vl1 c2231Vl1 = AbstractC0757Hg2.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // defpackage.AbstractC0133Bg2
    public final AbstractC0133Bg2 t(InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC0757Hg2.d(this);
        return new C1507Om1(this.b, this.a, AbstractC0757Hg2.l(interfaceC0139Bi0, this.e, true), this);
    }
}
