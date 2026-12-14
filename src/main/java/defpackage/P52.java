package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P52 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ EnumC4567gx S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P52(String str, InterfaceC3170bi1 interfaceC3170bi1, EnumC4567gx enumC4567gx, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = enumC4567gx;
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
                EnumC4567gx enumC4567gx = this.S;
                AbstractC2904ai3.a(this.Q, interfaceC3170bi1, enumC4567gx, (C7639sQ) obj, iE, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi2 = this.R;
                EnumC4567gx enumC4567gx2 = this.S;
                AbstractC2904ai3.a(this.Q, interfaceC3170bi2, enumC4567gx2, (C7639sQ) obj, iE2, this.U);
                break;
        }
        return UG2.a;
    }
}
