package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class R91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R91(Object obj, long j, Serializable serializable, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, int i, int i2) {
        super(2);
        this.P = i2;
        this.U = obj;
        this.Q = j;
        this.S = serializable;
        this.R = interfaceC0035Ai0;
        this.V = interfaceC0035Ai1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                C7081qK0 c7081qK0 = (C7081qK0) ((InterfaceC0139Bi0) this.S);
                AbstractC9137y03.d((J91) this.U, this.Q, c7081qK0, this.R, (InterfaceC0035Ai0) this.V, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
                AbstractC9137y03.b((String) this.U, (String) this.V, this.Q, interfaceC0035Ai0, interfaceC0139Bi0, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                C7038q92 c7038q92 = (C7038q92) this.R;
                C1591Ph1 c1591Ph1 = (C1591Ph1) ((InterfaceC0035Ai0) this.V);
                AbstractC7534s13.e((CL1) this.U, this.Q, (String) this.S, c7038q92, c1591Ph1, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.T | 1);
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) this.V;
                Qg3.d((C3952ee1) this.U, this.Q, (String) this.S, interfaceC0035Ai1, interfaceC0035Ai2, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R91(String str, String str2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(2);
        this.P = 1;
        this.U = str;
        this.V = str2;
        this.Q = j;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC0139Bi0;
        this.T = i;
    }
}
