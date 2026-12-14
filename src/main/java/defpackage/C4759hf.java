package defpackage;

/* JADX INFO: renamed from: hf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4759hf extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ C2485Xx Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ ZA2 V;
    public final /* synthetic */ InterfaceC7451ri W;
    public final /* synthetic */ InterfaceC6916pi X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;
    public final /* synthetic */ InterfaceC0555Fi0 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4759hf(InterfaceC3170bi1 interfaceC3170bi1, C2485Xx c2485Xx, long j, long j2, long j3, JN jn, ZA2 za2, C6648oi c6648oi, InterfaceC6916pi interfaceC6916pi, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn2, int i, int i2) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = c2485Xx;
        this.R = j;
        this.S = j2;
        this.T = j3;
        this.U = jn;
        this.V = za2;
        this.W = c6648oi;
        this.X = interfaceC6916pi;
        this.Y = interfaceC0555Fi0;
        this.Z = jn2;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.a0 | 1);
        int iE2 = Gf3.e(this.b0);
        JN jn = (JN) this.U;
        C6648oi c6648oi = (C6648oi) this.W;
        JN jn2 = (JN) this.Z;
        Cif.c(this.P, this.Q, this.R, this.S, this.T, jn, this.V, c6648oi, this.X, this.Y, jn2, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
