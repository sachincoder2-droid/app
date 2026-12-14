package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC0347Di0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G91(C6986pz0 c6986pz0, String str, InterfaceC3170bi1 interfaceC3170bi1, String str2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.V = c6986pz0;
        this.R = str;
        this.S = interfaceC3170bi1;
        this.W = str2;
        this.Q = j;
        this.X = interfaceC0035Ai0;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                long j = this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                AbstractC8333v03.a((C6986pz0) this.V, this.R, (InterfaceC3170bi1) this.S, (String) this.W, j, interfaceC0035Ai0, (C7639sQ) obj, iE, this.U);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.S;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.X;
                AbstractC3156bf2.a((C4499gg2) this.V, (C7739sm2) this.W, this.Q, this.R, interfaceC3170bi1, interfaceC0139Bi0, (C7639sQ) obj, iE2, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                long j2 = this.Q;
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.X;
                AbstractC9647zu2.e((C6986pz0) this.V, this.R, (String) this.W, (Float) this.S, j2, interfaceC0659Gi0, (C7639sQ) obj, iE3, this.U);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G91(C6986pz0 c6986pz0, String str, String str2, Float f, long j, InterfaceC0659Gi0 interfaceC0659Gi0, int i, int i2) {
        super(2);
        this.V = c6986pz0;
        this.R = str;
        this.W = str2;
        this.S = f;
        this.Q = j;
        this.X = interfaceC0659Gi0;
        this.T = i;
        this.U = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G91(C4499gg2 c4499gg2, C7739sm2 c7739sm2, long j, String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.V = c4499gg2;
        this.W = c7739sm2;
        this.Q = j;
        this.R = str;
        this.S = interfaceC3170bi1;
        this.X = interfaceC0139Bi0;
        this.T = i;
        this.U = i2;
    }
}
