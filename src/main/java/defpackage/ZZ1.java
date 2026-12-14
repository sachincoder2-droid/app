package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZZ1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3773dz1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZZ1(C3773dz1 c3773dz1, float f, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = c3773dz1;
        this.Q = f;
        this.R = interfaceC3170bi1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.R;
        AbstractC7718sh3.e(this.P, this.Q, interfaceC3170bi1, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
