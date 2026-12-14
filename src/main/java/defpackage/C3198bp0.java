package defpackage;

/* JADX INFO: renamed from: bp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3198bp0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC1967Sx1 T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3198bp0(InterfaceC3170bi1 interfaceC3170bi1, float f, long j, C6685or c6685or, InterfaceC1967Sx1 interfaceC1967Sx1, InterfaceC7451ri interfaceC7451ri, W8 w8, JN jn, int i, int i2) {
        super(2);
        this.Q = interfaceC3170bi1;
        this.S = f;
        this.R = j;
        this.X = c6685or;
        this.T = interfaceC1967Sx1;
        this.Y = interfaceC7451ri;
        this.Z = w8;
        this.U = jn;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.V | 1);
                int i = this.W;
                JN jn = (JN) this.U;
                Bb3.d(this.Q, this.S, this.R, (C6685or) this.X, this.T, (InterfaceC7451ri) this.Y, (W8) this.Z, jn, (C7639sQ) obj, iE, i);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.V | 1);
                int i2 = this.W;
                JN jn2 = (JN) this.U;
                AbstractC4743hb3.b(this.Q, (InterfaceC0035Ai0) this.X, (E92) this.Y, this.R, (C8427vM) this.Z, this.S, this.T, jn2, (C7639sQ) obj, iE2, i2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3198bp0(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, E92 e92, long j, C8427vM c8427vM, float f, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, int i, int i2) {
        super(2);
        this.Q = interfaceC3170bi1;
        this.X = interfaceC0035Ai0;
        this.Y = e92;
        this.R = j;
        this.Z = c8427vM;
        this.S = f;
        this.T = interfaceC1967Sx1;
        this.U = jn;
        this.V = i;
        this.W = i2;
    }
}
