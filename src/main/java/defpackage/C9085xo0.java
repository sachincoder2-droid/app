package defpackage;

/* JADX INFO: renamed from: xo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9085xo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9085xo0(String str, InterfaceC3170bi1 interfaceC3170bi1, long j, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                long j = this.S;
                AbstractC7956tb3.g(this.Q, this.R, j, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                long j2 = this.S;
                AbstractC1618Po0.h(this.Q, this.R, j2, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
