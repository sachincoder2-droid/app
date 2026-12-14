package defpackage;

/* JADX INFO: renamed from: w90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8643w90 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC0347Di0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8643w90(int i, boolean z, InterfaceC6289nN0 interfaceC6289nN0, C1 c1, I i2, int i3) {
        super(2);
        this.R = i;
        this.Q = z;
        this.T = interfaceC6289nN0;
        this.U = c1;
        this.V = i2;
        this.S = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                C1 c1 = (C1) ((InterfaceC0139Bi0) this.U);
                I i = (I) ((InterfaceC0139Bi0) this.V);
                M90.a(this.R, this.Q, (InterfaceC6289nN0) this.T, c1, i, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                int i2 = this.S;
                JN jn = (JN) ((InterfaceC0659Gi0) this.V);
                AbstractC9564zb3.e((InterfaceC3170bi1) this.T, this.Q, (InterfaceC7451ri) this.U, jn, (C7639sQ) obj, iE2, i2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.T;
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.V;
                MD1.f(this.Q, (InterfaceC0139Bi0) this.U, interfaceC0035Ai0, interfaceC0555Fi0, (C7639sQ) obj, iE3, this.S);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.S | 1);
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.U;
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.V;
                Y83.e((QO0) this.T, this.R, this.Q, interfaceC0139Bi0, interfaceC0035Ai1, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8643w90(QO0 qo0, int i, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, int i2) {
        super(2);
        this.T = qo0;
        this.R = i;
        this.Q = z;
        this.U = interfaceC0139Bi0;
        this.V = interfaceC0035Ai0;
        this.S = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8643w90(InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC7451ri interfaceC7451ri, JN jn, int i, int i2) {
        super(2);
        this.T = interfaceC3170bi1;
        this.Q = z;
        this.U = interfaceC7451ri;
        this.V = jn;
        this.R = i;
        this.S = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8643w90(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, int i, int i2) {
        super(2);
        this.Q = z;
        this.U = interfaceC0139Bi0;
        this.T = interfaceC0035Ai0;
        this.V = interfaceC0555Fi0;
        this.R = i;
        this.S = i2;
    }
}
