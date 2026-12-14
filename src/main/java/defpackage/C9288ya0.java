package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ya0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9288ya0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ InterfaceC0347Di0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9288ya0(InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, String str, String str2, String str3, C6986pz0 c6986pz1, String str4, InterfaceC0659Gi0 interfaceC0659Gi0, int i, int i2) {
        super(2);
        this.Q = interfaceC3170bi1;
        this.X = c6986pz0;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.Y = c6986pz1;
        this.U = str4;
        this.Z = interfaceC0659Gi0;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.V | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.Z;
                String str = (String) this.U;
                AbstractC0419Ea0.a((String) this.R, (String) this.S, (InterfaceC0035Ai0) this.X, (InterfaceC0035Ai0) this.Y, (InterfaceC3170bi1) this.Q, (String) this.T, interfaceC0035Ai0, str, (C7639sQ) obj, iE, this.W);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.V | 1);
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.Z;
                AbstractC2670Zr0.e((InterfaceC3170bi1) this.Q, (C6986pz0) this.X, (String) this.R, (String) this.S, (String) this.T, (C6986pz0) this.Y, (String) this.U, interfaceC0659Gi0, (C7639sQ) obj, iE2, this.W);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.W | 1);
                C0085Au2 c0085Au2 = (C0085Au2) ((InterfaceC0035Ai0) this.X);
                C0085Au2 c0085Au3 = (C0085Au2) ((InterfaceC0035Ai0) this.Y);
                C0085Au2 c0085Au4 = (C0085Au2) ((InterfaceC0035Ai0) this.Z);
                C2316Wg2 c2316Wg2 = (C2316Wg2) ((InterfaceC0139Bi0) this.U);
                C0085Au2 c0085Au5 = (C0085Au2) ((InterfaceC0035Ai0) this.Q);
                AbstractC4088f83.h((AbstractC6168mv2) this.R, (List) this.S, (List) this.T, this.V, c0085Au2, c0085Au3, c0085Au4, c2316Wg2, c0085Au5, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9288ya0(AbstractC6168mv2 abstractC6168mv2, List list, List list2, int i, C0085Au2 c0085Au2, C0085Au2 c0085Au3, C0085Au2 c0085Au4, C2316Wg2 c2316Wg2, C0085Au2 c0085Au5, int i2) {
        super(2);
        this.R = abstractC6168mv2;
        this.S = list;
        this.T = list2;
        this.V = i;
        this.X = c0085Au2;
        this.Y = c0085Au3;
        this.Z = c0085Au4;
        this.U = c2316Wg2;
        this.Q = c0085Au5;
        this.W = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9288ya0(String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, String str3, InterfaceC0035Ai0 interfaceC0035Ai2, String str4, int i, int i2) {
        super(2);
        this.R = str;
        this.S = str2;
        this.X = interfaceC0035Ai0;
        this.Y = interfaceC0035Ai1;
        this.Q = interfaceC3170bi1;
        this.T = str3;
        this.Z = interfaceC0035Ai2;
        this.U = str4;
        this.V = i;
        this.W = i2;
    }
}
