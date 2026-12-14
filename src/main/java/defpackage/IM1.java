package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IM1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ ZA2 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IM1(long j, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = j;
        this.R = za2;
        this.S = interfaceC0555Fi0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                ZA2 za2 = this.R;
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.S;
                AbstractC4227ff3.a(this.Q, za2, interfaceC0555Fi0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                ZA2 za3 = this.R;
                InterfaceC0555Fi0 interfaceC0555Fi1 = this.S;
                AbstractC2184Uz2.b(this.Q, za3, interfaceC0555Fi1, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
