package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CZ0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ C3454cm1 T;
    public final /* synthetic */ C5398k30 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CZ0(boolean z, String str, long j, WU wu, C3454cm1 c3454cm1, C5398k30 c5398k30) {
        super(2);
        this.P = z;
        this.Q = str;
        this.R = j;
        this.S = wu;
        this.T = c3454cm1;
        this.U = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (this.P) {
            C3454cm1 c3454cm1 = this.T;
            C5398k30 c5398k30 = this.U;
            WU wu = this.S;
            String str = this.Q;
            AbstractC8746wY2.e(str, this.R, new BZ0(wu, str, c3454cm1, c5398k30, 0), c7639sQ, 0);
        }
        return UG2.a;
    }
}
