package defpackage;

import com.getmaya.android.tapsend.TapTransferService;

/* JADX INFO: renamed from: Iv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0921Iv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1852Ru2 T;
    public final /* synthetic */ C3487cu2 U;
    public final /* synthetic */ TapTransferService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0921Iv2(C1852Ru2 c1852Ru2, C3487cu2 c3487cu2, TapTransferService tapTransferService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1852Ru2;
        this.U = c3487cu2;
        this.V = tapTransferService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0921Iv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0921Iv2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            ZN1 zn1 = this.T.c;
            ZN1 zn2 = this.U.c;
            TM0 tm0 = new TM0(3, 2, null);
            C8488vb c8488vb = new C8488vb(this.V, 8);
            this.S = 1;
            Object objA = Sh3.a(this, c8488vb, C2618Ze0.Q, new C1682Qe0(tm0, null, 1), new InterfaceC9308ye0[]{zn1, zn2});
            if (objA != xu) {
                objA = ug2;
            }
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
