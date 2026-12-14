package defpackage;

/* JADX INFO: renamed from: eH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3854eH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ J22 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ ZA2 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ InterfaceC1967Sx1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3854eH(J22 j22, boolean z, boolean z2, JN jn, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, float f, C2175Ux1 c2175Ux1) {
        super(2);
        this.P = j22;
        this.Q = z;
        this.R = z2;
        this.S = jn;
        this.T = za2;
        this.U = interfaceC0555Fi0;
        this.V = interfaceC0555Fi1;
        this.W = f;
        this.X = c2175Ux1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j;
        long j2;
        long j3;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            J22 j22 = this.P;
            boolean z = this.Q;
            boolean z2 = this.R;
            if (z) {
                j = !z2 ? j22.b : j22.k;
            } else {
                j = j22.f;
            }
            if (z) {
                j2 = !z2 ? j22.c : j22.l;
            } else {
                j2 = j22.g;
            }
            long j4 = j2;
            if (z) {
                j3 = !z2 ? j22.d : j22.m;
            } else {
                j3 = j22.h;
            }
            AbstractC4390gH.c((JN) this.S, this.T, j, this.U, this.V, j4, j3, this.W, (C2175Ux1) this.X, c7639sQ, 0);
        }
        return UG2.a;
    }
}
