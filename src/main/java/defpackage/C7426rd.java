package defpackage;

import androidx.compose.animation.a;

/* JADX INFO: renamed from: rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7426rd extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7426rd(NM nm, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, String str, JN jn, int i) {
        super(2);
        this.U = nm;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.V = c4616h70;
        this.W = b80;
        this.Q = str;
        this.X = jn;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                B80 b80 = (B80) this.W;
                JN jn = (JN) ((InterfaceC0659Gi0) this.X);
                a.b((NM) this.U, this.R, (InterfaceC3170bi1) this.S, (C4616h70) this.V, b80, (String) this.Q, jn, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.W;
                C7081qK0 c7081qK0 = (C7081qK0) ((InterfaceC0139Bi0) this.U);
                AbstractC4624h83.d((String) this.Q, c7081qK0, (String) this.V, this.R, interfaceC0035Ai0, (String) this.X, (InterfaceC3170bi1) this.S, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                Q2 q2 = (Q2) ((InterfaceC0139Bi0) this.W);
                FR fr = (FR) ((InterfaceC0035Ai0) this.X);
                AbstractC5693l82.g((H52) this.U, (String) this.Q, (String) this.S, this.R, (Boolean) this.V, q2, fr, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.T | 1);
                C0117Bc2 c0117Bc2 = (C0117Bc2) this.V;
                C1703Qj1 c1703Qj1 = (C1703Qj1) this.W;
                AbstractC1364Nc2.c((C1572Pc2) this.U, (InterfaceC3170bi1) this.S, this.R, c0117Bc2, c1703Qj1, (InterfaceC0659Gi0) this.X, (InterfaceC0659Gi0) this.Q, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7426rd(H52 h52, String str, String str2, boolean z, Boolean bool, Q2 q2, FR fr, int i) {
        super(2);
        this.U = h52;
        this.Q = str;
        this.S = str2;
        this.R = z;
        this.V = bool;
        this.W = q2;
        this.X = fr;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7426rd(C1572Pc2 c1572Pc2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C0117Bc2 c0117Bc2, C1703Qj1 c1703Qj1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0659Gi0 interfaceC0659Gi1, int i) {
        super(2);
        this.U = c1572Pc2;
        this.S = interfaceC3170bi1;
        this.R = z;
        this.V = c0117Bc2;
        this.W = c1703Qj1;
        this.X = interfaceC0659Gi0;
        this.Q = interfaceC0659Gi1;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7426rd(String str, C7081qK0 c7081qK0, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, String str3, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.Q = str;
        this.U = c7081qK0;
        this.V = str2;
        this.R = z;
        this.W = interfaceC0035Ai0;
        this.X = str3;
        this.S = interfaceC3170bi1;
        this.T = i;
    }
}
