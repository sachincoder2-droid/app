package defpackage;

import androidx.compose.ui.layout.a;

/* JADX INFO: loaded from: classes.dex */
public final class C80 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ I80 P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C7195qk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ X02 U;
    public final /* synthetic */ E92 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ C6685or Z;
    public final /* synthetic */ InterfaceC0659Gi0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80(I80 i80, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C7195qk1 c7195qk1, InterfaceC6123mk1 interfaceC6123mk1, X02 x02, E92 e92, long j, float f, float f2, C6685or c6685or, JN jn) {
        super(2);
        this.P = i80;
        this.Q = interfaceC3170bi1;
        this.R = z;
        this.S = c7195qk1;
        this.T = interfaceC6123mk1;
        this.U = x02;
        this.V = e92;
        this.W = j;
        this.X = f;
        this.Y = f2;
        this.Z = c6685or;
        this.a0 = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            I80 i80 = this.P;
            AbstractC5831lf1.a(a.b(this.Q, new H80(this.R, i80.i, i80.j, 0)), this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, (JN) this.a0, c7639sQ, 384);
        }
        return UG2.a;
    }
}
