package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BG(int i, int i2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(2);
        this.P = i2;
        this.Q = interfaceC0139Bi0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Bb3.d(null, 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(-601075161, c7639sQ, new AG((A1) this.Q, this.R)), c7639sQ, 14155776, 63);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                A73.b(this.Q, (C7639sQ) obj, iE);
                break;
        }
        return UG2.a;
    }
}
