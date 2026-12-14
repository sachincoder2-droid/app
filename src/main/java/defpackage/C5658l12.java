package defpackage;

import androidx.compose.foundation.gestures.a;

/* JADX INFO: renamed from: l12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5658l12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6194n12 T;
    public final /* synthetic */ float U;
    public final /* synthetic */ float V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5658l12(C6194n12 c6194n12, float f, float f2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6194n12;
        this.U = f;
        this.V = f2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5658l12) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5658l12(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9141y12 c9141y12 = this.T.q0;
            long jA = R73.a(this.U, this.V);
            this.S = 1;
            if (a.a(c9141y12, jA, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
