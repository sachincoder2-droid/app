package defpackage;

/* JADX INFO: renamed from: wo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8817wo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC3170bi1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC0347Di0 Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8817wo0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC7451ri interfaceC7451ri, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, int i, int i2) {
        super(2);
        this.Q = str;
        this.U = interfaceC0035Ai0;
        this.R = str2;
        this.V = interfaceC3170bi1;
        this.S = z;
        this.X = interfaceC7451ri;
        this.Y = interfaceC0555Fi0;
        this.Z = jn;
        this.T = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                int i = this.W;
                JN jn = (JN) ((InterfaceC0659Gi0) this.Z);
                AbstractC7956tb3.f(this.Q, this.U, this.R, this.V, this.S, (InterfaceC7451ri) this.X, (InterfaceC0555Fi0) this.Y, jn, (C7639sQ) obj, iE, i);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                TZ0 tz0 = (TZ0) this.U;
                AbstractC8492vb3.k(this.Q, this.R, this.S, this.T, tz0, this.V, interfaceC0035Ai0, (InterfaceC0035Ai0) this.Y, (String) this.Z, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8817wo0(String str, String str2, boolean z, int i, TZ0 tz0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, String str3, int i2) {
        super(2);
        this.Q = str;
        this.R = str2;
        this.S = z;
        this.T = i;
        this.U = tz0;
        this.V = interfaceC3170bi1;
        this.X = interfaceC0035Ai0;
        this.Y = interfaceC0035Ai1;
        this.Z = str3;
        this.W = i2;
    }
}
