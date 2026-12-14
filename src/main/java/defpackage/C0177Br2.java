package defpackage;

/* JADX INFO: renamed from: Br2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0177Br2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ AbstractC4380gE1 P;
    public final /* synthetic */ AbstractC4380gE1 Q;
    public final /* synthetic */ InterfaceC3145bd1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ Integer V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0177Br2(AbstractC4380gE1 abstractC4380gE1, AbstractC4380gE1 abstractC4380gE2, InterfaceC3145bd1 interfaceC3145bd1, int i, int i2, Integer num, Integer num2) {
        super(1);
        this.P = abstractC4380gE1;
        this.Q = abstractC4380gE2;
        this.R = interfaceC3145bd1;
        this.S = i;
        this.T = i2;
        this.U = num;
        this.V = num2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        AbstractC4380gE1 abstractC4380gE1 = this.Q;
        int i = this.T;
        AbstractC4380gE1 abstractC4380gE2 = this.P;
        if (abstractC4380gE2 != null && abstractC4380gE1 != null) {
            int iIntValue = this.U.intValue();
            int iIntValue2 = this.V.intValue();
            float f = iIntValue == iIntValue2 ? AbstractC0385Dr2.d : AbstractC0385Dr2.e;
            InterfaceC3145bd1 interfaceC3145bd1 = this.R;
            int iV = interfaceC3145bd1.V(AbstractC2802aL1.a) + interfaceC3145bd1.V(f);
            int iK = (interfaceC3145bd1.K(AbstractC0385Dr2.f) + abstractC4380gE1.P) - iIntValue;
            int i2 = abstractC4380gE2.O;
            int i3 = this.S;
            int i4 = (i - iIntValue2) - iV;
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE2, (i3 - i2) / 2, i4);
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, (i3 - abstractC4380gE1.O) / 2, i4 - iK);
        } else if (abstractC4380gE2 != null) {
            float f2 = AbstractC0385Dr2.a;
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE2, 0, (i - abstractC4380gE2.P) / 2);
        } else if (abstractC4380gE1 != null) {
            float f3 = AbstractC0385Dr2.a;
            AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, 0, (i - abstractC4380gE1.P) / 2);
        }
        return UG2.a;
    }
}
