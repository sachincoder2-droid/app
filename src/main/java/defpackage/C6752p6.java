package defpackage;

/* JADX INFO: renamed from: p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6752p6 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ S72 Q;
    public final /* synthetic */ C5412k6 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6752p6(S72 s72, C5412k6 c5412k6, int i, HH0 hh0, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = s72;
        this.R = c5412k6;
        this.S = i;
        this.T = (InterfaceC0035Ai0) hh0;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                C5412k6 c5412k6 = this.R;
                KF0 kf0 = (KF0) this.T;
                Y83.a(this.Q, c5412k6, this.S, kf0, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                C5412k6 c5412k7 = this.R;
                KF0 kf1 = (KF0) this.T;
                G93.a(this.Q, c5412k7, this.S, kf1, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.U | 1);
                int i = this.S;
                KF0 kf2 = (KF0) this.T;
                Ve3.a(this.Q, this.R, i, kf2, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }
}
