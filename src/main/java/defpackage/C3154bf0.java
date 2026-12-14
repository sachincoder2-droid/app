package defpackage;

/* JADX INFO: renamed from: bf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3154bf0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ InterfaceC6916pi Q;
    public final /* synthetic */ InterfaceC7451ri R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C5294jf0 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3154bf0(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC6916pi interfaceC6916pi, InterfaceC7451ri interfaceC7451ri, int i, int i2, C5294jf0 c5294jf0, JN jn, int i3, int i4) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = interfaceC6916pi;
        this.R = interfaceC7451ri;
        this.S = i;
        this.T = i2;
        this.U = c5294jf0;
        this.V = jn;
        this.W = i3;
        this.X = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        int i = this.X;
        JN jn = (JN) this.V;
        AbstractC3956ef0.a(this.P, this.Q, this.R, this.S, this.T, this.U, jn, (C7639sQ) obj, iE, i);
        return UG2.a;
    }
}
