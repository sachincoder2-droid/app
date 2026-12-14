package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZL0 extends AbstractC2902ai1 implements InterfaceC9247yQ, InterfaceC7202qm0, InterfaceC4458gY {
    public C0006Ab b0;
    public C3875eM0 c0;
    public C4901iA2 d0;
    public final C9126xy1 e0 = T03.h(null, H53.Y);

    public ZL0(C0006Ab c0006Ab, C3875eM0 c3875eM0, C4901iA2 c4901iA2) {
        this.b0 = c0006Ab;
        this.c0 = c3875eM0;
        this.d0 = c4901iA2;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        C0006Ab c0006Ab = this.b0;
        if (c0006Ab.a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
        }
        c0006Ab.a = this;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.b0.k(this);
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        this.e0.setValue(abstractC0472En1);
    }
}
