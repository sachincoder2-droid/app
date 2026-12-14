package defpackage;

/* JADX INFO: renamed from: et1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4017et1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4017et1(int i, int i2, InterfaceC3170bi1 interfaceC3170bi1, int i3, int i4, int i5) {
        super(2);
        this.P = i5;
        this.Q = i;
        this.R = i2;
        this.S = interfaceC3170bi1;
        this.T = i3;
        this.U = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                int i = this.R;
                InterfaceC3170bi1 interfaceC3170bi1 = this.S;
                AbstractC4624h83.l(this.Q, i, interfaceC3170bi1, (C7639sQ) obj, iE, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                int i2 = this.R;
                InterfaceC3170bi1 interfaceC3170bi2 = this.S;
                AbstractC4624h83.l(this.Q, i2, interfaceC3170bi2, (C7639sQ) obj, iE2, this.U);
                break;
        }
        return UG2.a;
    }
}
