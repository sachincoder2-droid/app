package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SR0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FT0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C8720wS0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC3170bi1 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SR0(FT0 ft0, int i, List list, int i2, C8720wS0 c8720wS0, long j, String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, int i3, int i4) {
        super(2);
        this.P = ft0;
        this.Q = i;
        this.R = list;
        this.S = i2;
        this.T = c8720wS0;
        this.U = j;
        this.V = str;
        this.W = interfaceC3170bi1;
        this.X = interfaceC0139Bi0;
        this.Y = i3;
        this.Z = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.W;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.X;
        XR0.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, interfaceC3170bi1, interfaceC0139Bi0, (C7639sQ) obj, iE, this.Z);
        return UG2.a;
    }
}
