package defpackage;

/* JADX INFO: renamed from: p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6737p3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6737p3(InterfaceC0035Ai0 interfaceC0035Ai0, HH0 hh0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = interfaceC0035Ai0;
        this.R = (InterfaceC0139Bi0) hh0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                G83.b(this.Q, (C8878x22) this.R, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.S | 1);
                Xe3.a(this.Q, (C3842eE) this.R, c7639sQ, iE2);
                break;
            case 2:
                int iE3 = Gf3.e(this.S | 1);
                FL0.a(this.Q, (Q2) this.R, c7639sQ, iE3);
                break;
            default:
                int iE4 = Gf3.e(this.S | 1);
                AbstractC5257jX0.e(this.Q, (Q2) this.R, c7639sQ, iE4);
                break;
        }
        return UG2.a;
    }
}
