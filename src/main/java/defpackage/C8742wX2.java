package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: wX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8742wX2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8742wX2(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, CL1 cl1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, long j) {
        super(2);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.V = cl1;
        this.T = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC6905pf3.c(new C3654dX2((C3639dU) this.Q, (C2628Zg2) this.V, this.R, this.S, (C3952ee1) this.W, this.T), null, false, null, null, null, null, null, null, ZF2.m(1690625929, c7639sQ, new F0(4, this.U)), c7639sQ, 805306368, 510);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC6905pf3.c(new C6727p1((C3639dU) this.Q, this.R, this.S, (CL1) this.V, this.T, (InterfaceC6123mk1) this.W), null, false, null, null, null, null, null, null, ZF2.m(416416329, c7639sQ2, new F0(5, this.U)), c7639sQ2, 805306368, 510);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8742wX2(C3639dU c3639dU, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, Context context, C3952ee1 c3952ee1, InterfaceC6123mk1 interfaceC6123mk2, long j) {
        super(2);
        this.Q = c3639dU;
        this.V = c2628Zg2;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.W = c3952ee1;
        this.T = interfaceC6123mk2;
        this.U = j;
    }
}
