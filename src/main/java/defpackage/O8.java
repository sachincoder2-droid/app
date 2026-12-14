package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class O8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O8(JN jn, int i) {
        super(2);
        this.P = 0;
        float f = U8.c;
        float f2 = U8.d;
        this.Q = jn;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                U8.b((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                AbstractC7959tc1.a((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 2:
                AbstractC7865tF1.a((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                Ca3.c((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O8(JN jn, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = jn;
        this.R = i;
    }
}
