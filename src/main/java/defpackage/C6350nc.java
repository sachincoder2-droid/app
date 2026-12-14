package defpackage;

/* JADX INFO: renamed from: nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6350nc extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2455Xp1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ EnumC6050mU1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC3170bi1 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6350nc(InterfaceC2455Xp1 interfaceC2455Xp1, boolean z, EnumC6050mU1 enumC6050mU1, boolean z2, long j, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = interfaceC2455Xp1;
        this.Q = z;
        this.R = enumC6050mU1;
        this.S = z2;
        this.T = j;
        this.U = interfaceC3170bi1;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        EnumC6050mU1 enumC6050mU1 = this.R;
        boolean z = this.S;
        AbstractC7951ta3.b(this.P, this.Q, enumC6050mU1, z, this.T, this.U, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
