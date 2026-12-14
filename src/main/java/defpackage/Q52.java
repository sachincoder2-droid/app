package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class Q52 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Serializable R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q52(C0265Cn2 c0265Cn2, int i, boolean z, boolean z2, boolean z3, C5911ly1 c5911ly1, C0927Ix0 c0927Ix0, C1031Jx0 c1031Jx0, C1031Jx0 c1031Jx1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C6727p1 c6727p1, int i2, int i3) {
        super(2);
        this.P = 2;
        this.Q = c0265Cn2;
        this.b0 = i;
        this.S = z;
        this.V = z2;
        this.Y = z3;
        this.R = c5911ly1;
        this.X = c0927Ix0;
        this.T = c1031Jx0;
        this.Z = c1031Jx1;
        this.a0 = interfaceC0035Ai0;
        this.U = interfaceC0035Ai1;
        this.W = c6727p1;
        this.c0 = i2;
        this.d0 = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.b0 | 1);
                int iE2 = Gf3.e(this.c0);
                String str = (String) this.Z;
                String str2 = (String) this.a0;
                AbstractC2904ai3.e((String) this.Q, (String) this.R, this.S, this.T, (InterfaceC3170bi1) this.U, this.V, (C6986pz0) this.W, (String) this.X, this.Y, str, str2, (C7639sQ) obj, iE, iE2, this.d0);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.b0 | 1);
                int iE4 = Gf3.e(this.c0);
                String str3 = (String) this.Z;
                String str4 = (String) this.a0;
                AbstractC2904ai3.e((String) this.Q, (String) this.R, this.S, this.T, (InterfaceC3170bi1) this.U, this.V, (C6986pz0) this.W, (String) this.X, this.Y, str3, str4, (C7639sQ) obj, iE3, iE4, this.d0);
                break;
            default:
                ((Number) obj2).intValue();
                int iE5 = Gf3.e(this.c0 | 1);
                int iE6 = Gf3.e(this.d0);
                C0927Ix0 c0927Ix0 = (C0927Ix0) ((InterfaceC0139Bi0) this.X);
                C1031Jx0 c1031Jx0 = (C1031Jx0) this.T;
                C1031Jx0 c1031Jx1 = (C1031Jx0) ((InterfaceC0035Ai0) this.Z);
                C6727p1 c6727p1 = (C6727p1) ((InterfaceC0035Ai0) this.W);
                D63.e((C0265Cn2) this.Q, this.b0, this.S, this.V, this.Y, (C5911ly1) this.R, c0927Ix0, c1031Jx0, c1031Jx1, (InterfaceC0035Ai0) this.a0, (InterfaceC0035Ai0) this.U, c6727p1, (C7639sQ) obj, iE5, iE6);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q52(String str, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, C6986pz0 c6986pz0, String str3, boolean z3, String str4, String str5, int i, int i2, int i3, int i4) {
        super(2);
        this.P = i4;
        this.Q = str;
        this.R = str2;
        this.S = z;
        this.T = interfaceC0035Ai0;
        this.U = interfaceC3170bi1;
        this.V = z2;
        this.W = c6986pz0;
        this.X = str3;
        this.Y = z3;
        this.Z = str4;
        this.a0 = str5;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = i3;
    }
}
