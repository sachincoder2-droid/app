package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC7451ri T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T91(InterfaceC3170bi1 interfaceC3170bi1, boolean z, float f, float f2, InterfaceC7451ri interfaceC7451ri, JN jn, int i, int i2) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = z;
        this.R = f;
        this.S = f2;
        this.T = interfaceC7451ri;
        this.U = jn;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        int i = this.W;
        JN jn = (JN) this.U;
        A03.i(this.P, this.Q, this.R, this.S, this.T, jn, (C7639sQ) obj, iE, i);
        return UG2.a;
    }
}
