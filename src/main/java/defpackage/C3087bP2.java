package defpackage;

/* JADX INFO: renamed from: bP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3087bP2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ S72 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3087bP2(S72 s72, boolean z, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = s72;
        this.R = z;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                Ff3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1), this.T);
                break;
            default:
                Ff3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1), this.T);
                break;
        }
        return UG2.a;
    }
}
