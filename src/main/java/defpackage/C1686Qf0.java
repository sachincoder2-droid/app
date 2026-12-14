package defpackage;

/* JADX INFO: renamed from: Qf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1686Qf0 extends AbstractC2902ai1 implements InterfaceC3047bF2, InterfaceC7202qm0 {
    public static final Rg3 d0 = new Rg3(27);
    public boolean b0;
    public InterfaceC7876tI0 c0;

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    public final C1790Rf0 Q0() {
        if (!this.a0) {
            return null;
        }
        InterfaceC3047bF2 interfaceC3047bF2A = Wb3.a(this, C1790Rf0.c0);
        if (interfaceC3047bF2A instanceof C1790Rf0) {
            return (C1790Rf0) interfaceC3047bF2A;
        }
        return null;
    }

    @Override // defpackage.InterfaceC3047bF2
    public final Object s() {
        return d0;
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        C1790Rf0 c1790Rf0Q0;
        this.c0 = abstractC0472En1;
        if (this.b0) {
            if (!abstractC0472En1.Z0().a0) {
                C1790Rf0 c1790Rf0Q1 = Q0();
                if (c1790Rf0Q1 != null) {
                    c1790Rf0Q1.Q0(null);
                    return;
                }
                return;
            }
            InterfaceC7876tI0 interfaceC7876tI0 = this.c0;
            if (interfaceC7876tI0 == null || !interfaceC7876tI0.J() || (c1790Rf0Q0 = Q0()) == null) {
                return;
            }
            c1790Rf0Q0.Q0(this.c0);
        }
    }
}
