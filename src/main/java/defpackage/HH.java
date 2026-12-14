package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HH extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HH(String str, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, InterfaceC0555Fi0 interfaceC0555Fi4, InterfaceC0555Fi0 interfaceC0555Fi5, InterfaceC0555Fi0 interfaceC0555Fi6, boolean z, boolean z2) {
        super(3);
        this.P = str;
        this.Q = interfaceC0555Fi0;
        this.R = interfaceC0555Fi1;
        this.S = interfaceC0555Fi2;
        this.T = interfaceC0555Fi3;
        this.U = interfaceC0555Fi4;
        this.V = interfaceC0555Fi5;
        this.W = interfaceC0555Fi6;
        this.X = z;
        this.Y = z2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.i(interfaceC0555Fi0) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i = (iIntValue << 3) & 112;
            IH.j(this.P.length() == 0, interfaceC0555Fi0, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, c7639sQ, i, 0);
        }
        return UG2.a;
    }
}
