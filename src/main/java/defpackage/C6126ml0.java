package defpackage;

/* JADX INFO: renamed from: ml0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6126ml0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ OE1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6126ml0(OE1 oe1, boolean z, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = oe1;
        this.R = z;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6394nl0.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC6394nl0.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
