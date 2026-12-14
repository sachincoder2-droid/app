package defpackage;

/* JADX INFO: renamed from: Fo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0579Fo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0579Fo0(long j, Object obj, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = j;
        this.S = obj;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7956tb3.n(this.Q, (InterfaceC3170bi1) this.S, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                AbstractC6086mc3.a((C0390Dt) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 2:
                AbstractC2184Uz2.c(this.Q, (InterfaceC0555Fi0) this.S, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                int iE = Gf3.e(this.R | 1);
                OK2.a(this.Q, (C6742p4) ((InterfaceC0139Bi0) this.S), c7639sQ, iE);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0579Fo0(C0390Dt c0390Dt, long j, int i) {
        super(2);
        this.P = 1;
        this.S = c0390Dt;
        this.Q = j;
        this.R = i;
    }
}
