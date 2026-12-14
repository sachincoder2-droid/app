package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QU0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ Double T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QU0(List list, boolean z, InterfaceC3170bi1 interfaceC3170bi1, Double d, Integer num, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = list;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.T = d;
        this.U = num;
        this.V = interfaceC0139Bi0;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = this.S;
                Double d = this.T;
                AbstractC7864tF0.a(this.Q, this.R, interfaceC3170bi1, d, this.U, this.V, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                InterfaceC3170bi1 interfaceC3170bi2 = this.S;
                Double d2 = this.T;
                AbstractC7864tF0.a(this.Q, this.R, interfaceC3170bi2, d2, this.U, this.V, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
