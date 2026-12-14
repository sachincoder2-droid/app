package defpackage;

/* JADX INFO: renamed from: Hc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0741Hc2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C7875tI T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ C0117Bc2 W;
    public final /* synthetic */ C1703Qj1 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0741Hc2(float f, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C7875tI c7875tI, int i, InterfaceC0035Ai0 interfaceC0035Ai0, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, int i2, int i3) {
        super(2);
        this.P = f;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = c7875tI;
        this.U = i;
        this.V = interfaceC0035Ai0;
        this.W = c0117Bc2;
        this.X = c1703Qj1;
        this.Y = i2;
        this.Z = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        C0117Bc2 c0117Bc2 = this.W;
        C1703Qj1 c1703Qj1 = this.X;
        AbstractC1364Nc2.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, c0117Bc2, c1703Qj1, (C7639sQ) obj, iE, this.Z);
        return UG2.a;
    }
}
