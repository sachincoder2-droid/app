package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M extends C5181jE0 implements InterfaceC4174fU, WU {
    public final PU Q;

    public M(PU pu, boolean z) {
        super(z);
        c0((SD0) pu.N(Rg3.X));
        this.Q = pu.H(this);
    }

    @Override // defpackage.C5181jE0
    public final String I() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.C5181jE0
    public final void b0(C6288nN c6288nN) {
        AbstractC6327nW2.d(this.Q, c6288nN);
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.Q;
    }

    @Override // defpackage.WU
    public final PU i() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        Throwable thA = OU1.a(obj);
        if (thA != null) {
            obj = new C5752lN(thA, false);
        }
        Object objL0 = l0(obj);
        if (objL0 == AbstractC5659l13.b) {
            return;
        }
        z(objL0);
    }

    @Override // defpackage.C5181jE0
    public final void p0(Object obj) {
        if (!(obj instanceof C5752lN)) {
            w0(obj);
            return;
        }
        C5752lN c5752lN = (C5752lN) obj;
        Throwable th = c5752lN.a;
        c5752lN.getClass();
        v0(th, C5752lN.b.get(c5752lN) != 0);
    }

    public void v0(Throwable th, boolean z) {
    }

    public void w0(Object obj) {
    }

    public final void x0(int i, M m, InterfaceC0555Fi0 interfaceC0555Fi0) {
        Object objJ;
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            AbstractC5570kg3.d(interfaceC0555Fi0, m, this);
            return;
        }
        if (iC != 1) {
            if (iC == 2) {
                AbstractC3162bg3.d(AbstractC3162bg3.a(this, interfaceC0555Fi0, m)).l(UG2.a);
                return;
            }
            if (iC != 3) {
                throw new C6288nN();
            }
            try {
                PU pu = this.Q;
                Object objE = AbstractC5957m73.e(pu, null);
                try {
                    if (interfaceC0555Fi0 instanceof AbstractC5337jp) {
                        ZF2.d(2, interfaceC0555Fi0);
                        objJ = interfaceC0555Fi0.j(m, this);
                    } else {
                        objJ = AbstractC3162bg3.h(this, interfaceC0555Fi0, m);
                    }
                    AbstractC5957m73.b(pu, objE);
                    if (objJ != XU.O) {
                        l(objJ);
                    }
                } catch (Throwable th) {
                    AbstractC5957m73.b(pu, objE);
                    throw th;
                }
            } catch (Throwable th2) {
                l(new NU1(th2));
            }
        }
    }
}
