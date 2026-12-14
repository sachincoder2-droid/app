package defpackage;

import androidx.compose.animation.a;

/* JADX INFO: renamed from: nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6355nd extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ OE2 P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ C4616h70 S;
    public final /* synthetic */ B80 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6355nd(OE2 oe2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, int i) {
        super(2);
        this.P = oe2;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC3170bi1;
        this.S = c4616h70;
        this.T = b80;
        this.U = interfaceC0555Fi0;
        this.V = jn;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.U;
        JN jn = (JN) this.V;
        a.a(this.P, this.Q, this.R, this.S, this.T, interfaceC0555Fi0, jn, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
