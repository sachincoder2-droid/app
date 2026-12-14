package defpackage;

/* JADX INFO: renamed from: ki0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5577ki0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0347Di0 U;
    public final /* synthetic */ InterfaceC0347Di0 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC0347Di0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5577ki0(int i, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, UU2 uu2, InterfaceC0555Fi0 interfaceC0555Fi3, int i2) {
        super(2);
        this.Q = i;
        this.S = interfaceC0555Fi0;
        this.T = jn;
        this.U = interfaceC0555Fi1;
        this.V = interfaceC0555Fi2;
        this.W = uu2;
        this.X = interfaceC0555Fi3;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.W;
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.X;
                V93.c((C3971ei0) this.S, this.Q, (ED0) this.T, (InterfaceC0035Ai0) this.U, (InterfaceC0035Ai0) this.V, interfaceC0035Ai0, interfaceC0035Ai1, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.V;
                JN jn = (JN) ((InterfaceC0659Gi0) this.T);
                AbstractC4996iY1.b(this.Q, (InterfaceC0555Fi0) this.S, jn, (InterfaceC0555Fi0) this.U, interfaceC0555Fi0, (UU2) this.W, (InterfaceC0555Fi0) this.X, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5577ki0(C3971ei0 c3971ei0, int i, ED0 ed0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, int i2) {
        super(2);
        this.S = c3971ei0;
        this.Q = i;
        this.T = ed0;
        this.U = interfaceC0035Ai0;
        this.V = interfaceC0035Ai1;
        this.W = interfaceC0035Ai2;
        this.X = interfaceC0035Ai3;
        this.R = i2;
    }
}
