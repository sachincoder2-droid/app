package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: z20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9412z20 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ H20 U;
    public final /* synthetic */ C3738dq2 V;
    public final /* synthetic */ InterfaceC0659Gi0 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ InterfaceC0555Fi0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9412z20(H20 h20, C3738dq2 c3738dq2, C4064f4 c4064f4, C1 c1, A20 a20, A20 a21, S8 s8, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = h20;
        this.V = c3738dq2;
        this.W = c4064f4;
        this.X = c1;
        this.Y = a20;
        this.Z = a21;
        this.a0 = s8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9412z20) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9412z20 c9412z20 = new C9412z20(this.U, this.V, (C4064f4) this.W, (C1) this.X, (A20) this.Y, (A20) this.Z, (S8) this.a0, interfaceC4174fU);
        c9412z20.T = obj;
        return c9412z20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [WU] */
    /* JADX WARN: Type inference failed for: r2v11, types: [WU] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        ?? r2 = this.S;
        UG2 ug2 = UG2.a;
        H20 h20 = this.U;
        try {
            if (r2 == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                EnumC1855Rv1 enumC1855Rv1 = h20.d0;
                C3738dq2 c3738dq2 = this.V;
                InterfaceC0659Gi0 interfaceC0659Gi0 = this.W;
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.X;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Y;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.Z;
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.a0;
                this.T = wu;
                this.S = 1;
                float f = AbstractC9144y20.a;
                Object objD = B93.d(c3738dq2, new C7804t20(interfaceC0035Ai1, new C5498kQ1(), enumC1855Rv1, interfaceC0659Gi0, interfaceC0555Fi0, interfaceC0035Ai0, interfaceC0139Bi0, null), this);
                r2 = objD;
                if (objD != xu) {
                    r2 = ug2;
                }
                if (r2 == xu) {
                    return xu;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r2 = (WU) this.T;
                Gg3.i(obj);
            }
        } catch (CancellationException e) {
            InterfaceC8659wD interfaceC8659wD = h20.h0;
            if (interfaceC8659wD != null) {
                interfaceC8659wD.s(C5125j20.a);
            }
            if (!AbstractC8746wY2.j(r2)) {
                throw e;
            }
        }
        return ug2;
    }
}
