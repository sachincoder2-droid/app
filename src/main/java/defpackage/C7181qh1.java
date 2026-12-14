package defpackage;

import android.window.BackEvent;

/* JADX INFO: renamed from: qh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7181qh1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2505Yc T;
    public final /* synthetic */ BackEvent U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7181qh1(C2505Yc c2505Yc, BackEvent backEvent, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2505Yc;
        this.U = backEvent;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7181qh1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7181qh1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            Float f = new Float(WJ1.a.b(this.U.getProgress()));
            this.S = 1;
            if (this.T.e(this, f) == xu) {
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
