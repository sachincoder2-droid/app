package defpackage;

/* JADX INFO: renamed from: cH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3319cH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0555Fi0 P;
    public final /* synthetic */ ZA2 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ float W;
    public final /* synthetic */ InterfaceC1967Sx1 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3319cH(JN jn, ZA2 za2, long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, long j2, long j3, float f, C2175Ux1 c2175Ux1, int i) {
        super(2);
        this.P = jn;
        this.Q = za2;
        this.R = j;
        this.S = interfaceC0555Fi0;
        this.T = interfaceC0555Fi1;
        this.U = j2;
        this.V = j3;
        this.W = f;
        this.X = c2175Ux1;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        JN jn = (JN) this.P;
        C2175Ux1 c2175Ux1 = (C2175Ux1) this.X;
        AbstractC4390gH.c(jn, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, c2175Ux1, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
