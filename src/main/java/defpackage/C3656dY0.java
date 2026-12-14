package defpackage;

/* JADX INFO: renamed from: dY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3656dY0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FW1 Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3656dY0(FW1 fw1, C5730lH1 c5730lH1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = fw1;
        this.R = c5730lH1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC4191fY0.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                AbstractC4191fY0.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC4191fY0.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
