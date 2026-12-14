package defpackage;

/* JADX INFO: renamed from: Ev1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0504Ev1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0504Ev1(int i, HH0 hh0, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = i;
        this.R = (InterfaceC0139Bi0) hh0;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                AbstractC1128Kv1.a(this.Q, (G3) this.R, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.S | 1);
                AbstractC1128Kv1.d(this.Q, (G3) this.R, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
