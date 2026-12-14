package defpackage;

/* JADX INFO: renamed from: Za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2601Za extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2601Za(InterfaceC3170bi1 interfaceC3170bi1, JN jn, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = interfaceC3170bi1;
        this.R = jn;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                Z93.c(this.Q, (JN) this.R, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.S | 1);
                Jh3.b(this.Q, (JN) this.R, c7639sQ, iE2);
                break;
            default:
                int iE3 = Gf3.e(this.S | 1);
                AbstractC0762Hi.c(this.Q, (JN) this.R, c7639sQ, iE3);
                break;
        }
        return UG2.a;
    }
}
