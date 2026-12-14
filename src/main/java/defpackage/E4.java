package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class E4 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E4(Object obj, Serializable serializable, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.U = obj;
        this.V = serializable;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC0139Bi0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                boolean z = this.Q;
                G3 g3 = (G3) this.S;
                L83.l((String) this.U, (String) this.V, z, this.R, g3, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                boolean z2 = this.Q;
                C5806la1 c5806la1 = (C5806la1) ((InterfaceC0035Ai0) this.V);
                AbstractC5312ji3.g((S72) this.U, c5806la1, z2, this.R, this.S, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
