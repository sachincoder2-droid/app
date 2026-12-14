package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC4380gE1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E1(int i, int i2, AbstractC4380gE1 abstractC4380gE1) {
        super(1);
        this.P = i2;
        this.Q = abstractC4380gE1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, -this.R, 0);
                break;
            default:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, -this.R);
                break;
        }
        return UG2.a;
    }
}
