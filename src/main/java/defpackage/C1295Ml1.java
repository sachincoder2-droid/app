package defpackage;

/* JADX INFO: renamed from: Ml1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1295Ml1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ HX1 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1295Ml1(JX1 jx1, JN jn, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = jx1;
        this.R = jn;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    F63.c((JX1) this.Q, (JN) this.R, c7639sQ, ((this.S >> 3) & 112) | 8);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                F63.c((JX1) this.Q, (JN) this.R, (C7639sQ) obj, iE);
                break;
        }
        return UG2.a;
    }
}
