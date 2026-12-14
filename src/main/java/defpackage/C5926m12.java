package defpackage;

import androidx.compose.foundation.gestures.a;

/* JADX INFO: renamed from: m12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5926m12 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ long T;
    public final /* synthetic */ C6194n12 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5926m12(C6194n12 c6194n12, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6194n12;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j = ((C1935Sp1) obj).a;
        C5926m12 c5926m12 = new C5926m12(this.U, (InterfaceC4174fU) obj2);
        c5926m12.T = j;
        return c5926m12.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5926m12 c5926m12 = new C5926m12(this.U, interfaceC4174fU);
        c5926m12.T = ((C1935Sp1) obj).a;
        return c5926m12;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.T;
            C9141y12 c9141y12 = this.U.q0;
            this.S = 1;
            obj = a.a(c9141y12, j, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
