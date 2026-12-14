package defpackage;

/* JADX INFO: renamed from: b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3009b7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ H7 T;
    public final /* synthetic */ C8359v6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3009b7(H7 h7, C8359v6 c8359v6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = h7;
        this.U = c8359v6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3009b7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3009b7(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        boolean z = true;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(12000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        H7 h7 = this.T;
        Object obj2 = h7.C;
        C8359v6 c8359v6 = this.U;
        synchronized (obj2) {
            if (h7.Y != c8359v6) {
                z = false;
            }
            if (z) {
                h7.Y = null;
            }
        }
        if (z) {
            this.T.f0(this.U, "expired", "");
        }
        return UG2.a;
    }
}
