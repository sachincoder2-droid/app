package defpackage;

/* JADX INFO: renamed from: nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6375nh extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6375nh(boolean z, HH0 hh0, HH0 hh1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.R = (InterfaceC0035Ai0) hh0;
        this.S = (InterfaceC0035Ai0) hh1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.T | 1);
                AbstractC4207fb3.a(this.Q, (XZ0) this.R, (KZ0) this.S, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC4207fb3.a(this.Q, (XZ0) this.R, (KZ0) this.S, c7639sQ, iE2);
                break;
            case 2:
                int iE3 = Gf3.e(this.T | 1);
                AbstractC4207fb3.a(this.Q, (XZ0) this.R, (KZ0) this.S, c7639sQ, iE3);
                break;
            default:
                int iE4 = Gf3.e(this.T | 1);
                AbstractC3538d53.b(this.Q, (XZ0) this.R, (XZ0) this.S, c7639sQ, iE4);
                break;
        }
        return UG2.a;
    }
}
