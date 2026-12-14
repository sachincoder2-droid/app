package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public BK1 S;
    public int T;
    public final /* synthetic */ H U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C1703Qj1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(H h, long j, C1703Qj1 c1703Qj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h;
        this.V = j;
        this.W = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((A) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new A(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [ai1] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        boolean z2;
        C8711wQ c8711wQ;
        boolean z3;
        BK1 bk1;
        XU xu = XU.O;
        int i = this.T;
        H h = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bk1 = this.S;
                Gg3.i(obj);
            }
            h.n0 = bk1;
            return UG2.a;
        }
        Gg3.i(obj);
        UF0 uf0 = Y02.c0;
        AbstractC2902ai1 abstractC2902ai1 = h.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(h);
        boolean z4 = false;
        loop0: while (hi0H != null) {
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 262144) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 262144) != 0) {
                        ?? B = abstractC2902ai2;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC3047bF2) {
                                InterfaceC3047bF2 interfaceC3047bF2 = (InterfaceC3047bF2) B;
                                if (uf0.equals(interfaceC3047bF2.s())) {
                                    z4 = z4 || ((Y02) interfaceC3047bF2).b0;
                                    z3 = !z4;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    break loop0;
                                }
                            } else if ((B.Q & 262144) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                int i2 = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 262144) != 0) {
                                        i2++;
                                        c8266uk1 = c8266uk1;
                                        if (i2 == 1) {
                                            B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i2 == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
        }
        if (z4) {
            z = true;
        } else {
            int i3 = AbstractC4394gI.b;
            ViewParent parent = T03.p(h).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z2 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z2 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            long j = AbstractC4394gI.a;
            this.T = 1;
            if (R03.b(j, this) == xu) {
                return xu;
            }
        }
        bk1 = new BK1(this.V);
        this.S = bk1;
        this.T = 2;
        if (this.W.a(bk1, this) == xu) {
            return xu;
        }
        h.n0 = bk1;
        return UG2.a;
    }
}
