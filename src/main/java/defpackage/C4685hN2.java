package defpackage;

/* JADX INFO: renamed from: hN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4685hN2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ SE1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4685hN2(SE1 se1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = se1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6827pN2.m(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                AbstractC6827pN2.m(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
