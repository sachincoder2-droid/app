package defpackage;

/* JADX INFO: renamed from: Ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1769Ra extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1769Ra(InterfaceC3170bi1 interfaceC3170bi1, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = interfaceC3170bi1;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC1977Ta.b(this.Q, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
            default:
                AbstractC8331v01.h(this.Q, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
        }
        return UG2.a;
    }
}
