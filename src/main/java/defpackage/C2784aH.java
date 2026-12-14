package defpackage;

/* JADX INFO: renamed from: aH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2784aH extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ AbstractC4380gE1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ AbstractC4380gE1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ AbstractC4380gE1 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2784aH(AbstractC4380gE1 abstractC4380gE1, int i, int i2, AbstractC4380gE1 abstractC4380gE2, int i3, AbstractC4380gE1 abstractC4380gE3, int i4) {
        super(1);
        this.P = abstractC4380gE1;
        this.Q = i;
        this.R = i2;
        this.S = abstractC4380gE2;
        this.T = i3;
        this.U = abstractC4380gE3;
        this.V = i4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        int i = this.R;
        AbstractC4380gE1 abstractC4380gE1 = this.P;
        if (abstractC4380gE1 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, 0, Math.round((1 + 0.0f) * ((i - this.Q) / 2.0f)));
        }
        AbstractC4380gE1 abstractC4380gE2 = this.S;
        int i2 = this.T;
        AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE2, i2, 0);
        AbstractC4380gE1 abstractC4380gE3 = this.U;
        if (abstractC4380gE3 != null) {
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE3, i2 + abstractC4380gE2.O, Math.round((1 + 0.0f) * ((i - this.V) / 2.0f)));
        }
        return UG2.a;
    }
}
