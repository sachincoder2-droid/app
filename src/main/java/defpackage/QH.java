package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QH(int i, int i2, String str, boolean z) {
        super(2);
        this.P = i2;
        this.Q = str;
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
                ZH.a(Gf3.e(this.S | 1), c7639sQ, this.Q, this.R);
                break;
            case 1:
                ZH.f(Gf3.e(this.S | 1), c7639sQ, this.Q, this.R);
                break;
            default:
                Ve3.d(Gf3.e(this.S | 1), c7639sQ, this.Q, this.R);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QH(String str, int i, boolean z) {
        super(2);
        this.P = 2;
        this.R = z;
        this.Q = str;
        this.S = i;
    }
}
