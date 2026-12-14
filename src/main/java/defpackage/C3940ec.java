package defpackage;

/* JADX INFO: renamed from: ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3940ec extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC4380gE1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3940ec(AbstractC4380gE1 abstractC4380gE1, int i) {
        super(1);
        this.P = i;
        this.Q = abstractC4380gE1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 1:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 2:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 3:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 4:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 5:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 6:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 7:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                EnumC8144uI0 enumC8144uI0B = abstractC4112fE1.b();
                EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
                AbstractC4380gE1 abstractC4380gE1 = this.Q;
                if (enumC8144uI0B == enumC8144uI0 || abstractC4112fE1.c() == 0) {
                    AbstractC4112fE1.a(abstractC4112fE1, abstractC4380gE1);
                    abstractC4380gE1.p0(WB0.c(0L, abstractC4380gE1.S), 0.0f, null);
                } else {
                    int i = (int) 0;
                    long jA = Kf3.a((abstractC4112fE1.c() - abstractC4380gE1.O) - i, i);
                    AbstractC4112fE1.a(abstractC4112fE1, abstractC4380gE1);
                    abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, null);
                }
                break;
            case 8:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 9:
                AbstractC4112fE1.g((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 10:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 11:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case 12:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            case TYPE_UINT32_VALUE:
                AbstractC4112fE1.d((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
            default:
                AbstractC4112fE1.f((AbstractC4112fE1) obj, this.Q, 0, 0);
                break;
        }
        return UG2.a;
    }
}
