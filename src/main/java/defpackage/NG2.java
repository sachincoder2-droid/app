package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class NG2 extends KZ1 {
    public final ThreadLocal S;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public NG2(InterfaceC4174fU interfaceC4174fU, PU pu) {
        OG2 og2 = OG2.O;
        super(interfaceC4174fU, pu.N(og2) == null ? pu.H(og2) : pu);
        this.S = new ThreadLocal();
        if (interfaceC4174fU.h().N(Ki3.S) instanceof QU) {
            return;
        }
        Object objE = AbstractC5957m73.e(pu, null);
        AbstractC5957m73.b(pu, objE);
        z0(pu, objE);
    }

    public final boolean y0() {
        boolean z = this.threadLocalIsSet && this.S.get() == null;
        this.S.remove();
        return !z;
    }

    @Override // defpackage.KZ1, defpackage.C5181jE0
    public final void z(Object obj) {
        if (this.threadLocalIsSet) {
            C5911ly1 c5911ly1 = (C5911ly1) this.S.get();
            if (c5911ly1 != null) {
                AbstractC5957m73.b((PU) c5911ly1.O, c5911ly1.P);
            }
            this.S.remove();
        }
        Object objA = Yh3.a(obj);
        InterfaceC4174fU interfaceC4174fU = this.R;
        PU puH = interfaceC4174fU.h();
        Object objE = AbstractC5957m73.e(puH, null);
        NG2 ng2P = objE != AbstractC5957m73.a ? ZF2.p(interfaceC4174fU, puH, objE) : null;
        try {
            this.R.l(objA);
        } finally {
            if (ng2P == null || ng2P.y0()) {
                AbstractC5957m73.b(puH, objE);
            }
        }
    }

    public final void z0(PU pu, Object obj) {
        this.threadLocalIsSet = true;
        this.S.set(new C5911ly1(pu, obj));
    }
}
