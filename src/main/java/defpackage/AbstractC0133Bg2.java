package defpackage;

/* JADX INFO: renamed from: Bg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0133Bg2 {
    public C0549Fg2 a;
    public int b;
    public boolean c;
    public int d;

    public AbstractC0133Bg2(int i, C0549Fg2 c0549Fg2) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = c0549Fg2;
        this.b = i;
        if (i != 0) {
            C0549Fg2 c0549Fg2E = e();
            C2231Vl1 c2231Vl1 = AbstractC0757Hg2.a;
            int[] iArr = c0549Fg2E.R;
            if (iArr != null) {
                i = iArr[0];
            } else {
                long j = c0549Fg2E.P;
                int i2 = c0549Fg2E.Q;
                if (j != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
                } else {
                    long j2 = c0549Fg2E.O;
                    if (j2 != 0) {
                        i2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
                    }
                }
                i = iNumberOfTrailingZeros + i2;
            }
            synchronized (AbstractC0757Hg2.b) {
                iA = AbstractC0757Hg2.e.a(i);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void p(AbstractC0133Bg2 abstractC0133Bg2) {
        AbstractC0757Hg2.a.x(abstractC0133Bg2);
    }

    public final void a() {
        synchronized (AbstractC0757Hg2.b) {
            b();
            o();
        }
    }

    public void b() {
        AbstractC0757Hg2.c = AbstractC0757Hg2.c.e(d());
    }

    public abstract void c();

    public int d() {
        return this.b;
    }

    public C0549Fg2 e() {
        return this.a;
    }

    public abstract InterfaceC0139Bi0 f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract InterfaceC0139Bi0 i();

    public final AbstractC0133Bg2 j() {
        C2231Vl1 c2231Vl1 = AbstractC0757Hg2.a;
        AbstractC0133Bg2 abstractC0133Bg2 = (AbstractC0133Bg2) c2231Vl1.i();
        c2231Vl1.x(this);
        return abstractC0133Bg2;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(InterfaceC4258fm2 interfaceC4258fm2);

    public void o() {
        int i = this.d;
        if (i >= 0) {
            AbstractC0757Hg2.u(i);
            this.d = -1;
        }
    }

    public void q(int i) {
        this.b = i;
    }

    public void r(C0549Fg2 c0549Fg2) {
        this.a = c0549Fg2;
    }

    public void s(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public abstract AbstractC0133Bg2 t(InterfaceC0139Bi0 interfaceC0139Bi0);
}
