package defpackage;

/* JADX INFO: renamed from: fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4213fd extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ AbstractC4380gE1[] P;
    public final /* synthetic */ C4481gd Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4213fd(AbstractC4380gE1[] abstractC4380gE1Arr, C4481gd c4481gd, int i, int i2) {
        super(1);
        this.P = abstractC4380gE1Arr;
        this.Q = c4481gd;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
        for (AbstractC4380gE1 abstractC4380gE1 : this.P) {
            if (abstractC4380gE1 != null) {
                long jA = this.Q.a.b.a(Mf3.a(abstractC4380gE1.O, abstractC4380gE1.P), Mf3.a(this.R, this.S), EnumC8144uI0.O);
                AbstractC4112fE1.d(abstractC4112fE1, abstractC4380gE1, (int) (jA >> 32), (int) (jA & 4294967295L));
            }
        }
        return UG2.a;
    }
}
