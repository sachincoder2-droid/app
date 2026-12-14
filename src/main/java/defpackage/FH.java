package defpackage;

import androidx.compose.material3.a;

/* JADX INFO: loaded from: classes.dex */
public final class FH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C4810hq2 V;
    public final /* synthetic */ C1703Qj1 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FH(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, boolean z2, C4810hq2 c4810hq2, C1703Qj1 c1703Qj1, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = z;
        this.R = interfaceC0139Bi0;
        this.S = interfaceC3170bi1;
        this.T = interfaceC0555Fi0;
        this.U = z2;
        this.V = c4810hq2;
        this.W = c1703Qj1;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.X | 1);
                C4810hq2 c4810hq2 = this.V;
                C1703Qj1 c1703Qj1 = this.W;
                IH.h(this.Q, this.R, this.S, this.T, this.U, c4810hq2, c1703Qj1, (C7639sQ) obj, iE, this.Y);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.X | 1);
                C4810hq2 c4810hq3 = this.V;
                C1703Qj1 c1703Qj2 = this.W;
                IH.h(this.Q, this.R, this.S, this.T, this.U, c4810hq3, c1703Qj2, (C7639sQ) obj, iE2, this.Y);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.X | 1);
                C4810hq2 c4810hq4 = this.V;
                C1703Qj1 c1703Qj3 = this.W;
                a.a(this.Q, this.R, this.S, this.T, this.U, c4810hq4, c1703Qj3, (C7639sQ) obj, iE3, this.Y);
                break;
        }
        return UG2.a;
    }
}
