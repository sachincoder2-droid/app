package defpackage;

/* JADX INFO: renamed from: mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6082mc extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ JL2 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ InterfaceC2455Xp1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6082mc(JL2 jl2, long j, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC2455Xp1 interfaceC2455Xp1) {
        super(2);
        this.P = jl2;
        this.Q = j;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.T = interfaceC2455Xp1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4242fi3.a(CQ.q.a(this.P), ZF2.m(-1426434671, c7639sQ, new C5814lc(this.Q, this.R, this.S, this.T)), c7639sQ, 56);
        }
        return UG2.a;
    }
}
