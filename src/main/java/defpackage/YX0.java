package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class YX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((YX0) r((InterfaceC4174fU) obj2, (C9229yL1) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        YX0 yx0 = new YX0(2, interfaceC4174fU);
        yx0.T = obj;
        return yx0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9229yL1 c9229yL1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            c9229yL1 = (C9229yL1) this.T;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9229yL1 = (C9229yL1) this.T;
            Gg3.i(obj);
        }
        do {
            c9229yL1.setValue(new Long(SystemClock.elapsedRealtime()));
            this.T = c9229yL1;
            this.S = 1;
        } while (R03.b(500L, this) != xu);
        return xu;
    }
}
