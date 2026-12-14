package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GW2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ HW2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ AbstractC4380gE1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC3145bd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GW2(HW2 hw2, int i, AbstractC4380gE1 abstractC4380gE1, int i2, InterfaceC3145bd1 interfaceC3145bd1) {
        super(1);
        this.P = hw2;
        this.Q = i;
        this.R = abstractC4380gE1;
        this.S = i2;
        this.T = interfaceC3145bd1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.P.d0;
        AbstractC4380gE1 abstractC4380gE1 = this.R;
        AbstractC4112fE1.e((AbstractC4112fE1) obj, abstractC4380gE1, ((WB0) interfaceC0555Fi0.j(new C3568dC0(Mf3.a(this.Q - abstractC4380gE1.O, this.S - abstractC4380gE1.P)), this.T.getLayoutDirection())).a);
        return UG2.a;
    }
}
