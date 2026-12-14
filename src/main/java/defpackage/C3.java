package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3(int i, int i2, boolean z) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                L83.a(Gf3.e(this.R | 1), c7639sQ, this.Q);
                break;
            case 1:
                ZH.e(Gf3.e(this.R | 1), c7639sQ, this.Q);
                break;
            case 2:
                AbstractC3538d53.d(Gf3.e(this.R | 1), c7639sQ, this.Q);
                break;
            default:
                AbstractC8462vU2.b(Gf3.e(this.R | 1), c7639sQ, this.Q);
                break;
        }
        return UG2.a;
    }
}
