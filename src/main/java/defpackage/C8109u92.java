package defpackage;

/* JADX INFO: renamed from: u92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8109u92 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ S72 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8109u92(S72 s72, boolean z, boolean z2, C1591Ph1 c1591Ph1, int i, int i2) {
        super(3);
        this.P = s72;
        this.Q = z;
        this.R = z2;
        this.S = c1591Ph1;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Z82 z82 = (Z82) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(z82) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            JN jnM = ZF2.m(-354006802, c7639sQ, new C7841t92(this.T, this.U, this.R));
            int iOrdinal = z82.ordinal();
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
            if (iOrdinal != 0) {
                boolean z = this.Q;
                if (iOrdinal == 1) {
                    c7639sQ.b0(-1153456276);
                    AbstractC5312ji3.p(z, jnM, (C1591Ph1) interfaceC0035Ai0, c7639sQ, 48);
                    c7639sQ.r(false);
                } else if (iOrdinal != 2) {
                    c7639sQ.b0(-1397216962);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1153452635);
                    AbstractC5312ji3.i(z, jnM, (C1591Ph1) interfaceC0035Ai0, c7639sQ, 48);
                    c7639sQ.r(false);
                }
            } else {
                c7639sQ.b0(-1153461169);
                C1591Ph1 c1591Ph1 = (C1591Ph1) interfaceC0035Ai0;
                AbstractC5312ji3.n(this.P, this.Q, this.R, jnM, c1591Ph1, c1591Ph1, c7639sQ, 3080);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }
}
