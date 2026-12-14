package defpackage;

/* JADX INFO: renamed from: Qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1665Qa extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1665Qa(long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        super(2);
        this.P = 2;
        this.Q = j;
        this.S = interfaceC0139Bi0;
        this.T = interfaceC0555Fi0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                long j = this.Q;
                AbstractC1977Ta.a((InterfaceC2455Xp1) this.S, (InterfaceC3170bi1) this.T, j, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                long j2 = this.Q;
                AbstractC4738ha3.a(this.S, (EnumC8377v92) this.T, j2, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.T;
                AbstractC2670Zr0.b(this.Q, interfaceC0139Bi0, interfaceC0555Fi0, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1665Qa(Object obj, Object obj2, long j, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.T = obj2;
        this.Q = j;
        this.R = i;
    }
}
