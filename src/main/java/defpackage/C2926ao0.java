package defpackage;

/* JADX INFO: renamed from: ao0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2926ao0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2926ao0(Object obj, float f, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = obj;
        this.R = f;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6885pb3.a((InterfaceC3170bi1) this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                AbstractC6885pb3.b((InterfaceC3170bi1) this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 2:
                AbstractC6885pb3.e((InterfaceC3170bi1) this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                AbstractC6885pb3.g((InterfaceC3170bi1) this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                S32.b((C4335g42) this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
