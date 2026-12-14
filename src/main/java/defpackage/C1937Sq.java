package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1937Sq extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC6123mk1 P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ WU T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C0853Ie2 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ BU0 a0;
    public final /* synthetic */ BU0 b0;
    public final /* synthetic */ C8322uy1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1937Sq(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C0853Ie2 c0853Ie2, C3842eE c3842eE, InterfaceC6123mk1 interfaceC6123mk7, Context context, BU0 bu0, BU0 bu1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk8) {
        super(2);
        this.P = interfaceC6123mk1;
        this.Q = interfaceC6123mk2;
        this.R = interfaceC6123mk3;
        this.S = interfaceC6123mk4;
        this.T = c3639dU;
        this.U = interfaceC6123mk5;
        this.V = interfaceC6123mk6;
        this.W = c0853Ie2;
        this.X = c3842eE;
        this.Y = interfaceC6123mk7;
        this.Z = context;
        this.a0 = bu0;
        this.b0 = bu1;
        this.c0 = c8322uy1;
        this.d0 = interfaceC6123mk8;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:28:0x0104  */
    /* JADX WARN: Code duplicated, block: B:29:0x0129  */
    /* JADX WARN: Code duplicated, block: B:31:0x012d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0137  */
    /* JADX WARN: Code duplicated, block: B:34:0x0145  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        EnumC3468cq enumC3468cq;
        C8322uy1 c8322uy1;
        Object objG;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            EnumC3468cq enumC3468cq2 = (EnumC3468cq) this.P.getValue();
            boolean z = true;
            if (((C3735dq) this.Q.getValue()) != null) {
                c7639sQ.b0(1932943657);
                C3639dU c3639dU = (C3639dU) this.T;
                C3842eE c3842eE = (C3842eE) this.X;
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                InterfaceC6123mk1 interfaceC6123mk4 = this.U;
                C3430ch c3430ch = new C3430ch(interfaceC6123mk1, interfaceC6123mk2, c3639dU, interfaceC6123mk3, interfaceC6123mk4, this.V, this.W, c3842eE);
                boolean zBooleanValue = ((Boolean) interfaceC6123mk4.getValue()).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk5 = this.R;
                if (zBooleanValue || (((Boolean) interfaceC6123mk5.getValue()).booleanValue() && ((String) this.S.getValue()).length() <= 0)) {
                    z = false;
                }
                AbstractC6905pf3.c(c3430ch, null, z, null, null, null, null, null, null, ZF2.m(1619705502, c7639sQ, new C3698dh(interfaceC6123mk5, 4)), c7639sQ, 805306368, 506);
                c7639sQ.r(false);
            } else {
                EnumC3468cq enumC3468cq3 = EnumC3468cq.P;
                if (enumC3468cq2 == enumC3468cq3) {
                    InterfaceC6123mk1 interfaceC6123mk6 = this.Y;
                    if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                        c7639sQ.b0(1932961371);
                        AbstractC6905pf3.c(new C1833Rq(0, interfaceC6123mk6, this.Z), null, false, null, null, null, null, null, null, ZN.a, c7639sQ, 805306368, 510);
                        c7639sQ.r(false);
                    } else if (enumC3468cq2 == enumC3468cq3) {
                        c7639sQ.b0(1932985554);
                        AbstractC6905pf3.c(new C8518vh(this.a0, 4), null, false, null, null, null, null, null, null, ZN.b, c7639sQ, 805306368, 510);
                        c7639sQ.r(false);
                    } else {
                        enumC3468cq = EnumC3468cq.Q;
                        c8322uy1 = this.c0;
                        if (enumC3468cq2 == enumC3468cq) {
                            c7639sQ.b0(1932993870);
                            AbstractC6905pf3.c(new D1(12, this.b0, c8322uy1), null, false, null, null, null, null, null, null, ZN.c, c7639sQ, 805306368, 510);
                            c7639sQ.r(false);
                        } else if (enumC3468cq2 == EnumC3468cq.O) {
                            c7639sQ.b0(1933010454);
                            c7639sQ.r(false);
                        } else {
                            objG = AbstractC6494o8.g(1933011586, 1933012093, c7639sQ);
                            if (objG == C6300nQ.a) {
                                objG = new C8250uh(3, c8322uy1);
                                c7639sQ.l0(objG);
                            }
                            c7639sQ.r(false);
                            AbstractC6905pf3.c((InterfaceC0035Ai0) objG, null, true ^ ((Boolean) this.d0.getValue()).booleanValue(), null, null, null, null, null, null, ZN.d, c7639sQ, 805306374, 506);
                            c7639sQ.r(false);
                        }
                    }
                } else if (enumC3468cq2 == enumC3468cq3) {
                    c7639sQ.b0(1932985554);
                    AbstractC6905pf3.c(new C8518vh(this.a0, 4), null, false, null, null, null, null, null, null, ZN.b, c7639sQ, 805306368, 510);
                    c7639sQ.r(false);
                } else {
                    enumC3468cq = EnumC3468cq.Q;
                    c8322uy1 = this.c0;
                    if (enumC3468cq2 == enumC3468cq) {
                        c7639sQ.b0(1932993870);
                        AbstractC6905pf3.c(new D1(12, this.b0, c8322uy1), null, false, null, null, null, null, null, null, ZN.c, c7639sQ, 805306368, 510);
                        c7639sQ.r(false);
                    } else if (enumC3468cq2 == EnumC3468cq.O) {
                        c7639sQ.b0(1933010454);
                        c7639sQ.r(false);
                    } else {
                        objG = AbstractC6494o8.g(1933011586, 1933012093, c7639sQ);
                        if (objG == C6300nQ.a) {
                            objG = new C8250uh(3, c8322uy1);
                            c7639sQ.l0(objG);
                        }
                        c7639sQ.r(false);
                        AbstractC6905pf3.c((InterfaceC0035Ai0) objG, null, true ^ ((Boolean) this.d0.getValue()).booleanValue(), null, null, null, null, null, null, ZN.d, c7639sQ, 805306374, 506);
                        c7639sQ.r(false);
                    }
                }
            }
        }
        return UG2.a;
    }
}
