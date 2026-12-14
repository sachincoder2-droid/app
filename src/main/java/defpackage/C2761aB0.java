package defpackage;

/* JADX INFO: renamed from: aB0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2761aB0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ AbstractC4380gE1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2761aB0(int i, int i2, AbstractC4380gE1 abstractC4380gE1) {
        super(1);
        this.P = 1;
        this.Q = i;
        this.R = abstractC4380gE1;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.R, this.Q, this.S);
                break;
            case 1:
                AbstractC4380gE1 abstractC4380gE1 = this.R;
                AbstractC4112fE1.d((AbstractC4112fE1) obj, abstractC4380gE1, AbstractC7404rY0.l((this.Q - abstractC4380gE1.O) / 2.0f), AbstractC7404rY0.l((this.S - abstractC4380gE1.P) / 2.0f));
                break;
            case 2:
                AbstractC4112fE1.g((AbstractC4112fE1) obj, this.R, this.Q, this.S);
                break;
            default:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.R, -this.Q, -this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2761aB0(AbstractC4380gE1 abstractC4380gE1, int i, int i2, int i3) {
        super(1);
        this.P = i3;
        this.R = abstractC4380gE1;
        this.Q = i;
        this.S = i2;
    }
}
