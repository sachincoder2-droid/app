package defpackage;

/* JADX INFO: renamed from: Ic2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0845Ic2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ C0117Bc2 U;
    public final /* synthetic */ C1703Qj1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ InterfaceC0659Gi0 X;
    public final /* synthetic */ InterfaceC0659Gi0 Y;
    public final /* synthetic */ C7875tI Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0845Ic2(float f, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, int i, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, C7875tI c7875tI, int i2, int i3) {
        super(2);
        this.P = f;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = interfaceC0035Ai0;
        this.U = c0117Bc2;
        this.V = c1703Qj1;
        this.W = i;
        this.X = interfaceC0659Gi0;
        this.Y = interfaceC0659Gi1;
        this.Z = c7875tI;
        this.a0 = i2;
        this.b0 = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.a0 | 1);
        int iE2 = Gf3.e(this.b0);
        int i = this.W;
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.X;
        AbstractC1364Nc2.b(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, i, interfaceC0659Gi0, this.Y, this.Z, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
