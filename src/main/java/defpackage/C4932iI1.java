package defpackage;

/* JADX INFO: renamed from: iI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4932iI1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3315cG Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4932iI1(C3315cG c3315cG, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c3315cG;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6086mc3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                AbstractC6086mc3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
