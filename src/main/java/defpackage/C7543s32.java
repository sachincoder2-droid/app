package defpackage;

/* JADX INFO: renamed from: s32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7543s32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7811t32 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7543s32(C7811t32 c7811t32, V22 v22, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7811t32;
        this.V = v22;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7543s32) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7543s32 c7543s32 = new C7543s32(this.U, (V22) this.V, interfaceC4174fU);
        c7543s32.T = obj;
        return c7543s32;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            D7 d7 = new D7(11, (V22) this.V);
            this.S = 1;
            this.U.getClass();
            Object objD = B93.d(c3738dq2, new C7008q32(d7, null), this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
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
