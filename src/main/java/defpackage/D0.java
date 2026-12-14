package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ List X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(String str, DV0 dv0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, String str3, String str4, List list, String str5, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = dv0;
        this.S = str2;
        this.T = interfaceC0035Ai0;
        this.U = interfaceC0035Ai1;
        this.V = str3;
        this.W = str4;
        this.X = list;
        this.Y = str5;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Z | 1);
                String str = this.W;
                DV0 dv0 = (DV0) this.R;
                Y73.a(this.Q, dv0, this.S, this.T, this.U, this.V, str, this.X, this.Y, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.Z | 1);
                String str2 = this.W;
                DV0 dv1 = (DV0) this.R;
                Y73.a(this.Q, dv1, this.S, this.T, this.U, this.V, str2, this.X, this.Y, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
