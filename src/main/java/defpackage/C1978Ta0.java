package defpackage;

/* JADX INFO: renamed from: Ta0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1978Ta0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1978Ta0(BZ0 bz0, TZ0 tz0, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = 3;
        this.S = bz0;
        this.Q = tz0;
        this.R = interfaceC0035Ai0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                F73.b((KZ0) this.Q, (XZ0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            case 1:
                F73.b((KZ0) this.Q, (XZ0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            case 2:
                F73.b((KZ0) this.Q, (XZ0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            default:
                V93.a((BZ0) this.S, (TZ0) this.Q, this.R, c7639sQ, Gf3.e(this.T | 1));
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1978Ta0(KZ0 kz0, XZ0 xz0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = kz0;
        this.R = xz0;
        this.S = interfaceC0139Bi0;
        this.T = i;
    }
}
