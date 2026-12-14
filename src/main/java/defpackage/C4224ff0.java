package defpackage;

/* JADX INFO: renamed from: ff0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4224ff0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4492gf0 Q;
    public final /* synthetic */ C5027if0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4224ff0(C4492gf0 c4492gf0, C5027if0 c5027if0, int i) {
        super(1);
        this.P = i;
        this.Q = c4492gf0;
        this.R = c5027if0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int iM0;
        int iK0;
        int iM1;
        int iK1;
        switch (this.P) {
            case 0:
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) obj;
                if (abstractC4380gE1 != null) {
                    this.R.getClass();
                    iM0 = abstractC4380gE1.m0();
                    iK0 = abstractC4380gE1.k0();
                } else {
                    iM0 = 0;
                    iK0 = 0;
                }
                SB0 sb0 = new SB0(SB0.a(iM0, iK0));
                C4492gf0 c4492gf0 = this.Q;
                c4492gf0.h = sb0;
                c4492gf0.e = abstractC4380gE1;
                break;
            default:
                AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) obj;
                if (abstractC4380gE2 != null) {
                    this.R.getClass();
                    iM1 = abstractC4380gE2.m0();
                    iK1 = abstractC4380gE2.k0();
                } else {
                    iM1 = 0;
                    iK1 = 0;
                }
                SB0 sb1 = new SB0(SB0.a(iM1, iK1));
                C4492gf0 c4492gf1 = this.Q;
                c4492gf1.i = sb1;
                c4492gf1.g = abstractC4380gE2;
                break;
        }
        return UG2.a;
    }
}
