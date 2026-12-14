package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U60 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U60(int i, int i2, long j, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.P = i2;
        this.Q = j;
        this.R = interfaceC0035Ai0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                I63.a(this.Q, (DV0) this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                int iE = Gf3.e(this.S | 1);
                AbstractC8331v01.e(this.Q, (C5533kZ0) this.R, c7639sQ, iE);
                break;
            case 2:
                Qg3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                Qg3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                Qg3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                Qg3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
