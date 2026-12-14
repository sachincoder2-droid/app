package defpackage;

/* JADX INFO: renamed from: Wo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2346Wo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2346Wo0(String str, InterfaceC3170bi1 interfaceC3170bi1, boolean z, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = this.R;
                boolean z = this.S;
                AbstractC9564zb3.d(this.Q, interfaceC3170bi1, z, (C7639sQ) obj, iE, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi2 = this.R;
                boolean z2 = this.S;
                AbstractC9564zb3.d(this.Q, interfaceC3170bi2, z2, (C7639sQ) obj, iE2, this.U);
                break;
        }
        return UG2.a;
    }
}
