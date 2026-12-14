package defpackage;

/* JADX INFO: renamed from: lB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5704lB extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5704lB(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, String str2) {
        super(2);
        this.P = str;
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = str2;
        this.U = z2;
        this.V = i3;
        this.W = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        String str = this.T;
        boolean z = this.U;
        AbstractC8785wg3.a(this.P, this.Q, this.R, this.S, str, z, (C7639sQ) obj, iE, this.W);
        return UG2.a;
    }
}
